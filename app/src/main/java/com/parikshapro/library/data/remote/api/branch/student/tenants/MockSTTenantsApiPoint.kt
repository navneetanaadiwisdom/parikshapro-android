package com.parikshapro.library.data.remote.api.branch.student.tenants

import com.parikshapro.library.data.dummy.branch.student.STDummyDataTenant
import com.parikshapro.library.data.remote.api.branch.student.tenants.dto.STJoinLibraryRequestDto
import com.parikshapro.library.types.branch.student.STJoinLibraryRequestRM
import com.parikshapro.library.types.branch.student.STTenantRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 23-08-2026
 */
class MockSTTenantsApiPoint @Inject constructor() : STTenantsApiPoint {

    override suspend fun getTenants(userId: Int, emailId: String): Response<List<STTenantRM>> {
        return Response.success(STDummyDataTenant.TENANTS)
    }

    override suspend fun getTenantById(tenantId: String): Response<STTenantRM> {
        val tenant = STDummyDataTenant.TENANTS.find { it.tenantId == tenantId }
        return if (tenant != null) {
            Response.success(tenant)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun getTenantDetails(
        userId: Int,
        emailId: String,
        tenantId: String
    ): Response<STTenantRM> {
        val tenant = STDummyDataTenant.TENANTS.find { it.tenantId == tenantId }
        return if (tenant != null) {
            Response.success(tenant)
        } else {
            Response.error(404, okhttp3.ResponseBody.create(null, "Not Found"))
        }
    }

    override suspend fun joinLibraryRequest(
        body: STJoinLibraryRequestDto,
        tenantHeader: String?
    ): Response<STJoinLibraryRequestRM> {
        return Response.success(
            STJoinLibraryRequestRM(
                id = 1,
                userId = body.userId,
                tenantId = body.tenantId,
                status = "PENDING"
            )
        )
    }
}
