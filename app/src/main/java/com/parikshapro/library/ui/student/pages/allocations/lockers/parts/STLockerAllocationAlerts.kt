package com.parikshapro.library.ui.student.pages.allocations.lockers.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.v2.buttons.SolidButtonV2Widget

@Composable
fun STLockerAllocationAlerts(
    submittedRequestType: String?,
    onOk: () -> Unit = {}
) {
    if (submittedRequestType == null) return

    val message = when (submittedRequestType) {
        DataConstants.LockerAllocationRequest.TYPE_BOOKING ->
            "Your locker booking request has\nbeen submitted.\nApproval from library pending."
        DataConstants.LockerAllocationRequest.TYPE_REMOVE ->
            "Your locker removal request has\nbeen submitted.\nApproval from library pending."
        else ->
            "Your locker change request has\nbeen submitted.\nApproval from library pending."
    }

    Dialog(onDismissRequest = onOk) {
        STLockerAllocationStatusContent(
            title = "Request Submitted",
            message = message,
            onOk = onOk
        )
    }
}

@Composable
private fun STLockerAllocationStatusContent(
    title: String,
    message: String,
    onOk: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = TdResColors.blendColors(
            MaterialTheme.colorScheme.onSurface.copy(0.02f),
            MaterialTheme.colorScheme.background
        )
    ) {
        Column(
            modifier = Modifier.padding(TdResDimens.dp12),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
            ) {
                Box(
                    modifier = Modifier
                        .size(TdResDimens.dp64)
                        .background(TdResColors.ParikshaProYellow95, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_clock),
                        contentDescription = null,
                        tint = TdResColors.ParikshaProYellow30,
                        modifier = Modifier.size(TdResDimens.dp32)
                    )
                }

                Text(
                    text = title,
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        MaterialTheme.colorScheme.surface.copy(alpha = 0.74f),
                        RoundedCornerShape(TdResDimens.dp24)
                    )
                    .border(
                        width = TdResDimens.dp1,
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(TdResDimens.dp24)
                    )
                    .padding(TdResDimens.dp24),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = message,
                    style = TdResTextStyles.h5,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.87f)
                )

                Spacer(modifier = Modifier.height(TdResDimens.dp24))

                SolidButtonV2Widget(
                    label = "Ok",
                    onClick = onOk,
                    colorPrimary = TdResColors.ParikshaProPurple,
                    enabled = true
                )
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
fun STLockerAllocationStatusDialogPreview() {
    ParikshaProLibraryTheme {
        Box(Modifier.padding(TdResDimens.dp24)) {
            STLockerAllocationStatusContent(
                title = "Request Submitted",
                message = "Your locker change request has\nbeen submitted.\nApproval from library pending.",
                onOk = {}
            )
        }
    }
}
