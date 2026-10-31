package com.parikshapro.library.data.remote.api.branch.student.tenants

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.student.tenants.dto.STJoinLibraryRequestDto
import com.parikshapro.library.types.branch.student.STJoinLibraryRequestRM
import com.parikshapro.library.types.branch.student.STTenantRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 24-08-2026
 * 
 * A dispatcher that switches between real and mock implementations of [STTenantsApiPoint]
 * based on the mock mode preference.
 */
class STTenantsApiPointDispatcher(
    private val real: STTenantsApiPoint,
    private val mock: STTenantsApiPoint,
    private val preferenceStorage: PreferenceStorage
) : STTenantsApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getTenants(
        userId: Int,
        emailId: String
    ): Response<List<STTenantRM>> {
        return if (isMock()) mock.getTenants(userId, emailId) else real.getTenants(userId, emailId)
    }

    override suspend fun getTenantById(tenantId: String): Response<STTenantRM> {
        return if (isMock()) mock.getTenantById(tenantId) else real.getTenantById(tenantId)
    }

    override suspend fun getTenantDetails(
        userId: Int,
        emailId: String,
        tenantId: String
    ): Response<STTenantRM> {
        return if (isMock()) {
            mock.getTenantDetails(userId, emailId, tenantId)
        } else {
            real.getTenantDetails(userId, emailId, tenantId)
        }
    }

    override suspend fun joinLibraryRequest(
        body: STJoinLibraryRequestDto,
        tenantHeader: String?
    ): Response<STJoinLibraryRequestRM> {
        return if (isMock()) {
            mock.joinLibraryRequest(body, tenantHeader)
        } else {
            real.joinLibraryRequest(body, tenantHeader)
        }
    }

    override suspend fun cancelJoinLibraryRequest(
        joinLibraryId: Int,
        status: String
    ): Response<STJoinLibraryRequestRM> {
        return if (isMock()) {
            mock.cancelJoinLibraryRequest(joinLibraryId, status)
        } else {
            real.cancelJoinLibraryRequest(joinLibraryId, status)
        }
    }
}
