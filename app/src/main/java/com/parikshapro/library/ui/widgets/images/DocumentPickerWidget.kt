package com.parikshapro.library.ui.widgets.images

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.pickers.ImageSourcePicker


/**
 * Created by Niraj on 17-07-2025
 */

@Composable
fun DocumentPickerWidget(
    modifier: Modifier = Modifier,
    imageUrl: String? = null,
    uploadLabel: String = "Upload Document",
    imageUri: Uri? = null,
//                          size: Dp = 56.dp,
    contentScale: ContentScale = ContentScale.Fit,
    borderRadius: Dp = 24.dp,
    onPicked: (uris: Uri?) -> Unit = {}
) {

    var showPicker by remember { mutableStateOf(false) }

    val context = LocalContext.current
    /*val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri: Uri? ->
        onPicked(uri)
    }*/

    ImageSourcePicker(
        show = showPicker,
        onDismiss = { showPicker = false },
        onPicked = { uri ->
            onPicked(uri)

        }
    )

//    val imageUrl =
//        if (photoPath?.isNotBlank() == true) DataConstants.URLS.PHOTO + photoPath else null
    Box(
        modifier = modifier
            .aspectRatio(16.0f / 9.0f, matchHeightConstraintsFirst = false)
            .clip(RoundedCornerShape(borderRadius))
            .border(
                1.dp, MaterialTheme.colorScheme.onSurface,
                RoundedCornerShape(borderRadius)
            )

            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
            .clickable {
                showPicker = true
//                imagePickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))

            },
        contentAlignment = Alignment.Center
    ) {
        if (imageUri != null || !imageUrl.isNullOrBlank()) {

            AsyncImage(
                model = if (imageUri != null)
                    ImageRequest.Builder(LocalContext.current)
                        .data(imageUri).crossfade(true).build()
                else if (!imageUrl.isNullOrBlank()) ImageRequest.Builder(LocalContext.current)
                    .data(imageUrl).crossfade(true)
                    .build() else
                    R.drawable.ic_gallery_add,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(borderRadius))
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                        RoundedCornerShape(borderRadius)
                    ),

//                placeholder = painterResource(id = R.drawable.ic_gallery_add),
                contentScale = if (imageUri != null || !imageUrl.isNullOrBlank()) {
                    contentScale
                } else ContentScale.FillBounds
            )

            Box(
                modifier = Modifier
                    .matchParentSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(TdResDimens.dp12))


                        .background(Color.Black.copy(alpha = 0.5f))
                        .padding(
                            horizontal = TdResDimens.dp6,
                            vertical = TdResDimens.dp8
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        modifier = Modifier.size(18.dp),
                        painter = painterResource(id = R.drawable.ic_if_gallery_edit), // Replace with your plus icon

                        contentDescription = null, tint = Color.White
                    )
                    Text(
                        "click to change",
                        textAlign = TextAlign.Center,
                        color = Color.White,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }

        } else {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_gallery_add), // Replace with your plus icon
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    uploadLabel,
                    modifier = Modifier
                        .clip(RoundedCornerShape(TdResDimens.dp12))


                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.16f))
                        .padding(
                            horizontal = TdResDimens.dp6,
                            vertical = TdResDimens.dp6
                        ),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

    }


}


@Preview()
@Composable
fun DocumentPickerWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            DocumentPickerWidget(
                imageUrl = DataConstants.URLS.PHOTO + student.photoPath
            )

            DocumentPickerWidget(

            )

        }
    }
}