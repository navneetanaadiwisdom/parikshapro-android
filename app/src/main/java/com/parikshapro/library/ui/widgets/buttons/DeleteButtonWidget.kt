package com.parikshapro.library.ui.widgets.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import com.parikshapro.library.data.dummy.DummyDataAllocation
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.seats.SeatsSelectorWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 24/07/2025
 */
@Composable
fun DeleteButtonWidget(
    isDeleteEnabled : Boolean = false,

    submitLabel: String = "Submit",
    onCancel: () -> Unit = {},
    onDelete:() -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(space = TdResDimens.dp20, alignment = Alignment.End)
    ) {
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
            Text("Cancel", color = MaterialTheme.colorScheme.onSurface,

                style = TdResTextStyles.button,)
        }



            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = TdResColors.blendColors(MaterialTheme.colorScheme.onSurface.copy(0.1f),TdResColors.StateRed),
                    contentColor = Color.White.copy(alpha = 0.9f),
                    disabledContentColor = Color.White.copy(alpha = 0.48f),
                    disabledContainerColor = TdResColors.StateRed.copy(alpha = 0.26f)
                ),
                modifier = Modifier
                    .height(TdResDimens.dp48)
                    .defaultMinSize(minWidth = TdResDimens.dp132),
                shape = RoundedCornerShape(TdResDimens.dp20),
                enabled = isDeleteEnabled,

                onClick = onDelete,
            ) {
                Text(
                    submitLabel, color = Color.White,

                    style = TdResTextStyles.button,
                )
            }

    }

}


@Preview(
)
@Composable
fun DeleteButtonWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
//            DeleteButtonWidget(
//                office = DummyDataOffice.OFFICE
//            )

            DeleteButtonWidget(
                submitLabel = "Delete",
                isDeleteEnabled = true,

                )

            DeleteButtonWidget(
                submitLabel = "Delete",
                isDeleteEnabled = false,


                )

        }
    }
}