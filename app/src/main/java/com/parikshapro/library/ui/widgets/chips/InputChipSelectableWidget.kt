package com.parikshapro.library.ui.widgets.chips

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 22-07-2025
 */
@Composable
fun InputChipSelectableWidget(
    modifier: Modifier= Modifier,
    selected: Boolean,
    onClick: () -> Unit = {},
    label: String? = "",
    enabled: Boolean = true,
    disableLabel: String = "",
    colorPrimary: Color = MaterialTheme.colorScheme.primary
) {

    var extendedLabel = label ?: ""
    if(!enabled && disableLabel.isNotEmpty()){
        extendedLabel += " $disableLabel"

    }

    FilterChip(
        modifier =modifier,

        selected = selected,
        enabled = enabled,
//    leadingIcon = if(selected),
        onClick = onClick,
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = colorPrimary.copy(alpha = 0.2f),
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

        leadingIcon = {
            if (selected) Icon(
                painterResource(R.drawable.ic_if_selected),
                tint = TdResColors.blendColors(
                    MaterialTheme.colorScheme.onSurface.copy(0.8f),
                    colorPrimary
                ),

                modifier = Modifier.size(20.dp),
                contentDescription = null
            )
        },
        shape = RoundedCornerShape(12.dp),
        border = FilterChipDefaults.filterChipBorder(
            selected = selected,
            enabled = enabled,


            borderColor = colorPrimary.copy(alpha = 0.6f)
        ),
        label = {
            Text(extendedLabel, style = TdResTextStyles.h6Medium)
        },

        )
}

@Preview()
@Composable
fun InputChipSelectableWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
            horizontalAlignment = Alignment.Start) {
            InputChipSelectableWidget(
                selected = true,
                label = "s"

            )

            InputChipSelectableWidget(
                selected = false,
                label = "s",
                enabled = false,
                disableLabel = " Booked"

            )

            InputChipSelectableWidget(
                selected = true,
                label = "s"


            )

        }
    }
}