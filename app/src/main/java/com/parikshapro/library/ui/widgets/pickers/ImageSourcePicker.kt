package com.parikshapro.library.ui.widgets.pickers

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.parikshapro.library.ui.resources.values.TdResDimens
import java.io.File


/**
 * Created by Niraj on 02-11-2025
 */
@Composable
fun ImageSourcePicker(
    show: Boolean,
    onDismiss: () -> Unit,
    onPicked: (Uri?) -> Unit,
) {
    val context = LocalContext.current

    // -- Create destination Uri for camera capture when user taps "Camera"
    fun createImageUri(context: Context): Uri? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val values = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, "IMG_${System.currentTimeMillis()}.jpg")
                put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/AppPhotos")
            }
            context.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
        } else {
            val imagesDir =
                File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "AppPhotos")
            if (!imagesDir.exists()) imagesDir.mkdirs()
            val photoFile = File(imagesDir, "IMG_${System.currentTimeMillis()}.jpg")
            FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                photoFile
            )
        }
    }

    // Gallery launcher (your existing contract)
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        onDismiss()
        onPicked(uri)
    }

    // Camera launcher (captures into the given Uri)
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success: Boolean ->
        val out = if (success) pendingCameraUri else null
        pendingCameraUri = null
        onDismiss()
        onPicked(out)
    }

    if (show) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Choose Option") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
                    ListItem(
                        headlineContent = { Text("Camera") },
                        modifier = Modifier .clip(RoundedCornerShape(12.dp))
                            .clickable {
                            val dest = createImageUri(context)
                            pendingCameraUri = dest
                            if (dest != null) cameraLauncher.launch(dest) else onPicked(null)
                        }
                    )
                    ListItem(
                        headlineContent = { Text("Gallery") },
                        modifier = Modifier .clip(RoundedCornerShape(12.dp))
                            .clickable {
                            galleryLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        }
                    )
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = onDismiss) { Text("Cancel") }
            }
        )
    }
}