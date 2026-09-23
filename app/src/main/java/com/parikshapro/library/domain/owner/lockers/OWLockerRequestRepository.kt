package com.parikshapro.library.domain.owner.lockers

import com.parikshapro.library.data.remote.api.branch.owner.lockers.OWLockerRequestApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 01-09-2026
 */
@Singleton
class OWLockerRequestRepository @Inject constructor(
    private val lockerRequestApi: OWLockerRequestApi
) {

    suspend fun getPendingRequests(requestTypes: List<String>? = null): DomainResult<List<OWLockerRequestRM>> {
        val apiResult = lockerRequestApi.getPendingRequests(requestTypes)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun approveRequest(id: Int): DomainResult<OWLockerRequestRM> {
        val apiResult = lockerRequestApi.approveRequest(id)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun rejectRequest(id: Int): DomainResult<OWLockerRequestRM> {
        val apiResult = lockerRequestApi.rejectRequest(id)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun getRequestById(id: Int): DomainResult<OWLockerRequestRM> {
        val apiResult = lockerRequestApi.getRequestById(id)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }
}
