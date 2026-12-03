package com.parikshapro.library.data.remote.api.branch.student.image_upload

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

/**
 * Student-authorized image upload API wrapper.
 */
class STImageUploadApi @Inject constructor(
    val apiPoint: STImageUploadApiPoint
) {

    suspend fun upload(
        file: File,
        type: String = DataConstants.ImageUpload.TYPE_PHOTO
    ) = withContext(Dispatchers.IO) {
        val requestFile: RequestBody = file.asRequestBody("multipart/form-data".toMediaTypeOrNull())
        val map: MutableMap<String, RequestBody> = mutableMapOf(
            "type" to createPartFromString(type)
        )

        return@withContext handleApi {
            apiPoint.upload(
                map,
                MultipartBody.Part.createFormData("file", file.name, requestFile)
            )
        }
    }

    private fun createPartFromString(stringData: String): RequestBody {
        return stringData.toRequestBody("text/plain".toMediaTypeOrNull())
    }
}
