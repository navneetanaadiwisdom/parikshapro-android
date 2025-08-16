package com.parikshapro.library.ui.sections.students.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 11/07/2025
 */
@Composable
fun StudentAvatarWidget(
    modifier: Modifier = Modifier,
    photoPath: String? = null,
    name: String? = null,
    size: Dp = 56.dp,
    isCircular: Boolean = false
) {


    val shape = if (isCircular) {
        CircleShape
    } else {
        RoundedCornerShape(size.div(3))
    }
    val avatarUrl =
        if (photoPath?.isNotBlank() == true) DataConstants.URLS.PHOTO + photoPath else null
    if (!avatarUrl.isNullOrBlank()) {
        AsyncImage(
            model = avatarUrl,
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
    } else if (name != null && name.isNotBlank()) {
        Box(
            modifier = modifier
                .size(size)
                .clip(shape)
                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = name.trimEnd().trimStart().firstOrNull()?.uppercase() ?: "",
                style = TdResTextStyles.h5Medium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    } else {
        AsyncImage(
            modifier = modifier
                .size(size)
                .clip(shape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)),

            contentScale =

                ContentScale.FillBounds,
            model =

                R.drawable.illustration_default_image,

//            placeholder = painterResource(id = R.drawable.ic_vuesax_close),
            contentDescription = "Avatar"
        )
    }

}


@Preview()
@Composable
fun StudentAvatarWidgetPreview() {


//    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentAvatarWidget(
                photoPath = student.photoPath
            )

            StudentAvatarWidget(
                name = "ankit"
            )
            StudentAvatarWidget(

            )

            StudentAvatarWidget(
                isCircular =  true

            )
        }
    }
}