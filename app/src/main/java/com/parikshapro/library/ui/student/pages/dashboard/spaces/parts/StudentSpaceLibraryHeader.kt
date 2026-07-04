package com.parikshapro.library.ui.student.pages.dashboard.spaces.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.images.SquareImageWidget

/**
 * Created by Niraj on 20-06-2026
 */

@Composable
fun StudentSpaceLibraryHeader(
    name: String,
    modifier: Modifier = Modifier,
    imageUrl: String? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f),
                shape = RoundedCornerShape(TdResDimens.dp20)
            )
            .padding(TdResDimens.dp12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SquareImageWidget(
            imageUrl = imageUrl,
            placeholderName = name,
            size = 40.dp,
            cornerRadius = 12.dp
        )
        
        Spacer(modifier = Modifier.width(TdResDimens.dp12))
        
        Column {
            Text(
                text = "Library",
                style = TdResTextStyles.caption,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Text(
                text = name,
                style = TdResTextStyles.h6SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceLibraryHeaderPreview() {
    ParikshaProLibraryTheme(darkTheme = false) {
        StudentSpaceLibraryHeader(
            name = "Akash Libraries",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = false)
@Composable
fun StudentSpaceLibraryHeaderDarkPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        StudentSpaceLibraryHeader(
            name = "Akash Libraries",
            modifier = Modifier.padding(16.dp)
        )
    }
}
