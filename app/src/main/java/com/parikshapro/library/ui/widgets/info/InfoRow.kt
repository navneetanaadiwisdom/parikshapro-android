package com.parikshapro.library.ui.widgets.info

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 14/07/2025
 */
@Composable
fun InfoRow(label: String,
            value: String,
            labelMinWidth: Dp = TdResDimens.dp56,
            ) {
    Row(horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)) {
        Text(
            label,
            modifier = Modifier.defaultMinSize(labelMinWidth),
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        )
        Text(
            ":",
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        )
        Text(
            value,
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

//
@Preview()
@Composable
fun InfoRowPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            InfoRow(
                label = "sd",
                value = "dsds"
            )

        }
    }
}
