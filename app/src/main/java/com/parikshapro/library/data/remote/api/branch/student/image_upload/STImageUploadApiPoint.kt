package com.parikshapro.library.data.remote.api.branch.student.image_upload

import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.data.remote.api.parts.image_upload.dto.ImageUploadDto
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.PartMap

/**
 * Student-authorized image upload API endpoint.
 */
interface STImageUploadApiPoint {

    @AuthorizedStudent
    @Multipart
    @POST("uploadImage")
    suspend fun upload(
        @PartMap partMap: MutableMap<String, RequestBody>,
        @Part file: MultipartBody.Part
    ): Response<ImageUploadDto>
}
