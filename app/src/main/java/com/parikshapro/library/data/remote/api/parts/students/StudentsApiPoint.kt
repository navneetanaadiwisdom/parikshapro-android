package com.parikshapro.library.data.remote.api.parts.students

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftGetAllDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentGetAllDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentGetAllQueryDto
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentExportedRM
import com.parikshapro.library.types.students.StudentRM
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
 * Created by Niraj on 8/07/2025
 */
interface StudentsApiPoint {


    @Authorized
    @POST("students")
    suspend fun create(
        @Body() editDto: StudentEditDto
    ): Response<StudentRM>

    @Authorized
    @PUT("students/{id}")
    suspend fun update(
        @Path("id") id: Int,
        @Body body: RequestBody
//        @Body body: Map<String, @JvmSuppressWildcards Any?>
    ): Response<StudentRM>


    @Authorized
    @DELETE("students/{id}")
    suspend fun delete(
        @Path("id") id: Int,
    ): Response<Boolean>


    @Authorized
    @GET("students/{id}")
    suspend fun byId(
        @Path("id") id: Int
    ): Response<StudentRM>


    @Authorized
    @PUT("students/rejoin/{id}")
    suspend fun rejoin(
        @Path("id") id: Int,
        @Body body: StudentRM
//        @Body() editDto: StudentsEditDto
    ): Response<Boolean>


    @Authorized
    @POST("students/search")
    suspend fun searchAll(
        @Body() body: StudentGetAllQueryDto,
    ): Response<StudentGetAllDto>

    @Authorized
    @GET("students/unallocated")
    suspend fun getUnallocated(): Response<List<StudentRM>>



    @Authorized
    @GET("students/locker/unallocated")
    suspend fun getLockerUnallocated(): Response<List<StudentRM>>

    @Authorized
    @GET("students/excel")
    suspend fun downloadExcel(): Response<List<StudentExportedRM>>

}