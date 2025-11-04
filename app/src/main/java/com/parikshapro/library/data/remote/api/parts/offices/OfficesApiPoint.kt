package com.parikshapro.library.data.remote.api.parts.offices

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.types.offices.OfficePaymentSettingRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.payments.PaymentRM
import com.parikshapro.library.types.shifts.ShiftRM
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query


/**
 * Created by Niraj on 24/06/2025
 */
interface OfficesApiPoint {

    @Authorized
    @POST("library/office")
    suspend fun create(
        @Body() editDto: OfficeEditDto
    ): Response<OfficeRM>

    @Authorized
    @PUT("library/office/{id}")
    suspend fun update(
        @Path("id") id: Int,
        @Body body: Map<String,@JvmSuppressWildcards Any?>
    ): Response<OfficeRM>
    @Authorized
    @PUT("library/office/{id}")
    suspend fun updateRaw(
        @Path("id") id: Int,
        @Body body: RequestBody
    ): Response<OfficeRM>

    @Authorized
    @DELETE("library/office/{id}")
    suspend fun delete(
        @Path("id") id: Int,
    ): Response<Boolean>


    @Authorized
    @GET("library/office/{id}")
    suspend fun byId(
        @Path("id") id: Int
    ): Response<OfficeRM>

    @Authorized
    @GET("library/office")
    suspend fun getAll(

        @Query("size") size: Int,
        @Query("page") page: Int,
    ): Response<OfficeGetAllDto>


    @Authorized
    @GET("library/office/client/{tenantId}")
    suspend fun getAllClientForTenant(
        @Path("tenantId") tenantId: String
    ): Response<List<OfficeRM>>


    @Authorized
    @GET("library/office/payment/setting")
    suspend fun getPaymentSetting(
        @Query("officeId") officeId: Int,
        @Query("paymentType") paymentType: String
    ): Response<OfficePaymentSettingRM>

}