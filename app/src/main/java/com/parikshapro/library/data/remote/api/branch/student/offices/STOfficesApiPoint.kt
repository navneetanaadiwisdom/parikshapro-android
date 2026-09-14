package com.parikshapro.library.data.remote.api.branch.student.offices

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.types.branch.student.STLibraryUpiRM
import com.parikshapro.library.types.branch.student.STOfficePaymentSettingRM
import com.parikshapro.library.types.offices.OfficeRM
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj Agent on 27-08-2026
 */
interface STOfficesApiPoint {

    @AuthorizedStudent
    @GET("v1/student/offices/{tenantId}")
    suspend fun getOfficesByTenantId(
        @Path("tenantId") tenantId: String,
        @Query("page") page: Int? = null,
        @Query("size") size: Int? = null
    ): Response<OfficeGetAllDto>

    @AuthorizedStudent
    @GET("v1/student/library/upi/{tenantId}")
    suspend fun getLibraryUpi(
        @Path("tenantId") tenantId: String
    ): Response<STLibraryUpiRM>

    @AuthorizedStudent
    @GET("v1/student/office/payment/setting")
    suspend fun getPaymentSetting(
        @Query("officeId") officeId: Int,
        @Query("paymentType") paymentType: String
    ): Response<STOfficePaymentSettingRM>

    @AuthorizedStudent
    @GET("v1/student/offices/{tenantId}/{officeId}")
    suspend fun getOfficeById(
        @Path("tenantId") tenantId: String,
        @Path("officeId") officeId: Int
    ): Response<OfficeRM>

}
