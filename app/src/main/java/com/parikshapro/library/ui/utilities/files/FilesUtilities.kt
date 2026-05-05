package com.parikshapro.library.ui.utilities.files

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.core.content.FileProvider
import androidx.core.net.toUri
import okhttp3.ResponseBody
import java.io.File
import java.io.FileOutputStream
import java.net.URLEncoder

/**
 * Created by Niraj on 17-09-2025
 */
object FilesUtilities {

    /// result is either a content:// URI string (API 29+) or an absolute file path (API ≤ 28)
    fun saveBitmapToDownloads(activity: Activity, bitmap: Bitmap, fileName: String, asImage: Boolean = true, asPdf: Boolean = false ): String? {
        if(asPdf){
            // Build PDF page
            val pdf = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(bitmap.width, bitmap.height, 1).create()
            val page = pdf.startPage(pageInfo)
            page.canvas.drawBitmap(bitmap, 0f, 0f, null)
            pdf.finishPage(page)

            // Save
            val path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                saveAsPdfToDownloadsApi29Plus(
                    activity,
                    fileName,
                    pdf
                )
            } else {
                saveAsPdfToDownloadsLegacy(fileName, pdf)
            }
            pdf.close()
            return path;
        }

        if(asImage){
            val path = saveAsImageToDownloads(
                context= activity, bitmap, fileName
            )

            return  path
        }

