package com.parikshapro.library.data.remote.api.parts.image_upload

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject

import kotlinx.coroutines.withContext
import okhttp3.RequestBody.Companion.toRequestBody

/**
 * Created by Niraj on 17-07-2025
 */
class ImageUploadApi @Inject constructor(
    val apiPoint: ImageUploadApiPoint

) {

    suspend fun upload(
        file: File,
        type: String = DataConstants.ImageUpload.TYPE_PHOTO

    ) = withContext(
        Dispatchers.IO
    ) {

        val fileName = file.name
        val requestFile: RequestBody = file.asRequestBody("multipart/form-data".toMediaTypeOrNull())

        val map: MutableMap<String, RequestBody> = mutableMapOf()

//        val signaturePart = createPartFromString(signature)
        map.put("type", createPartFromString(type))






        return@withContext handleApi {
            apiPoint.upload(
                map,
                MultipartBody.Part.createFormData("file", file.name, requestFile)
            )
        }

    }

    fun createPartFromString(stringData: String): RequestBody {
        return stringData.toRequestBody("text/plain".toMediaTypeOrNull())
    }


}