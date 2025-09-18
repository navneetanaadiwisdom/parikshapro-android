package com.parikshapro.library.ui.utilities

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.core.net.toUri
import timber.log.Timber
import java.io.File
import java.net.URLEncoder


/**
 * Created by Niraj on 19-09-2025
 */
object ShareUtilities {

    fun shareMessageOrFileViaWhatsApp(
        context: Context, savedPathOrUri: String, mimeType: String = "image/*",
        phoneNumber: String? = null, message: String
    ) {


        if (!phoneNumber.isNullOrBlank() && message.isNotBlank()) {

            shareMessageViaWhatsApp(context,phoneNumber,message)

        } else {
            shareFileViaWhatsApp(
                context, savedPathOrUri, mimeType,
                phoneNumber
            )
        }


    }

    fun shareMessageViaWhatsApp(
        context: Context,
        phoneNumber: String, message: String
    ) {

        val intent = Intent(Intent.ACTION_SEND).apply {
            setPackage("com.whatsapp")
        }


        // If number is provided, set JID
        phoneNumber?.let {
            Timber.d("phonenumber: ${it}")
            val normalizedNumber = it.replace("+", "").replace(" ", "")

            intent.action = Intent.ACTION_VIEW
//            intent.data = uriNumber
            val whatsappMessage = whatsappMessage(normalizedNumber, message)
            intent.data = whatsappMessage.toUri()
        }


        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }


    }

    fun shareFileViaWhatsApp(
        context: Context, savedPathOrUri: String, mimeType: String = "image/*",
        phoneNumber: String? = null
    ) {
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
        return "https://api.whatsapp.com/send?phone=${contactNumber}&text=${
            URLEncoder.encode(
                message,
                "UTF-8"
            ).replace("+", "%20")
        }"
    }
}