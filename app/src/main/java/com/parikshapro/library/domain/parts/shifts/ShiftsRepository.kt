package com.parikshapro.library.domain.parts.shifts

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.remote.api.parts.locker_allocations.dto.LockerAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.seat_allocations.dto.SeatAllocationCheckDto
import com.parikshapro.library.data.remote.api.parts.shifts.ShiftsApi
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.api.parts.shifts.paging.ShiftPagingSource
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import kotlinx.coroutines.flow.Flow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.collections.set


/**
 * Created by Niraj on 25/06/2025
 */
@Singleton
class ShiftsRepository @Inject constructor(
    private val shiftsApi: ShiftsApi,
//    private val mPreferenceStorage: PreferenceStorage,

) {
    private val shiftCache = mutableMapOf<Int, ShiftRM>()


    fun clearAll() {
        shiftCache.clear()
    }
    suspend fun create(editDto: ShiftEditDto): DomainResult<ShiftRM> {

        val apiResult = shiftsApi.create(editDto)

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

    suspend fun update(id: Int, updateDto: ShiftEditDto): DomainResult<ShiftRM> {

        val apiResult = shiftsApi.update(id, updateDto)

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

    suspend fun delete(id: Int, officeId: Int): DomainResult<Boolean> {

        val apiResult = shiftsApi.delete(id, officeId)

        when (apiResult) {
            is ApiResult.Success -> {
                if(apiResult.data) {
                    shiftCache.remove(id)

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


    suspend fun byId(id: Int, isLocalFirst: Boolean = false): DomainResult<ShiftRM> {
        if(isLocalFirst){
            shiftCache[id]?.let {
                return DomainResult.Success(it)
            }
        }
        Timber.d("byId")
        val apiResult = shiftsApi.getById(id)
        when (apiResult) {
            is ApiResult.Success -> {
                val shift = apiResult.data;
                shiftCache[shift.id] = shift
                return DomainResult.Success(shift)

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

    fun findAllPager(officeId: Int): Flow<PagingData<ShiftRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = ShiftPagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = { ShiftPagingSource(shiftsApi, officeId) }
        ).flow
    }


}