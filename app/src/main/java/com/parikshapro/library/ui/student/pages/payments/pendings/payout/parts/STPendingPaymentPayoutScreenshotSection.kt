package com.parikshapro.library.ui.student.pages.payments.pendings.payout.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.net.toUri
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.pickers.ImageSourcePicker

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutScreenshotSection(
    onScreenshotUploaded: (String) -> Unit,
    modifier: Modifier = Modifier,
    screenshotPath: String? = null,
) {
    var showPicker by remember { mutableStateOf(value = false) }
    var showFullScreen by remember { mutableStateOf(value = false) }

    ImageSourcePicker(
        show = showPicker,
        onDismiss = { showPicker = false },
    ) { uri ->
        uri?.let { onScreenshotUploaded(it.toString()) }
    }

    val shape = RoundedCornerShape(TdResDimens.dp20)

    if (screenshotPath.isNullOrBlank()) {
        // Empty State: Light purple container with purple dashed border
        Box(
            modifier = modifier
                .fillMaxWidth()
                .clip(shape)
                .background(TdResColors.ParikshaProPurple.copy(alpha = 0.05f))
                .dashedBorder(
                    strokeWidth = 1.5.dp,
                    color = TdResColors.ParikshaProPurple,
                    cornerRadius = TdResDimens.dp20,
                    dashLength = 6.dp,
                    gapLength = 6.dp,
                )
                .clickable { showPicker = true }
                .padding(vertical = TdResDimens.dp24, horizontal = TdResDimens.dp16),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = TdResColors.ParikshaProPurple.copy(alpha = 0.15f),
                            shape = CircleShape,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_gallery_add),
                        contentDescription = "Upload Screenshot",
                        modifier = Modifier.size(24.dp),
                        tint = TdResColors.ParikshaProPurple,
                    )
                }

                Spacer(modifier = Modifier.height(TdResDimens.dp12))

                Text(
                    text = "Upload the photo or screenshot",
                    style = TdResTextStyles.p2SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                )
            }
        }
    } else {
        val imageModel: Any = if (
            screenshotPath.startsWith("http://") ||
            screenshotPath.startsWith("https://") ||
            screenshotPath.startsWith("content://") ||
            screenshotPath.startsWith("file://")
        ) {
            screenshotPath.toUri()
        } else {
            DataConstants.URLS.PHOTO + screenshotPath
        }

        if (showFullScreen) {
            Dialog(
                onDismissRequest = { showFullScreen = false },
                properties = DialogProperties(usePlatformDefaultWidth = false),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.92f))
                        .clickable { showFullScreen = false },
                    contentAlignment = Alignment.Center,
                ) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(imageModel)
                            .crossfade(enable = true)
                            .build(),
                        contentDescription = "Payment Screenshot Full Screen",
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(TdResDimens.dp16),
                        contentScale = ContentScale.Fit,
                    )

                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(TdResDimens.dp20)
                            .size(TdResDimens.dp40)
                            .clip(CircleShape)
                            .clickable { showFullScreen = false },
                        shape = CircleShape,
                        color = Color.Black.copy(alpha = 0.6f),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_cancel),
                                contentDescription = "Close",
                                modifier = Modifier.size(TdResDimens.dp20),
                                tint = Color.White,
                            )
                        }
                    }
                }
            }
        }

        // Attached State: Tap image to view full screen; tap overlay button to change screenshot
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(shape)
                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.5f))
                .clickable { showFullScreen = true },
            contentAlignment = Alignment.Center,
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageModel)
                    .crossfade(enable = true)
                    .build(),
                contentDescription = "Payment Screenshot",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )

            // Overlay button to change screenshot (opens gallery/camera picker)
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(TdResDimens.dp12)
                    .clip(RoundedCornerShape(TdResDimens.dp12))
                    .clickable { showPicker = true },
                shape = RoundedCornerShape(TdResDimens.dp12),
                color = Color.Black.copy(alpha = 0.65f),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = TdResDimens.dp12, vertical = TdResDimens.dp6),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_gallery_edit),
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color.White,
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Click to change screenshot",
                        style = TdResTextStyles.caption,
                        color = Color.White,
                    )
                }
            }
        }
    }
}

private fun Modifier.dashedBorder(
    strokeWidth: Dp,
    color: Color,
    cornerRadius: Dp,
    dashLength: Dp = 6.dp,
    gapLength: Dp = 6.dp,
): Modifier = this.drawWithContent {
    drawContent()
    val strokeWidthPx = strokeWidth.toPx()
    val cornerRadiusPx = cornerRadius.toPx()
    val dashLengthPx = dashLength.toPx()
    val gapLengthPx = gapLength.toPx()

    val path = Path().apply {
        addRoundRect(
            RoundRect(
                rect = Rect(
                    left = strokeWidthPx / 2,
                    top = strokeWidthPx / 2,
                    right = size.width - (strokeWidthPx / 2),
                    bottom = size.height - (strokeWidthPx / 2),
                ),
                cornerRadius = CornerRadius(cornerRadiusPx, cornerRadiusPx),
            ),
        )
    }

    drawPath(
        path = path,
        color = color,
        style = Stroke(
            width = strokeWidthPx,
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(dashLengthPx, gapLengthPx),
                0f,
            ),
        ),
    )
}

@Preview(showBackground = true)
@Composable
fun STPendingPaymentPayoutScreenshotSectionEmptyPreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutScreenshotSection(
            screenshotPath = null,
            onScreenshotUploaded = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
fun STPendingPaymentPayoutScreenshotSectionAttachedPreview() {
    ParikshaProLibraryTheme {
        STPendingPaymentPayoutScreenshotSection(
            screenshotPath = "file:///android_asset/sample.png",
            onScreenshotUploaded = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
