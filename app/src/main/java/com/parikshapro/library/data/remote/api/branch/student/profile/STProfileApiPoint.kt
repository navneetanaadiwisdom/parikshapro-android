package com.parikshapro.library.data.remote.api.branch.student.profile

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.types.branch.student.STProfileRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT

/**
 * Created by Niraj Agent on 16-09-2026
 */
interface STProfileApiPoint {

    @AuthorizedStudent
    @GET("v1/student/profile")
    suspend fun getProfile(): Response<STProfileRM>

    @AuthorizedStudent
    @PUT("v1/student/profile")
    suspend fun updateProfile(@Body profile: STProfileRM): Response<STProfileRM>
}
