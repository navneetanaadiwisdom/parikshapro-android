package com.parikshapro.library.ui.widgets.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 03-08-2025
 */
@Composable
fun AlertOkButton(
    isEnabled : Boolean = true,

    label: String = "Ok",
    onClick: () -> Unit = {},
) {




        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White.copy(alpha = 0.9f),
                disabledContentColor = Color.White.copy(alpha = 0.48f),
                disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.26f)
            ),
            modifier = Modifier
                .height(TdResDimens.dp36)
                .defaultMinSize(minWidth = TdResDimens.dp96),
            shape = RoundedCornerShape(TdResDimens.dp20),
            enabled = isEnabled,

            onClick = onClick,
        ) {
            Text(
                label,

                style = TdResTextStyles.buttonSmall,
            )
        }



}


@Preview()
@Composable
fun AlertOkButtonPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {
        Row {
            AlertOkButton(
            )
            AlertOkButton(
                isEnabled = false
            )
        }
    }
}