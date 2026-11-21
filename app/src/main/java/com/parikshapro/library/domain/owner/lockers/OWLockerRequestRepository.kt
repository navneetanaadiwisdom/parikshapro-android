package com.parikshapro.library.domain.owner.lockers

import com.parikshapro.library.data.remote.api.branch.owner.lockers.OWLockerRequestApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.types.students.StudentRM
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 01-09-2026
 */
@Singleton
class OWLockerRequestRepository @Inject constructor(
    private val lockerRequestApi: OWLockerRequestApi,
    private val studentsRepository: StudentsRepository
) {

    suspend fun getPendingRequests(requestTypes: List<String>? = null): DomainResult<List<OWLockerRequestRM>> {
        val apiResult = lockerRequestApi.getPendingRequests(requestTypes)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(enrichRequests(apiResult.data))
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
            is ApiResult.Success -> {
                val enriched = enrichRequests(listOf(apiResult.data)).firstOrNull() ?: apiResult.data
                DomainResult.Success(enriched)
            }
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
        }
    }

    /**
     * Enriches [OWLockerRequestRM] items with [StudentRM] details when [OWLockerRequestRM.student] is null.
     */
    suspend fun enrichRequests(requests: List<OWLockerRequestRM>): List<OWLockerRequestRM> {
        val missingStudentIds = requests
            .filter { it.student == null && it.studentId != null }
            .mapNotNull { it.studentId }
            .distinct()

        if (missingStudentIds.isEmpty()) return requests

        val studentsById: Map<Int, StudentRM> = coroutineScope {
            missingStudentIds.map { studentId ->
                async {
                    when (val result = studentsRepository.byId(studentId, isLocalFirst = true)) {
                        is DomainResult.Success -> studentId to result.value
                        is DomainResult.Failure -> {
                            Timber.w(result.throwable, "enrichRequests: Failed to load studentId=$studentId")
                            null
                        }
                    }
                }
            }.awaitAll().filterNotNull().toMap()
        }

        return requests.map { request ->
            if (request.student == null && request.studentId != null) {
                request.copy(student = studentsById[request.studentId])
            } else {
                request
            }
        }
    }
}
