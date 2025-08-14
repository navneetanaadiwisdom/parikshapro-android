package com.parikshapro.library.data.remote.api.parts.tenants

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.tenants.TenantRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path


/**
 * Created by Niraj on 9/06/2025
 */
interface TenantsApiPoint {

    @Authorized
    @PUT("library/tenant/{id}")
    suspend fun update(
        @Path("id") id: String,
//        @Body body: Map<String,@JvmSuppressWildcards Any?>
        @Body() editDto: TenantEditDto
    ): Response<TenantRM>

    @Authorized
    @GET("library/tenant/{id}")
    suspend fun byId(
        @Path("id") id: String
    ): Response<TenantRM>


}