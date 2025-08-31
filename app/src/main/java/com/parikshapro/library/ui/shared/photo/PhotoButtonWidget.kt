package com.parikshapro.library.ui.shared.photo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import coil3.compose.AsyncImage
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 31-08-2025
 */
@Composable
fun PhotoButtonWidget (
    modifier: Modifier = Modifier,
    photoPath: String? = null,
    localIcon: Int? = null,
    size: Dp = 56.dp,
    iconSize: Dp = 24.dp,
    onlyIconInButton: Boolean = false,
    isCircular: Boolean = false
) {

    var showImageViewer by remember { mutableStateOf(false) }

    val shape = if (isCircular) {
        CircleShape
    } else {
        RoundedCornerShape(size.div(4))
    }
    val imageUrl =
        if (photoPath?.isNotBlank() == true) DataConstants.URLS.PHOTO + photoPath else null
    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.8f))
            .clickable {
                // open image view
                if (!imageUrl.isNullOrBlank()) {
                    showImageViewer = true
                }
            },
        contentAlignment = Alignment.Center
    ) {
        if (!onlyIconInButton && !imageUrl.isNullOrBlank()) {
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(size)
                    .clip(shape)
                    .border(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f), shape),
                contentScale = ContentScale.Crop
            )
        } else {

                AsyncImage(
                    modifier = Modifier.size(iconSize),
                    contentScale = ContentScale.FillBounds,
                    model = localIcon ?: R.drawable.ic_round_image_24,
                    contentDescription = "Photo",
                    colorFilter = ColorFilter.tint(Color.White)
                )

        }
    }


    // 👇 Image Viewer Popup
    if (showImageViewer && !imageUrl.isNullOrBlank()) {
        Dialog(onDismissRequest = { showImageViewer = false }) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.9f))
                    .clickable { showImageViewer = false }, // tap anywhere to close
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = "Full Photo",
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f), // or fillMaxHeight() for portrait
                    contentScale = ContentScale.Fit
                )
            }
        }
    }

}


@Preview()
@Composable
fun PhotoButtonWidgetPreview() {


//    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            PhotoButtonWidget(
                photoPath = student.photoPath
            )

            PhotoButtonWidget()

            PhotoButtonWidget(
                isCircular =  true,
                localIcon = R.drawable.ic_round_qr_code_2_24
            )
        }
    }
}