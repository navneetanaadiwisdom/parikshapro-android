package com.parikshapro.library.domain.student.allocations

import com.parikshapro.library.data.remote.api.branch.student.allocations.STSeatAllocationsApi
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatCancelDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STSeatRequestDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.student.STSeatRequestRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 27-08-2026
 */
@Singleton
class STSeatAllocationsRepository @Inject constructor(
    private val seatAllocationsApi: STSeatAllocationsApi
) {

    suspend fun getSeatAllocationsByTenantId(tenantId: String): DomainResult<List<SeatAllocationRM>> {
        val apiResult = seatAllocationsApi.getSeatAllocationsByTenantId(tenantId)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun bookRequest(body: STSeatRequestDto): DomainResult<STSeatRequestRM> {
        val apiResult = seatAllocationsApi.bookRequest(body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun changeRequest(body: STSeatRequestDto): DomainResult<STSeatRequestRM> {
        val apiResult = seatAllocationsApi.changeRequest(body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun removeRequest(body: STSeatRemoveDto): DomainResult<STSeatRequestRM> {
        val apiResult = seatAllocationsApi.removeRequest(body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun cancelRequest(id: Int, body: STSeatCancelDto): DomainResult<STSeatRequestRM> {
        val apiResult = seatAllocationsApi.cancelRequest(id, body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun cancelRequest(id: Int, studentId: Int, tenantId: String): DomainResult<STSeatRequestRM> {
        return cancelRequest(id, STSeatCancelDto(studentId = studentId, tenantId = tenantId))
    }
}
