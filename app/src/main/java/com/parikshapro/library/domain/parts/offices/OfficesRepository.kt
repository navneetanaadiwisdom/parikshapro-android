package com.parikshapro.library.domain.parts.offices

import androidx.compose.ui.text.intl.LocaleList
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.locker_allocations.LockerAllocationsApi
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.offices.OfficesApi
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.data.remote.api.parts.offices.paging.OfficePagingSource
import com.parikshapro.library.data.remote.api.parts.seat_allocations.SeatAllocationsApi
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.offices.OfficePaymentSettingRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.printStackTrace


/**
 * Created by Niraj on 24/06/2025
 */
@Singleton
class OfficesRepository @Inject constructor(
    private val officesApi: OfficesApi,

    private val mPreferenceStorage: PreferenceStorage,
    private val lockerAllocationsApi: LockerAllocationsApi,
    private val seatAllocationsApi: SeatAllocationsApi,
    private val appScope: CoroutineScope

) {


    var mOffices: MutableList<OfficeRM> = mutableListOf()
        private set


    var mOfficeTotal = 0

    private val officeCache = mutableMapOf<Int, OfficeRM>()

    var isPreloaded = false

    init {

        /* appScope.launch {
             getPreloadedList()
         }*/

    }
    fun clearAll() {
        officeCache.clear()
        mOffices.clear()
        isPreloaded = false
        mOfficeTotal = 0
    }

    suspend fun getAvailableOffices(): List<OfficeRM> {

        if (isPreloaded) {
            return mOffices
        }

        val officesResult = getPreloadedList(true)
        if (officesResult is DomainResult.Success) {
            return officesResult.value
        }
        return emptyList()
    }


    suspend fun create(editDto: OfficeEditDto): DomainResult<OfficeRM> {

        val apiResult = officesApi.create(editDto)

        when (apiResult) {
            is ApiResult.Success -> {
                return byId(apiResult.data.id)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }


    suspend fun update(id: Int, updateDto: OfficeEditDto): DomainResult<OfficeRM> {

        if (updateDto.exClearTotalLocker || updateDto.totalLocker != null) {
            val lockerCheckResult = canChangeLockerAllocation(
                officeId = id,
                dto = LockerAllocationCheckDto(
                    if (updateDto.exClearTotalLocker) 0 else updateDto.totalLocker ?: 0
                )
            )

            if (lockerCheckResult is DomainResult.Failure) {
                return DomainResult.Failure(
                    lockerCheckResult.throwable
                )
            }
        }

        if (updateDto.totalSeat != null) {
            val lockerCheckResult = canChangeSeatAllocation(
                officeId = id,
                dto = SeatAllocationCheckDto(updateDto.totalSeat)
            )

            if (lockerCheckResult is DomainResult.Failure) {
                return DomainResult.Failure(
                    lockerCheckResult.throwable
                )
            }
        }

        val apiResult = officesApi.update(id, updateDto)

        when (apiResult) {
            is ApiResult.Success -> {


                return byId(id)

            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }

    suspend fun delete(id: Int): DomainResult<Boolean> {

        val apiResult = officesApi.delete(id)

        when (apiResult) {
            is ApiResult.Success -> {
                if (apiResult.data) {
                    officeCache.remove(id)
                    if (mOffices.isNotEmpty()) {
                        mOffices.retainAll { it.id != id }
                        mOfficeTotal = mOffices.size
                    }

                }
                return DomainResult.Success(apiResult.data)

            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))


    }


    suspend fun byId(id: Int, isLocalFirst: Boolean = false): DomainResult<OfficeRM> {
        Timber.d("byId")

        if (isLocalFirst) {
            officeCache[id]?.let {
                return DomainResult.Success(it)
            }
        }

        val apiResult = officesApi.getById(id)
        when (apiResult) {
            is ApiResult.Success -> {
                val office = apiResult.data;
                officeCache[id] = office
                if (mOffices.find { it.id == office.id } == null) {
                    mOffices.add(office)
                    mOfficeTotal = mOffices.size
                }
                return DomainResult.Success(office)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }


    fun findAllPager(): Flow<PagingData<OfficeRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = OfficePagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = { OfficePagingSource(officesApi) }
        ).flow
    }

    suspend fun getPreloadedList(isLocalFirst: Boolean = false): DomainResult<List<OfficeRM>> {


        if (isLocalFirst && mOffices.isNotEmpty()) {
            return DomainResult.Success(mOffices)
        }
        val apiResult = officesApi.getAll()
        if (apiResult is ApiResult.Success) {
            mOffices.addAll(apiResult.data.data);
            mOfficeTotal = mOffices.size
            isPreloaded = true

            return DomainResult.Success(apiResult.data.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }


    suspend fun getAllClientForTenant(): DomainResult<List<OfficeRM>> {
        val tenantId = mPreferenceStorage.tenantId.first()
        if(tenantId==null) {
            return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))
        }

        val apiResult = officesApi.getAllClientForTenant(tenantId)
        if (apiResult is ApiResult.Success) {

            return DomainResult.Success(apiResult.data)
        } else if (apiResult is ApiResult.Exception) {
            apiResult.throwable.printStackTrace()
        } else if (apiResult is ApiResult.Message) {
            return DomainResult.Failure(Throwable("${apiResult.message}"))
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }

    suspend fun getPaymentSetting(
        officeId: Int,
        paymentType: String
    ): DomainResult<OfficePaymentSettingRM> {

        val apiResult = officesApi.getPaymentSetting(officeId, paymentType)
        when (apiResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }


    private suspend fun canChangeSeatAllocation(
        officeId: Int,
        dto: SeatAllocationCheckDto
    ): DomainResult<Boolean> {
        val apiResult = seatAllocationsApi.check(officeId, dto);

        when (apiResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(true)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }
        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))

    }


    private suspend fun canChangeLockerAllocation(
        officeId: Int,
        dto: LockerAllocationCheckDto
    ): DomainResult<Boolean> {
        val apiResult = lockerAllocationsApi.check(officeId, dto);

        when (apiResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(true)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }
        return DomainResult.Failure(Throwable("something went wrong"))

    }


}