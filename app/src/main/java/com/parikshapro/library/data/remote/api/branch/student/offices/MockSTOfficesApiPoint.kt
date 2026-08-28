package com.parikshapro.library.data.remote.api.branch.student.offices

import com.parikshapro.library.data.dummy.branch.student.STDummyDataOffice
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 27-08-2026
 */
class MockSTOfficesApiPoint @Inject constructor() : STOfficesApiPoint {

    override suspend fun getOfficesByTenantId(
        tenantId: String,
        page: Int?,
        size: Int?
    ): Response<OfficeGetAllDto> {
        val offices = listOf(STDummyDataOffice.OFFICE_96)
        return Response.success(
            OfficeGetAllDto(
                totalCount = offices.size,
                data = offices
            )
        )
    }
}
