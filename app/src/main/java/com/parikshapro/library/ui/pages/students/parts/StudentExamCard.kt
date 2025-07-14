package com.parikshapro.library.ui.pages.students.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj on 10/07/2025
 */
@Composable
fun StudentExamCard(exam: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp24))
            .background(
                color = TdResColors.StateGreen.copy(alpha = 0.2f)
            ) // Round top corners
            .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(
                TdResDimens.dp12
            )
        ) {
            Icon(
                painterResource(id = R.drawable.ic_if_exam),

                modifier = Modifier.size(24.dp),
                contentDescription = null,
                tint = TdResColors.blendColors(
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                    TdResColors.StateGreen
                )
            )

            Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)) {
                Text(
                    "Preparing for",
                    style = TdResTextStyles.h6,
                    color = TdResColors.blendColors(
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        TdResColors.StateGreen
                    )
                )
                Text(
                    exam,
                    style = TdResTextStyles.h4Medium,
                    color = TdResColors.blendColors(
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        TdResColors.StateGreen
                    )
                )
            }
        }
    }
}


@Preview()
@Composable
fun StudentExamCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentExamCard(
                exam = DummyDataStudent.STUDENT.exam ?: ""
            )

        }
    }
}