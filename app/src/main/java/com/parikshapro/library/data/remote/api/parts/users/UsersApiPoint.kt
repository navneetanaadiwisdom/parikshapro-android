package com.parikshapro.library.data.remote.api.parts.users

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.data.remote.api.parts.users.dto.UserEditDto
import com.parikshapro.library.types.users.AuthUserRM
import com.parikshapro.library.types.users.UserDetailRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path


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
    @PUT("users/{userId}")
    suspend fun update(
        @Path("userId") userId: Int,
        @Body() editDto: UserEditDto
    ): Response<AuthUserRM>


}