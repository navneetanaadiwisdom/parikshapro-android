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
import androidx.compose.ui.unit.dp
import com.parikshapro.library.ui.pages.shifts.list.parts.ShiftItemAlerts
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 30/06/2025
 */
@Composable
fun SubmitButtonWidget(
    modifier: Modifier = Modifier,
    isSubmitEnabled: Boolean = false,

    submitLabel: String = "Submit",
    isCancelVisible: Boolean = true,
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {},
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            space = TdResDimens.dp20,
            alignment = Alignment.End
        )
    ) {


        if (isCancelVisible) {

            Button(
                colors = ButtonDefaults.buttonColors(

                    containerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                    contentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                    disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.48f),
                    disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)
                ),

                modifier = Modifier
                    .height(TdResDimens.dp48)
                    .defaultMinSize(minWidth = TdResDimens.dp132),

                shape = RoundedCornerShape(TdResDimens.dp20),
//            enabled = profileEditFormState.value.isEnabled,


                onClick = onCancel,
            ) {
                Text(
                    "Cancel", color = MaterialTheme.colorScheme.onSurface,

                    style = TdResTextStyles.button,
                )
            }
        }


        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White.copy(alpha = 0.9f),
                disabledContentColor = Color.White.copy(alpha = 0.48f),
                disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.26f)
            ),
            modifier = Modifier
                .height(TdResDimens.dp48)
                .defaultMinSize(minWidth = TdResDimens.dp132),
            shape = RoundedCornerShape(TdResDimens.dp20),
            enabled = isSubmitEnabled,

            onClick = onSubmit,
        ) {
            Text(
                submitLabel, color = Color.White,

                style = TdResTextStyles.button,
            )
        }

    }

}


@Preview()
@Composable
fun SubmitButtonWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {
        SubmitButtonWidget(
        )
    }
}