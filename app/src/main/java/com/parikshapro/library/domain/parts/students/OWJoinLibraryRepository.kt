package com.parikshapro.library.domain.parts.students

import com.parikshapro.library.data.remote.api.branch.owner.join_library.OWJoinLibraryApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 26-08-2026
 */
@Singleton
class OWJoinLibraryRepository @Inject constructor(
    private val joinLibraryApi: OWJoinLibraryApi
) {

    suspend fun getPendingRequests(): DomainResult<List<OWJoinLibraryRequestRM>> {
        val apiResult = joinLibraryApi.getPendingRequests()
        return when (apiResult) {
            is ApiResult.Success -> {
                val requests = apiResult.data.map { request ->
                    if (request.student == null) {
                        request.copy(student = request.displayStudent)
                    } else {
                        request
                    }
                }
                DomainResult.Success(requests)
            }
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun approveRequest(id: Int): DomainResult<OWJoinLibraryRequestRM> {
        val apiResult = joinLibraryApi.approveRequest(id)
        return when (apiResult) {
            is ApiResult.Success -> {
                val request = apiResult.data
                val mapped = if (request.student == null) {
                    request.copy(student = request.displayStudent)
                } else {
                    request
                }
                DomainResult.Success(mapped)
            }
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    suspend fun rejectRequest(id: Int): DomainResult<OWJoinLibraryRequestRM> {
        val apiResult = joinLibraryApi.rejectRequest(id)
        return when (apiResult) {
            is ApiResult.Success -> {
                val request = apiResult.data
                val mapped = if (request.student == null) {
                    request.copy(student = request.displayStudent)
                } else {
                    request
                }
                DomainResult.Success(mapped)
            }
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }
}
