package com.parikshapro.library.data.remote.api.branch.student.users

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

/**
 * Created by Niraj on 29-10-2026
 */
interface STUsersApiPoint {

    @AuthorizedStudent
    @FormUrlEncoded
    @POST("students/changepassword")
    suspend fun changePassword(
        @Field("oldpassword") oldPassword: String,
        @Field("newpassword") newPassword: String
    ): Response<Boolean>

    suspend fun changePasswordStudent(
        oldPassword: String,
        newPassword: String
    ): Response<Boolean> = changePassword(oldPassword, newPassword)
}
