package com.parikshapro.library.ui.owner.sections.seats.inputs

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles

/**
 * Created by Niraj Agent on 29-08-2026
 */
@Composable
fun OWSeatRequestConflictAlert(
    conflictCount: Int,
    onView: () -> Unit,
    onIgnore: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Request Conflict",
                style = TdResTextStyles.h6Medium
            )
        },
        text = {
            Text(
                text = "There are $conflictCount different request(s) for the selected shift and seat.",
                style = TdResTextStyles.p2
            )
        },
        confirmButton = {
            Button(
                onClick = onView,
                colors = ButtonDefaults.buttonColors(
                    containerColor = TdResColors.ParikshaProPurple
                ),
                shape = RoundedCornerShape(TdResDimens.dp12)
            ) {
                Text("View")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onIgnore
            ) {
                Text(
                    "Ignore",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        },
        shape = RoundedCornerShape(TdResDimens.dp24),
        containerColor = MaterialTheme.colorScheme.surface
    )
}
