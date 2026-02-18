package com.parikshapro.library.ui.pages.shifts.edit.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastRoundToInt
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormWidget
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField
import com.parikshapro.library.ui.widgets.inputs.TdTimePickerField
import com.parikshapro.library.ui.widgets.visuals.TimeRangeVisualWidget


/**
 * Created by Niraj on 7/07/2025
 */
@Composable
fun ShiftFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<ShiftFormState>,
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {},
    onSnackBarMessage: (String) -> Unit = {}
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {

        Spacer(Modifier.height(16.dp))

        // Name Field
        TdOutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Shift Name*",
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                keyboardType = KeyboardType.Text
            ),
            value = formState.value.shiftName,
            onValueChange = {
                formState.value =
                    formState.value.copy(shiftName = it.trimStart())
            },
        )

        Spacer(Modifier.height(16.dp))

        TdOutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Amount Per Month*",
            value = formState.value.amountPerMonth?.fastRoundToInt()?.toString()?:"",
            onValueChange = {
                formState.value =
                    formState.value.copy(amountPerMonth = it.toDoubleOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
            },
            prefix = {
                Text(text = "₹", style = TdResTextStyles.h4)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )



        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {

            Text(
                "Setup Time", modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onSurface
            )

        }
        val startTime = formState.value.startTime
        val endTime = formState.value.endTime

        Spacer(modifier = Modifier.height(16.dp))
        if (startTime != null && endTime != null) {
            TimeRangeVisualWidget(
                start = startTime, end = endTime,
                others = formState.value.otherShiftTimings
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            TdTimePickerField(
                modifier = Modifier.weight(1f),
                label = "Start Time",

                value = formState.value.startTime,
                onValueChange = {
                   if( formState.value.canSetTime(startTime =  it, endTime= formState.value.endTime )){
                       formState.value =
                           formState.value.copy(startTime = it)
                   }else {
                       onSnackBarMessage.invoke("Shift is overlapping. Check shift timing.")
                   }


                },

                )
            TdTimePickerField(
                modifier = Modifier.weight(1f),
                label = "End Time",

                value = formState.value.endTime,
                onValueChange = {

                    if( formState.value.canSetTime(startTime = formState.value.startTime, endTime =it)){

                        formState.value =
                        formState.value.copy(endTime = it)
                    }else {
                        onSnackBarMessage.invoke("Shift is overlapping. Check shift timing.")
                    }
                },

                )


        }



        Spacer(Modifier.height(24.dp))

        SubmitButtonWidget(
            submitLabel = "Save",
            isSubmitEnabled = formState.value.isEnabled,
            isCancelVisible = formState.value.isModified(shift = formState.value.shift),
            onSubmit = onSubmit,
            onCancel = {
                formState.value = formState.value.resetDto()
            },

        )

        // Actions
//        OfficeEditActions(
//            onCancel = onCancel,
//            onSave = { viewModel.submit(onSave) }
//        )
    }
}

@Preview(showBackground = true)
@Composable
fun ShiftFormWidgetPreview() {
    var state = remember {
        mutableStateOf(DummyDataShift.FORM_EDIT)
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface
                ),
        ) {
            ShiftFormWidget(formState = state)
        }

    }
}