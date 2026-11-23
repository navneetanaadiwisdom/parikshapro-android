package com.parikshapro.library.data.remote.api.parts.auth

import com.parikshapro.library.data.remote.api.parts.auth.dto.TenantCreateDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserGoogleLoginDto
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.data.remote.api.parts.tenants.internal.OnlyTenant
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.types.users.AuthGoogleUserRM
import com.parikshapro.library.types.users.AuthUserRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query


/**
 * Created by Niraj on 8/06/2025
 */
interface AuthApiPoint {

    @GET("library/tenant/validate/{tenantId}")
    suspend fun validateTenant(
        @Path("tenantId") tenantId: String
    ): Response<TenantRM>

    @POST("library/tenant/create")
    suspend fun createTenant(
        @Body() body: TenantCreateDto
    ): Response<TenantRM>


    @OnlyTenant
    @FormUrlEncoded
    @POST("login")
    suspend fun loginOwner(
        @Field("username") username: String,
        @Field("password") password: String
    ): Response<AuthUserRM>


    @FormUrlEncoded
    @POST("login")
    suspend fun loginStudent(
        @Field("username") username: String,
        @Field("password") password: String
    ): Response<AuthUserRM>

    @OnlyTenant
    @POST("users/google/login")
    suspend fun googleLoginByTenant(
        @Body() body: UserGoogleLoginDto
    ): Response<AuthGoogleUserRM>


    @POST("users/google/login")
    suspend fun googleLoginByStudent(
        @Body() body: UserGoogleLoginDto
    ): Response<AuthGoogleUserRM>
    /**
     * if (response.isSuccessful) {
     *     val token = response.headers()["X-Auth-Token"]
     *     val tenant = response.body()
     *
     *     if (token != null && tenant != null) {
     *         // Use the token and tenant here
     *         saveToken(token) // e.g., to DataStore
     *     }
     * } else {
     *     // handle error body
     * }
     */



    @POST("users/signup")
    suspend fun signupStudent(
        @Body() body: UserSignupDto
    ): Response<Boolean>

    @OnlyTenant
    @POST("users/signup")
    suspend fun signupOwner(
        @Body() body: UserSignupDto
    ): Response<Boolean>

    @OnlyTenant
    @GET("users/resend/code/{username}")
    suspend fun signupResendCodeOwner(
        @Path("username") username: String
    ): Response<Boolean>

    @GET("users/resend/code/{username}")
    suspend fun signupResendCodeStudent(
        @Path("username") username: String
    ): Response<Boolean>


    @OnlyTenant
    @PUT("users/activate/{code}")
    suspend fun userActivateOwner(
        @Path("code") code: String
    ): Response<Boolean>

    @PUT("users/activate/{code}")
    suspend fun userActivateStudent(
        @Path("code") code: String
    ): Response<Boolean>



    @OnlyTenant
    @PUT("users/forgotpwd/{username}")
    suspend fun forgotPassword(
        @Path("username") username: String
    ): Response<Boolean>


    @OnlyTenant
    @POST("users/forgotpwd/resendcode/{username}")
    suspend fun forgotPasswordResendCode(
        @Path("username") username: String
    ): Response<Boolean>


    @OnlyTenant
    @POST("users/resetpwd")
    suspend fun resetPassword(
        @Query("username") username: String,
        @Query("password") password: String,
        @Query("randomToken") randomToken: String
    ): Response<Boolean>

    @PUT("students/forgotpwd/{username}")
    suspend fun forgotPasswordStudent(
        @Path("username") username: String
    ): Response<Boolean>

    @POST("students/forgotpwd/resendcode/{username}")
    suspend fun forgotPasswordResendCodeStudent(
        @Path("username") username: String
    ): Response<Boolean>

    @POST("students/resetpwd")
    suspend fun resetPasswordStudent(
        @Query("username") username: String,
        @Query("password") password: String,
        @Query("randomToken") randomToken: String
    ): Response<Boolean>

}
