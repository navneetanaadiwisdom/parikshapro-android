package com.parikshapro.library.ui.widgets.buttons

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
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
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 24/07/2025
 */

@Composable
fun CloseButtonWidget(onClick: () -> Unit = {}) {
    IconButton(
        modifier = Modifier
            .size(32.dp) // adjust size as needed
            .clip(
                RoundedCornerShape(
                    8.dp
                )
            )
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
            .padding(all = 0.dp),

        onClick = onClick,


        ) {
        Icon(
            painterResource(id = R.drawable.ic_if_cancel),

            modifier = Modifier.size(20.dp),
            contentDescription = null,
            tint = TdResColors.blendColors(
                MaterialTheme.colorScheme.onSurface.copy(0.4f),
                MaterialTheme.colorScheme.primary
            )
        )
    }
}


@Preview()
@Composable
fun CloseButtonWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            CloseButtonWidget(

            )

        }
    }
}