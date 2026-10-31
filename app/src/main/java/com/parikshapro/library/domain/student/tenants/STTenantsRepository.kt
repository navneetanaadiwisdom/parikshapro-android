package com.parikshapro.library.domain.student.tenants

import com.parikshapro.library.data.remote.api.branch.student.tenants.STTenantsApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.branch.student.STJoinLibraryRequestRM
import com.parikshapro.library.types.branch.student.STTenantRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 23-08-2026
 */
@Singleton
class STTenantsRepository @Inject constructor(
    private val tenantsApi: STTenantsApi
) {

    suspend fun getTenants(userId: Int, emailId: String): DomainResult<List<STTenantRM>> {
        val apiResult = tenantsApi.getTenants(userId, emailId)
        return when (apiResult) {
            is ApiResult.Success -> {
                DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }

            is ApiResult.Message -> {
                DomainResult.Failure(Throwable(apiResult.message))
            }
        }
    }

    suspend fun getTenantById(tenantId: String): DomainResult<STTenantRM> {
        val apiResult = tenantsApi.getTenantById(tenantId)
        return when (apiResult) {
            is ApiResult.Success -> {
                DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }

            is ApiResult.Message -> {
                DomainResult.Failure(Throwable(apiResult.message))
            }
        }
    }

    suspend fun getTenantDetails(
        userId: Int,
        emailId: String,
        tenantId: String
    ): DomainResult<STTenantRM> {
        val apiResult = tenantsApi.getTenantDetails(userId, emailId, tenantId)
        return when (apiResult) {
            is ApiResult.Success -> {
                DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }

            is ApiResult.Message -> {
                DomainResult.Failure(Throwable(apiResult.message))
            }
        }
    }

    suspend fun joinLibraryRequest(
        userId: Int,
        tenantId: String
    ): DomainResult<STJoinLibraryRequestRM> {
        val apiResult = tenantsApi.joinLibraryRequest(userId, tenantId)
        return when (apiResult) {
            is ApiResult.Success -> {
                DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }

            is ApiResult.Message -> {
                DomainResult.Failure(Throwable(apiResult.message))
            }
        }
    }

    suspend fun cancelJoinLibraryRequest(
        joinLibraryId: Int,
        status: String = "CANCELLED"
    ): DomainResult<STJoinLibraryRequestRM> {
        val apiResult = tenantsApi.cancelJoinLibraryRequest(joinLibraryId, status)
        return when (apiResult) {
            is ApiResult.Success -> {
                DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                DomainResult.Failure(apiResult.throwable)
            }

            is ApiResult.Message -> {
                DomainResult.Failure(Throwable(apiResult.message))
            }
        }
    }
}
