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
import com.parikshapro.library.types.shifts.ShiftRM
import kotlinx.coroutines.flow.Flow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 25/06/2025
 */
@Singleton
class ShiftsRepository @Inject constructor(
    private val shiftsApi: ShiftsApi,
//    private val mPreferenceStorage: PreferenceStorage,

) {

    suspend fun byId(id: Int): DomainResult<ShiftRM> {
        Timber.d("byId")

        val apiResult = shiftsApi.getById(id)
        when (apiResult) {
            is ApiResult.Success -> {
                val office = apiResult.data;
                return DomainResult.Success(office)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("some"))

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

        return DomainResult.Failure(Throwable("some"))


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