        return null


    }

    fun shareFileViaWhatsApp(context: Context, savedPathOrUri: String, mimeType: String = "image/*",
                             phoneNumber: String? = null) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = mimeType
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            setPackage("com.whatsapp")
        }

        val uri: Uri = if (savedPathOrUri.startsWith("content://")) {
            // MediaStore (API 29+)
            savedPathOrUri.toUri()
        } else {
            // Legacy file path (API 28-), wrap with FileProvider
            val file = File(savedPathOrUri)
            FileProvider.getUriForFile(
                context,
                "${context.packageName}.provider", // must match manifest authority
                file
            )
        }

        intent.putExtra(Intent.EXTRA_STREAM, uri)

        // If number is provided, set JID
        /*phoneNumber?.let {
            Timber.d("phonenumber: ${it}")
            val normalizedNumber = it.replace("+", "").replace(" ", "")
            val jid = "${normalizedNumber}@s.whatsapp.net"
            intent.putExtra("jid", jid)
//            intent.putExtra("phone", normalizedNumber
                val uriNumber = "https://wa.me/$normalizedNumber".toUri()
//            intent.action = Intent.ACTION_VIEW
//            intent.data = uriNumber
            val whatsappMessage = whatsappMessage(normalizedNumber, "Here is your receipt")
            intent.data = whatsappMessage.toUri()
        }*/


        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }


    }

    fun whatsappMessage(contactNumber: String, message: String): String {
        return  "https://api.whatsapp.com/send?phone=${contactNumber}&text=${URLEncoder.encode(message, "UTF-8").replace("+", "%20")}"
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    private fun saveAsPdfToDownloadsApi29Plus(
        context: Context,
        fileName: String,
        pdf: PdfDocument
    ): String? {
        val resolver = context.contentResolver
        val values = ContentValues().apply {
            put(MediaStore.Downloads.DISPLAY_NAME, fileName)
            put(MediaStore.Downloads.MIME_TYPE, "application/pdf")
            put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
            put(MediaStore.Downloads.IS_PENDING, 1)
        }

        val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
            ?: return null

        resolver.openOutputStream(uri)?.use { out ->
            pdf.writeTo(out)
        }

        values.clear()
        values.put(MediaStore.Downloads.IS_PENDING, 0)
        resolver.update(uri, values, null, null)

        return uri.toString()
    }

    @Suppress("DEPRECATION")
    private fun saveAsPdfToDownloadsLegacy(
        fileName: String,
        pdf: PdfDocument
    ): String? {
        val downloads =
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        if (!downloads.exists()) downloads.mkdirs()

        val file = File(downloads, fileName)
        FileOutputStream(file).use { out -> pdf.writeTo(out) }
        return file.absolutePath
    }


    /**
     * Save a bitmap into Downloads (or Pictures) and return a URI string (for API29+)
     * or an absolute file path (for legacy). Returns null on failure.
     */
    private fun saveAsImageToDownloads(
        context: Context,
        bitmap: Bitmap,
        fileName: String,                // e.g. "receipt_123.png"
        mimeType: String = "image/png",  // or "image/jpeg"
        usePicturesFolder: Boolean = false // if true, use Pictures instead of Downloads
    ): String? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            saveAsImageToDownloadsApi29Plus(context, bitmap, fileName, mimeType, usePicturesFolder)
        } else {
            saveAsImageToDownloadsLegacy(bitmap, fileName, mimeType)
        }
    }




    @RequiresApi(Build.VERSION_CODES.Q)
    private fun saveAsImageToDownloadsApi29Plus(
        context: Context,
        bitmap: Bitmap,
        fileName: String,
        mimeType: String,
        usePicturesFolder: Boolean
    ): String? {
        val resolver = context.contentResolver
        val relative = if (usePicturesFolder) Environment.DIRECTORY_PICTURES else Environment.DIRECTORY_DOWNLOADS
        val collection = when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q -> {
                // MediaStore has dedicated URIs
                if (usePicturesFolder) MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)
                else MediaStore.Downloads.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)
            }
            else -> MediaStore.Downloads.EXTERNAL_CONTENT_URI
        }

        val values = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
            put(MediaStore.MediaColumns.MIME_TYPE, mimeType)
            put(MediaStore.MediaColumns.RELATIVE_PATH, relative)
            put(MediaStore.MediaColumns.IS_PENDING, 1)
        }

        val uri = resolver.insert(collection, values) ?: return null

        resolver.openOutputStream(uri)?.use { out ->
            val format = if (mimeType.contains("jpeg") || mimeType.contains("jpg")) Bitmap.CompressFormat.JPEG else Bitmap.CompressFormat.PNG
            val quality = if (format == Bitmap.CompressFormat.JPEG) 90 else 100
            bitmap.compress(format, quality, out)
        } ?: return null

        values.clear()
        values.put(MediaStore.MediaColumns.IS_PENDING, 0)
        resolver.update(uri, values, null, null)

        return uri.toString()
    }

    // Legacy: write to Environment.getExternalStoragePublicDirectory
    @Suppress("DEPRECATION")
    private fun saveAsImageToDownloadsLegacy(
        bitmap: Bitmap,
        fileName: String,
        mimeType: String
    ): String? {
        val downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        if (!downloads.exists()) downloads.mkdirs()
        val file = File(downloads, fileName)
        FileOutputStream(file).use { out ->
            val format = if (mimeType.contains("jpeg") || mimeType.contains("jpg")) Bitmap.CompressFormat.JPEG else Bitmap.CompressFormat.PNG
            val quality = if (format == Bitmap.CompressFormat.JPEG) 90 else 100
            bitmap.compress(format, quality, out)
        }
        return file.absolutePath
    }


    fun saveFileToDownloads(context: Context, responseBody: ResponseBody, fileName: String, mimeType: String): String? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            saveFileToDownloadsApi29Plus(context, responseBody, fileName, mimeType)
        } else {
            saveFileToDownloadsLegacy(responseBody, fileName)
        }
    }

    fun saveTextFileToDownloads(context: Context, content: String, fileName: String, mimeType: String = "text/csv"): String? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            saveTextFileToDownloadsApi29Plus(context, content, fileName, mimeType)
        } else {
            saveTextFileToDownloadsLegacy(content, fileName)
        }
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    private fun saveTextFileToDownloadsApi29Plus(
        context: Context,
        content: String,
        fileName: String,
        mimeType: String
    ): String? {
        val resolver = context.contentResolver
        val values = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
            put(MediaStore.MediaColumns.MIME_TYPE, mimeType)
            put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
            put(MediaStore.MediaColumns.IS_PENDING, 1)
        }

        val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values) ?: return null

        resolver.openOutputStream(uri)?.use { out ->
            out.write(content.toByteArray())
        } ?: return null

        values.clear()
        values.put(MediaStore.MediaColumns.IS_PENDING, 0)
        resolver.update(uri, values, null, null)

        return uri.toString()
    }

    @Suppress("DEPRECATION")
    private fun saveTextFileToDownloadsLegacy(
        content: String,
        fileName: String
    ): String? {
        val downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        if (!downloads.exists()) downloads.mkdirs()
        val file = File(downloads, fileName)
        FileOutputStream(file).use { out ->
            out.write(content.toByteArray())
        }
        return file.absolutePath
    }


    @RequiresApi(Build.VERSION_CODES.Q)
    private fun saveFileToDownloadsApi29Plus(
        context: Context,
        responseBody: ResponseBody,
        fileName: String,
        mimeType: String
    ): String? {
        val resolver = context.contentResolver
        val values = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
            put(MediaStore.MediaColumns.MIME_TYPE, mimeType)
            put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
            put(MediaStore.MediaColumns.IS_PENDING, 1)
        }

        val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values) ?: return null

        resolver.openOutputStream(uri)?.use { out ->
            responseBody.byteStream().copyTo(out)
        } ?: return null

        values.clear()
        values.put(MediaStore.MediaColumns.IS_PENDING, 0)
        resolver.update(uri, values, null, null)

        return uri.toString()
    }

    @Suppress("DEPRECATION")
    private fun saveFileToDownloadsLegacy(
        responseBody: ResponseBody,
        fileName: String
    ): String? {
        val downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        if (!downloads.exists()) downloads.mkdirs()
        val file = File(downloads, fileName)
        FileOutputStream(file).use { out ->
            responseBody.byteStream().copyTo(out)
        }
        return file.absolutePath
    }


}