package com.parikshapro.library.ui.sections.appupdate

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text


/**
 * Created by Niraj on 18-02-2026
 */
@Composable
fun ForceUpdateDialog(
    onUpdateClick: () -> Unit
) {
    AlertDialog(
        onDismissRequest = { }, // cannot dismiss
        confirmButton = {
            Button(onClick = onUpdateClick) {
                Text("Update")
            }
        },
        title = {
            Text("Update Required")
        },
        text = {
            Text("A new version is required to continue using the app.")
        }
    )
}