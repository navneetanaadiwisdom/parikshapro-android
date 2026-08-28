package com.parikshapro.library.ui.student.pages.join.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.v2.buttons.SolidButtonV2Widget

/**
 * Created by Niraj Agent on 25-08-2026
 */

@Composable
fun STJoinLibraryAlerts(
    isSuccess: Boolean = false,
    isAlreadyJoined: Boolean = false,
    isAlreadyRequested: Boolean = false,
    onGoToSpace: () -> Unit = {},
    onDismiss: () -> Unit = {}
) {
    if (isSuccess || isAlreadyRequested) {
        STJoinLibraryStatusDialog(
            title = if (isAlreadyRequested) "Already Requested" else "Request Submitted",
            message = "Approval from library is\npending.",
            icon = R.drawable.ic_if_clock,
            iconBgColor = TdResColors.ParikshaProYellow95,
            iconTint = TdResColors.ParikshaProYellow30,
            onGoToSpace = onGoToSpace,
            onDismiss = onDismiss
        )
    } else if (isAlreadyJoined) {
        STJoinLibraryStatusDialog(
            title = "Already Joined",
            message = "You are already a member\nof this library.",
            icon = R.drawable.ic_if_tick_square,
            iconBgColor = TdResColors.ParikshaProPurple.copy(alpha = 0.1f),
            iconTint = TdResColors.ParikshaProPurple,
            onGoToSpace = onGoToSpace,
            onDismiss = onDismiss
        )
    }
}

@Composable
private fun STJoinLibraryStatusDialog(
    title: String,
    message: String,
    icon: Int,
    iconBgColor: Color,
    iconTint: Color,
    onGoToSpace: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        STJoinLibraryStatusContent(
            title = title,
            message = message,
            icon = icon,
            iconBgColor = iconBgColor,
            iconTint = iconTint,
            onGoToSpace = onGoToSpace
        )
    }
}

@Composable
private fun STJoinLibraryStatusContent(
    title: String,
    message: String,
    icon: Int,
    iconBgColor: Color,
    iconTint: Color,
    onGoToSpace: () -> Unit,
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
            modifier = Modifier
                .padding(TdResDimens.dp12),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {

            Column(
                modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
            ) {
                // Top Icon
                Box(
                    modifier = Modifier
                        .size(TdResDimens.dp64)
                        .background(iconBgColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = icon),
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(TdResDimens.dp32)
                    )
                }


                Text(
                    text = title,
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }



            // Inner content layout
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
                    label = "Go to space",
                    onClick = onGoToSpace,
                    modifier = Modifier.fillMaxWidth(),
                    colorPrimary = TdResColors.ParikshaProPurple,
                    enabled = true
                )
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
fun STJoinLibrarySuccessDialogPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        Box(Modifier.padding(TdResDimens.dp24)) {
            STJoinLibraryStatusContent(
                title = "Already Joined",
                message = "You are already a member\nof this library.",
                icon = R.drawable.ic_if_tick_square,
                iconBgColor = TdResColors.ParikshaProPurple.copy(alpha = 0.1f),
                iconTint = TdResColors.ParikshaProPurple,
                onGoToSpace = {}
            )
        }
    }
}
