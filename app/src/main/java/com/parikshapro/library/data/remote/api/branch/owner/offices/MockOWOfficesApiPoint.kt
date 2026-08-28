package com.parikshapro.library.data.remote.api.branch.owner.offices

import com.parikshapro.library.data.dummy.branch.owner.OWDummyDataOffice
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 28-08-2026
 */
class MockOWOfficesApiPoint @Inject constructor() : OWOfficesApiPoint {

    private val mockOffices = OWDummyDataOffice.OFFICES

    override suspend fun getAll(size: Int, page: Int): Response<OfficeGetAllDto> {
        return Response.success(OfficeGetAllDto(mockOffices.size, mockOffices))
    }
}
