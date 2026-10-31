package com.parikshapro.library.data.remote.api.branch.student.tenants

import com.parikshapro.library.data.remote.base.handleApi
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 23-08-2026
 */
class STTenantsApi @Inject constructor(
    private val apiPoint: STTenantsApiPoint,
    private val moshi: Moshi
) {

    suspend fun getTenants(userId: Int, emailId: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getTenants(userId, emailId) }
    }

    suspend fun getTenantById(tenantId: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getTenantById(tenantId) }
    }

    suspend fun getTenantDetails(userId: Int, emailId: String, tenantId: String) =
        withContext(Dispatchers.IO) {
            return@withContext handleApi { apiPoint.getTenantDetails(userId, emailId, tenantId) }
        }

    suspend fun joinLibraryRequest(
        userId: Int,
        tenantId: String
    ): com.parikshapro.library.data.remote.base.ApiResult<com.parikshapro.library.types.branch.student.STJoinLibraryRequestRM> =
        withContext(Dispatchers.IO) {
            val body = com.parikshapro.library.data.remote.api.branch.student.tenants.dto.STJoinLibraryRequestDto(
                userId = userId,
                tenantId = tenantId
            )
            return@withContext handleApi { apiPoint.joinLibraryRequest(body = body, tenantHeader = tenantId) }
        }

    suspend fun cancelJoinLibraryRequest(
        joinLibraryId: Int,
        status: String = "CANCELLED"
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.cancelJoinLibraryRequest(joinLibraryId, status) }
    }
}
