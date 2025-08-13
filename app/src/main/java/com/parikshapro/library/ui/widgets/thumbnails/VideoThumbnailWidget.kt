package com.parikshapro.library.ui.widgets.thumbnails

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.parikshapro.library.ui.pages.helpbook.parts.HelpbookHeroSection
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj on 13-08-2025
 */
@Composable
fun VideoThumbnailWidget (
    videoUrl: String,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    onClick: () -> Unit = {}
) {
    val thumbUrl = videoUrl.toYoutubeThumbOrNull() ?: videoUrl // fallback to the same URL

    Card(
    modifier = modifier
    .fillMaxWidth()
    .aspectRatio(16 / 9f)
    .clickable(onClick = onClick),
    shape = RoundedCornerShape(cornerRadius),
    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box {
            AsyncImage(
                model = thumbUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // subtle scrim
            Box(
                Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.25f))
                        )
                    )
            )

            // Play button overlay
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color(0xCC000000)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Play",
                    tint = Color.White
                )
            }
        }
    }
}

private fun String.toYoutubeThumbOrNull(): String? {
    val url = this
    val id = when {
        // https://www.youtube.com/watch?v=VIDEO_ID
        "watch?v=" in url -> url.substringAfter("watch?v=").substringBefore('&')
        // https://youtu.be/VIDEO_ID
        "youtu.be/" in url -> url.substringAfter("youtu.be/").substringBefore('?')
        // https://www.youtube.com/shorts/VIDEO_ID
        "/shorts/" in url -> url.substringAfter("/shorts/").substringBefore('?')
        else -> null
    }?.takeIf { it.isNotBlank() }

    return id?.let { "https://img.youtube.com/vi/$it/hqdefault.jpg" }
}


@Preview(
//    widthDp = 1000
)
@Composable
fun VideoThumbnailWidgetPreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        VideoThumbnailWidget(
            videoUrl = "https://www.youtube.com/watch?v=TGaoZpvs1Fo"


        )
    }
}