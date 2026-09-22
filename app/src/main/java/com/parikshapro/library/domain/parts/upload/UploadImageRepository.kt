package com.parikshapro.library.domain.parts.upload

import android.content.ContentResolver
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
import androidx.core.graphics.scale
import androidx.exifinterface.media.ExifInterface
import com.parikshapro.library.data.remote.api.parts.image_upload.ImageUploadApi
import com.parikshapro.library.data.remote.api.parts.image_upload.dto.ImageUploadDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.ui.utilities.files.flip
import com.parikshapro.library.ui.utilities.files.rotate
import dagger.hilt.android.qualifiers.ApplicationContext
import id.zelory.compressor.Compressor
import id.zelory.compressor.constraint.format
import id.zelory.compressor.constraint.quality
import id.zelory.compressor.constraint.resolution
import id.zelory.compressor.constraint.size
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.io.ByteArrayOutputStream
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj on 17-07-2025
 */
@Singleton
class UploadImageRepository @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val imageUploadApi: ImageUploadApi,
) {

    /**
     * Original upload image implementation.
     */
    suspend fun uploadImage(
        uri: Uri,
        type: String = com.parikshapro.library.data.DataConstants.ImageUpload.TYPE_PHOTO,
    ): DomainResult<ImageUploadDto> {
        val fileName = getFileNameFromUri(context, uri)
            ?: return DomainResult.Failure(Throwable("File not found"))

        val tempFile = File(context.cacheDir, fileName)

        val contentResolver = context.contentResolver
        contentResolver.openInputStream(uri)?.use { inputStream ->
            tempFile.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        } ?: return DomainResult.Failure(Throwable("Unable to open input stream from URI"))

        // MIME check (skip GIF compression)
        val mime = context.contentResolver.getType(uri) ?: guessMimeFromName(fileName)
        val fileForUpload = if (mime?.lowercase()?.contains("gif") == true) {
            tempFile
        } else {
            compressIfNeeded(context, tempFile)
        }

        val uploadResult = imageUploadApi.upload(fileForUpload, type)

        when (uploadResult) {
            is ApiResult.Success -> {
                return DomainResult.Success(uploadResult.data)
            }

            is ApiResult.Exception -> {
                uploadResult.throwable.printStackTrace()
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable(uploadResult.message))
            }
        }

        return DomainResult.Failure(Throwable("unable to upload Image"))
    }

    /**
     * Upload image v2 using Compressor library for optimized image compression.
     */
    suspend fun uploadImageV2(
        uri: Uri,
        type: String = com.parikshapro.library.data.DataConstants.ImageUpload.TYPE_PHOTO,
    ): DomainResult<ImageUploadDto> {
        return withContext(Dispatchers.IO) {
            val fileName = getFileNameFromUri(context, uri)
                ?: "upload_${System.currentTimeMillis()}.jpg"

            val tempFile = File(context.cacheDir, fileName)

            try {
                val contentResolver = context.contentResolver
                contentResolver.openInputStream(uri)?.use { inputStream ->
                    tempFile.outputStream().use { outputStream ->
                        inputStream.copyTo(outputStream)
                    }
                } ?: return@withContext DomainResult.Failure(Throwable("Unable to open input stream from URI"))

                val mime = contentResolver.getType(uri) ?: guessMimeFromName(fileName)
                val fileForUpload = if (mime?.lowercase()?.contains("gif") == true) {
                    tempFile
                } else {
                    try {
                        Compressor.compress(context, tempFile) {
                            resolution(MAX_DIMENSION, MAX_DIMENSION)
                            quality(QUALITY_START)
                            format(Bitmap.CompressFormat.JPEG)
                            size(ONE_MB)
                        }
                    } catch (e: Exception) {
                        Timber.e(e, "Compression with Compressor failed, falling back to temp file or custom compression")
                        compressIfNeeded(context, tempFile)
                    }
                }

                val uploadResult = imageUploadApi.upload(fileForUpload, type)

                // Cleanup compressed file if created
                if (fileForUpload.exists() && fileForUpload != tempFile) {
                    fileForUpload.delete()
                }

                when (uploadResult) {
                    is ApiResult.Success -> {
                        DomainResult.Success(uploadResult.data)
                    }
                    is ApiResult.Exception -> {
                        uploadResult.throwable.printStackTrace()
                        DomainResult.Failure(uploadResult.throwable)
                    }
                    is ApiResult.Message -> {
                        DomainResult.Failure(Throwable(uploadResult.message))
                    }
                }
            } catch (e: Exception) {
                Timber.e(e, "Error uploading image v2")
                DomainResult.Failure(e)
            } finally {
                if (tempFile.exists()) {
                    tempFile.delete()
                }
            }
        }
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

    private fun guessMimeFromName(name: String): String? = when {
        name.endsWith(".jpg", ignoreCase = true) || name.endsWith(".jpeg", ignoreCase = true) -> "image/jpeg"
        name.endsWith(".png", ignoreCase = true) -> "image/png"
        name.endsWith(".webp", ignoreCase = true) -> "image/webp"
        name.endsWith(".gif", ignoreCase = true) -> "image/gif"
        else -> null
    }

    private fun compressIfNeeded(context: Context, src: File): File {
        if (!src.exists() || src.length() <= ONE_MB) return src

        // Decode bounds
        val optsBounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        src.inputStream().use { BitmapFactory.decodeStream(it, null, optsBounds) }
        val (origW, origH) = optsBounds.outWidth to optsBounds.outHeight
        if (origW <= 0 || origH <= 0) return src // not an image; upload as-is

        // Compute inSampleSize for downscaling
        val sampleSize = computeInSampleSize(origW, origH, MAX_DIMENSION, MAX_DIMENSION)

        // Decode bitmap
        val opts = BitmapFactory.Options().apply {
            inJustDecodeBounds = false
            inSampleSize = sampleSize
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }
        val decoded =
            src.inputStream().use { BitmapFactory.decodeStream(it, null, opts) } ?: return src

        // Apply EXIF rotation
        val rotated = try {
            val orientation = ExifInterface(src.absolutePath).getAttributeInt(
                ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL
            )
            when (orientation) {
                ExifInterface.ORIENTATION_ROTATE_90 -> decoded.rotate(90f)
                ExifInterface.ORIENTATION_ROTATE_180 -> decoded.rotate(180f)
                ExifInterface.ORIENTATION_ROTATE_270 -> decoded.rotate(270f)
                ExifInterface.ORIENTATION_TRANSPOSE -> decoded.rotate(90f, flipH = true)
                ExifInterface.ORIENTATION_TRANSVERSE -> decoded.rotate(270f, flipH = true)
                ExifInterface.ORIENTATION_FLIP_HORIZONTAL -> decoded.flip(horizontal = true)
                ExifInterface.ORIENTATION_FLIP_VERTICAL -> decoded.flip(horizontal = false)
                else -> decoded
            }
        } catch (_: Exception) {
            decoded
        }

        // Scale further if still bigger than MAX_DIMENSION after rotation
        val finalBitmap = if (rotated.width > MAX_DIMENSION || rotated.height > MAX_DIMENSION) {
            val ratio = minOf(
                MAX_DIMENSION / rotated.width.toFloat(),
                MAX_DIMENSION / rotated.height.toFloat()
            )
            val w = (rotated.width * ratio).toInt().coerceAtLeast(1)
            val h = (rotated.height * ratio).toInt().coerceAtLeast(1)
            rotated.scale(w, h, filter = true)
                .also { if (it != rotated) rotated.recycle() }
        } else rotated

        // Output file (JPEG)
        val outFile = File(context.cacheDir, "cmp_${src.nameWithoutExtension}.jpg")

        // Try compressing with decreasing quality until <= 1MB or min quality
        val compressedBytes = compressToUnderLimit(finalBitmap)
        outFile.outputStream().use { it.write(compressedBytes) }

        // Clean up bitmaps
        if (!finalBitmap.isRecycled) finalBitmap.recycle()

        // If compressed file somehow bigger, fallback to original
        return if (outFile.exists() && (outFile.length() < src.length())) outFile else src
    }

    private fun compressToUnderLimit(
        bitmap: Bitmap,
        maxSize: Long = ONE_MB,
        minQuality: Int = QUALITY_MIN,
        startQuality: Int = QUALITY_START,
    ): ByteArray {
        var q = startQuality
        while (true) {
            val bos = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, q, bos)
            val bytes = bos.toByteArray()
            bos.close()
            if (bytes.size <= maxSize || q <= minQuality) return bytes
            q -= 5
        }
    }

    private fun computeInSampleSize(origW: Int, origH: Int, reqW: Int = MAX_DIMENSION, reqH: Int = MAX_DIMENSION): Int {
        var inSample = 1
        if (origH > reqH || origW > reqW) {
            val halfH = origH / 2
            val halfW = origW / 2
            while ((halfH / inSample) >= reqH && (halfW / inSample) >= reqW) {
                inSample *= 2
            }
        }
        return inSample.coerceAtLeast(1)
    }

    companion object {
        private const val ONE_MB: Long = 1_048_576
        private const val MAX_DIMENSION = 1920          // max width/height in pixels
        private const val QUALITY_START = 80            // initial JPEG quality
        private const val QUALITY_MIN = 60              // lowest quality we allow
    }
}
