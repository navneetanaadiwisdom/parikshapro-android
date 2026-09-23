package com.parikshapro.library.ui.student.sections.tenant.parts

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
 * Created by Niraj Agent on 23-09-2026
 */
@Composable
fun STTenantAvatarWidget(
    modifier: Modifier = Modifier,
    logoPath: String? = null,
    name: String? = null,
    size: Dp = 48.dp,
    cornerRadius: Dp = 16.dp
) {
    val shape = RoundedCornerShape(cornerRadius)

    val avatarUrl = if (logoPath?.startsWith("http") == true) {
        logoPath
    } else if (logoPath?.isNotBlank() == true) {
        DataConstants.URLS.PHOTO + logoPath
    } else {
        null
    }

    if (!avatarUrl.isNullOrBlank()) {
        AsyncImage(
            model = avatarUrl,
            contentDescription = "Library Logo",
            modifier = modifier
                .size(size)
                .clip(shape)
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                    shape
                ),
            contentScale = ContentScale.Crop
        )
    } else if (name != null && name.isNotBlank()) {
        Box(
            modifier = modifier
                .size(size)
                .clip(shape)
                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = name.trimStart().firstOrNull()?.uppercase() ?: "",
                style = TdResTextStyles.h5Medium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    } else {
        AsyncImage(
            model = R.drawable.illustration_default_image,
            contentDescription = "Library Placeholder",
            modifier = modifier
                .size(size)
                .clip(shape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
            contentScale = ContentScale.Inside
        )
    }
}

@Preview(showBackground = true)
@Composable
fun STTenantAvatarWidgetPreview() {
    ParikshaProLibraryTheme {
        STTenantAvatarWidget(
            name = "Pariksha Pro Library"
        )
    }
}
