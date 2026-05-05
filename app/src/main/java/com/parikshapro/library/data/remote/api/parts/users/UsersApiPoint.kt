package com.parikshapro.library.data.remote.api.parts.users

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.data.remote.api.parts.users.dto.UserEditDto
import com.parikshapro.library.types.users.AuthUserRM
import com.parikshapro.library.types.users.UserDetailRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query


/**
 * Created by Niraj on 23/06/2025
 */
interface UsersApiPoint {

    @Authorized
    @GET("users/{detailId}")
    suspend fun byDetailId(
        @Path("detailId") detailId: Int
    ): Response<UserDetailRM>

    @Authorized
    @PUT("users/update/{detailId}")
    suspend fun update(
        @Path("detailId") detailId: Int,
        @Body() editDto: UserEditDto
    ): Response<UserDetailRM>

    @Authorized
    @POST("users/changepassword")
    suspend fun changePassword(

        @Query("oldpassword") oldPassword: String,
        @Query("newpassword") newPassword: String
    ): Response<Boolean>

    @Authorized
    @POST("users/sentotp/{username}/{oldPassword}")
    suspend fun sendOtpForPasswordChange(
        @Path("username") username: String,
        @Path("oldPassword") oldPassword: String
    ): Response<Boolean>

    @Authorized
    @POST("users/resetpwd")
    suspend fun resetPassword(
        @Query("username") username: String,
        @Query("randomToken") randomToken: String,
        @Query("password") password: String
    ): Response<Boolean>
}