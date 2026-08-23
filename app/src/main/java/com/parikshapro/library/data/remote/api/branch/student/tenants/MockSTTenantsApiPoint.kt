package com.parikshapro.library.data.remote.api.branch.student.tenants

import com.parikshapro.library.data.dummy.branch.student.STDummyDataTenant
import com.parikshapro.library.types.branch.student.STTenantRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by AI Agent on 23-08-2026
 */
class MockSTTenantsApiPoint @Inject constructor() : STTenantsApiPoint {

    override suspend fun getTenants(userId: Int, emailId: String): Response<List<STTenantRM>> {
        return Response.success(STDummyDataTenant.TENANTS)
    }
}
