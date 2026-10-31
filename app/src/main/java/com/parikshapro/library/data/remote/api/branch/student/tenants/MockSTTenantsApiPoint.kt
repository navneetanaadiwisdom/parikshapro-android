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

    companion object {
        var tenants = STDummyDataTenant.TENANTS.toMutableList()

        fun removeJoinRequest(joinLibraryId: Int) {
            tenants.removeAll { it.joinLibraryId == joinLibraryId || it.id == joinLibraryId || it.pendingJoinRequest == true }
        }

        fun removePendingSeatRequest(tenantId: String?, requestId: Int? = null) {
            val index = tenants.indexOfFirst {
                (tenantId != null && it.tenantId == tenantId) || (requestId != null && it.pendingSeatRequest?.id == requestId)
            }
            if (index != -1) {
                tenants[index] = tenants[index].copy(pendingSeatRequest = null)
            }
        }

        fun removePendingLockerRequest(tenantId: String?, requestId: Int? = null) {
            val index = tenants.indexOfFirst {
                (tenantId != null && it.tenantId == tenantId) || (requestId != null && it.pendingLockerRequest?.id == requestId)
            }
            if (index != -1) {
                tenants[index] = tenants[index].copy(pendingLockerRequest = null)
            }
        }
    }

    override suspend fun getTenants(userId: Int, emailId: String): Response<List<STTenantRM>> {
        return Response.success(tenants.toList())
    }

    override suspend fun getTenantById(tenantId: String): Response<STTenantRM> {
        val tenant = tenants.find { it.tenantId == tenantId }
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
        val tenant = tenants.find { it.tenantId == tenantId }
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

    override suspend fun cancelJoinLibraryRequest(
        joinLibraryId: Int,
        status: String
    ): Response<STJoinLibraryRequestRM> {
        val matched = tenants.find { it.joinLibraryId == joinLibraryId || it.id == joinLibraryId }
        removeJoinRequest(joinLibraryId)
        return Response.success(
            STJoinLibraryRequestRM(
                id = joinLibraryId,
                userId = matched?.studentId,
                tenantId = matched?.tenantId,
                status = status
            )
        )
    }
}
