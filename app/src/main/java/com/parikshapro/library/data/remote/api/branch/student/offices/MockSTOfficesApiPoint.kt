package com.parikshapro.library.data.remote.api.branch.student.offices

import com.parikshapro.library.data.dummy.branch.student.STDummyDataOffice
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.types.branch.student.STLibraryUpiRM
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.offices.OfficeRM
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
        val offices = listOf(STDummyDataOffice.OFFICE_96, STDummyDataOffice.OFFICE_275)
        return Response.success(
            OfficeGetAllDto(
                totalCount = offices.size,
                data = offices
            )
        )
    }

    override suspend fun getLibraryUpi(tenantId: String): Response<STLibraryUpiRM> {
        return Response.success(
            STLibraryUpiRM(
                tenantId = tenantId,
                organizationName = "Demo Library",
                qrCodePath = "demolib/library/qrcode/images/75/07-Sep-2026/121_upi_qr.png"
            )
        )
    }

    override suspend fun getPaymentSetting(
        officeId: Int,
        paymentType: String
    ): Response<STOfficePaymentSettingRM> {
        return Response.success(
            STOfficePaymentSettingRM(
                id = 1,
                officeId = officeId,
                paymentType = paymentType,
                amount = 200.0
            )
        )
    }

    override suspend fun getOfficeById(
        tenantId: String,
        officeId: Int
    ): Response<OfficeRM> {
        return Response.success(STDummyDataOffice.OFFICE_96.copy(id = officeId))
    }
}
