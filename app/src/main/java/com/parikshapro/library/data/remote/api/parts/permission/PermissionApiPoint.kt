package com.parikshapro.library.data.remote.api.parts.permission

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.permission.dto.ClientOtpDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * Created by Niraj on 04-03-2025
 */
interface PermissionApiPoint {

    @Authorized
    @POST("permission")
    suspend fun requestPermission(
        @Body body: ClientOtpDto
    ): Response<ClientOtpDto>

    @Authorized
    @GET("permission")
    suspend fun verifyPermission(
        @Query("otp") otp: String,
        @Query("id") id: Int
    ): Response<Boolean>
}
