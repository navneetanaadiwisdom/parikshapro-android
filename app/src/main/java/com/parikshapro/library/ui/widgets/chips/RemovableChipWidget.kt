package com.parikshapro.library.ui.widgets.chips

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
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
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.ui.pages.offices.list.parts.OfficeItemAlerts
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 05-08-2025
 */
@Composable
fun RemovableChipWidget(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    onClickRemove: () -> Unit = {},
    label: String? = "",
    enabled: Boolean = true,
    outlined: Boolean = false,
    colorPrimary: Color = MaterialTheme.colorScheme.primary
) {


    FilterChip(
        modifier = modifier,

        enabled = enabled,
//    leadingIcon = if(selected),
        onClick = onClick,
        selected = true,

        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = colorPrimary.copy(alpha = 0.1f),
            selectedLabelColor = TdResColors.blendColors(
                MaterialTheme.colorScheme.onSurface.copy(0.8f),
                colorPrimary
            ),
            labelColor = TdResColors.blendColors(
                MaterialTheme.colorScheme.onSurface.copy(0.8f),
                colorPrimary
            ),
//            disabledLabelColor = MaterialTheme.colorScheme.onSurface,
            containerColor = Color.Transparent,
            disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(0.1f)

        ),

        trailingIcon = {
            IconButton(
                modifier = Modifier
                    .size(32.dp) // adjust size as needed
                    .clip(
                        RoundedCornerShape(
                            8.dp
                        )
                    )
//                    .background(color.copy(alpha = 0.12f))
                    .padding(all = 0.dp),

                onClick = onClickRemove,


                ) {
                Icon(
                    painterResource(R.drawable.ic_if_cancel),
                    tint = TdResColors.blendColors(
                        MaterialTheme.colorScheme.onSurface.copy(0.8f),
                        colorPrimary
                    ),

                    modifier = Modifier.size(20.dp),
                    contentDescription = null
                )
            }
        },
        shape = RoundedCornerShape(12.dp),
        border = FilterChipDefaults.filterChipBorder(
            selected = outlined,
            enabled = enabled,

selectedBorderColor =  colorPrimary.copy(alpha = 0.6f),
            borderColor = Color.Transparent
        ),
        label = {
            Text(label ?: "", style = TdResTextStyles.h5)
        },

        )
}

@Preview()
@Composable
fun RemovableChipWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
            horizontalAlignment = Alignment.Start
        ) {
            RemovableChipWidget(
                label = "s"

            )
            RemovableChipWidget(
                outlined = true,
                label = "s"

            )

            RemovableChipWidget(
                outlined = true,
                label = "s",
                colorPrimary = MaterialTheme.colorScheme.onSurface

            )


        }
    }
}