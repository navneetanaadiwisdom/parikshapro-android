package com.parikshapro.library.ui.widgets.images

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj on 20/04/2026
 */
@Composable
fun SquareImageWidget(
    modifier: Modifier = Modifier,
    imageUrl: String? = null,
    placeholderName: String? = null,
    size: Dp = 56.dp,
    cornerRadius: Dp = size.div(3)
) {
    val shape = RoundedCornerShape(cornerRadius)
    
    val fullUrl = if (imageUrl?.startsWith("http") == true) {
        imageUrl
    } else if (imageUrl?.isNotBlank() == true) {
        DataConstants.URLS.PHOTO + imageUrl
    } else {
        null
    }

    if (!fullUrl.isNullOrBlank()) {
        AsyncImage(
            model = fullUrl,
            contentDescription = null,
            modifier = modifier
                .size(size)
                .clip(shape)
                .border(
                    1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                    shape
                ),
            contentScale = ContentScale.Crop
        )
    } else if (placeholderName != null && placeholderName.isNotBlank()) {
        Box(
            modifier = modifier
                .size(size)
                .clip(shape)
                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = placeholderName.trim().firstOrNull()?.uppercase() ?: "",
                style = TdResTextStyles.h5Medium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    } else {
        AsyncImage(
            modifier = modifier
                .size(size)
                .clip(shape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
            contentScale = ContentScale.Inside,
            model = R.drawable.illustration_default_image,
            contentDescription = "Placeholder"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SquareImageWidgetPreview() {
    ParikshaProLibraryTheme {
        Box(modifier = Modifier.background(MaterialTheme.colorScheme.background)) {
            SquareImageWidget(
                placeholderName = "Rent",
                size = 80.dp
            )
        }
    }
}
