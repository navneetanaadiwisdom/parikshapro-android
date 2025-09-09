package com.parikshapro.library.domain.parts.upload

import android.content.ContentResolver
import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.parikshapro.library.data.remote.api.parts.image_upload.ImageUploadApi
import com.parikshapro.library.data.remote.api.parts.image_upload.dto.ImageUploadDto
import com.parikshapro.library.data.remote.api.parts.shifts.ShiftsApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import timber.log.Timber
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.collections.get


/**
 * Created by Niraj on 17-07-2025
 */
@Singleton
class UploadImageRepository @Inject constructor(

    @ApplicationContext private val context: Context,
    private val imageUploadApi: ImageUploadApi,

) {

    suspend fun uploadImage(uri: Uri): DomainResult<ImageUploadDto> {

        /*val file: File?
        try {
            file  = compressFile(uri)

        }catch (e: Exception) {
            Timber.e("unable to proccess file")
            return  DomainResult.Failure(Throwable("unable to process file"))
        }*/

        val fileName = getFileNameFromUri(context, uri)

        if(fileName==null){
          return  DomainResult.Failure(Throwable("File not found"))
        }

        val tempFile = File(context.cacheDir, fileName)

        val contentResolver = context.contentResolver
        contentResolver.openInputStream(uri)?.use { inputStream ->
            tempFile.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        } ?:  return  DomainResult.Failure(Throwable("Unable to open input stream from URI"))




        val uploadResult = imageUploadApi.upload(
            tempFile,
        )

        var uploadDto: ImageUploadDto? = null
        when (uploadResult) {
            is ApiResult.Success -> {
                uploadDto = uploadResult.data
                return DomainResult.Success(uploadDto)
            }

            is ApiResult.Exception -> {
                uploadResult.throwable.printStackTrace()
//                return DomainResult.Failure(Throwable("unable to upload Image"))
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${uploadResult.message}"))
            }
        }

                return DomainResult.Failure(Throwable("unable to upload Image"))



    }


    private fun getFileNameFromUri(context: Context, uri: Uri): String? {
        return when (uri.scheme) {
            ContentResolver.SCHEME_CONTENT -> {
                val cursor = context.contentResolver.query(uri, null, null, null, null)
                cursor?.use {
                    val nameIndex = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (it.moveToFirst() && nameIndex != -1) {
                        return it.getString(nameIndex)
                    }
                }
                null
            }
            ContentResolver.SCHEME_FILE -> {
                uri.path?.let { File(it).name }
            }
            else -> null
        }
    }

//
//    private suspend fun compressFile(uri: Uri): File {
//        val file  = Compress.with(context, uri).concrete {
//            withMaxHeight(400f)
//            withMaxWidth(400f)
//        }.get(Dispatchers.IO)
//
//        return file
//    }


}