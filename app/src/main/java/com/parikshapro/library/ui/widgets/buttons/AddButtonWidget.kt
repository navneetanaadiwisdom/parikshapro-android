package com.parikshapro.library.ui.widgets.buttons

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
//import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 27/06/2025
 */
@Composable
fun AddButtonWidget(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    label: String? = null
) {
    Row(
        modifier = modifier
            .height(56.dp)

            .then(
                if (label == null) Modifier.width(TdResDimens.dp44) else Modifier
            )

            .clip(RoundedCornerShape(28.dp))
            .then(
                if (label != null) {
                    Modifier
                        .background(MaterialTheme.colorScheme.primary.copy(0.1f))
                        .border(
                            width = 1.dp, color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(28.dp)
                        )
                } else {
                    Modifier.background(MaterialTheme.colorScheme.primary)

                }
            )

            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = LocalIndication.current,
                onClick = onClick

            )
            .then(
                if (label != null) Modifier.padding(horizontal = 20.dp) else Modifier
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = if (label == null) Arrangement.Center else Arrangement.SpaceBetween
    ) {
        if (label != null) {
            Text(label, style = TdResTextStyles.button, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(20.dp))
        }
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add",
            tint = if (label != null) {
                MaterialTheme.colorScheme.primary
            } else Color.White
        )
    }
}


@Preview()
@Composable
fun AddButtonWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            AddButtonWidget(

            )

            AddButtonWidget(

                label = "Add Office"

            )

        }
    }
}