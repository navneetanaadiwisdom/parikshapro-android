package com.parikshapro.library.domain.student.allocations

import com.parikshapro.library.data.remote.api.branch.student.allocations.STLockerAllocationsApi
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerCancelDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRemoveDto
import com.parikshapro.library.data.remote.api.branch.student.allocations.dto.STLockerRequestDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.student.STLockerRequestRM
import com.parikshapro.library.types.locker.LockerAllocationRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 01-09-2026
 */
@Singleton
class STLockerAllocationsRepository @Inject constructor(
    private val lockerAllocationsApi: STLockerAllocationsApi
) {

    suspend fun getLockerAllocationsByTenantId(tenantId: String): DomainResult<List<LockerAllocationRM>> {
        val apiResult = lockerAllocationsApi.getLockerAllocationsByTenantId(tenantId)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun book(body: STLockerRequestDto): DomainResult<STLockerRequestRM> {
        val apiResult = lockerAllocationsApi.book(body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun change(body: STLockerRequestDto): DomainResult<STLockerRequestRM> {
        val apiResult = lockerAllocationsApi.change(body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun remove(body: STLockerRemoveDto): DomainResult<STLockerRequestRM> {
        val apiResult = lockerAllocationsApi.remove(body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun cancel(id: Int, body: STLockerCancelDto): DomainResult<STLockerRequestRM> {
        val apiResult = lockerAllocationsApi.cancel(id, body)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun cancel(id: Int, studentId: Int, tenantId: String): DomainResult<STLockerRequestRM> {
        return cancel(id, STLockerCancelDto(studentId = studentId, tenantId = tenantId))
    }
}
