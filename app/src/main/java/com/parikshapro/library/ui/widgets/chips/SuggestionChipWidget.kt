package com.parikshapro.library.ui.widgets.chips

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.ui.pages.offices.list.parts.OfficeItemAlerts
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 05-08-2025
 */
@Composable
fun SuggestionChipWidget(
    modifier: Modifier = Modifier,
    label:String ="",
    primaryColor: Color = MaterialTheme.colorScheme.primary,

        onClick: () -> Unit = {}
) {
    SuggestionChip(

        modifier = modifier,
        onClick = onClick,
        colors = SuggestionChipDefaults.suggestionChipColors(

            containerColor = primaryColor.copy(alpha = 0.2f),

            labelColor = TdResColors.blendColors(
                MaterialTheme.colorScheme.onSurface.copy(0.8f),
                primaryColor
            ),
//            disabledLabelColor = MaterialTheme.colorScheme.onSurface,

        ),


        shape = RoundedCornerShape(12.dp),
//                        border = FilterChipDefaults.filterChipBorder(
//                            selected = selected,
//                            enabled = enabled,
//
//
//                            borderColor = colorPrimary.copy(alpha = 0.6f)
//                        ),
        label = {
            Text(label, style = TdResTextStyles.h6Medium)
        },

        )
}

@Preview(
    widthDp = 400
)
@Composable
fun SuggestionChipWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SuggestionChipWidget(
                label = "Office 1"
            )

        }

    }
}