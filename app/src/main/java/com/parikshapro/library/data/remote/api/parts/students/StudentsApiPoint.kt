package com.parikshapro.library.data.remote.api.parts.students

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftGetAllDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentGetAllDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


/**
 * Created by Niraj on 8/07/2025
 */
interface StudentsApiPoint {

    @Authorized
    @GET("library/students/search")
    suspend fun searchAll(

        @Path("status") status: String,
        @Query("size") size: Int,
        @Query("page") page: Int,
    ): Response<StudentGetAllDto>
}