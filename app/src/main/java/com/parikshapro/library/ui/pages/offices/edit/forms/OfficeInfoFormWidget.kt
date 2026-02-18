package com.parikshapro.library.ui.pages.offices.edit.forms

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
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField


/**
 * Created by Niraj on 30/06/2025
 */

@Composable
fun OfficeInfoFormWidget( modifier: Modifier = Modifier,
    formState: MutableState<OfficeInfoFormState>,
                          onCancel: () -> Unit = {},
                          onSubmit: () -> Unit = {}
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
            label = "Office Name*",
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                keyboardType = KeyboardType.Text
            ),
            value = formState.value.name,
            onValueChange = {
                formState.value =
                    formState.value.copy(name = it.trimStart())
                },
        )

        Spacer(Modifier.height(16.dp))

        // Manager Field
        TdOutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Manager Name*",
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                keyboardType = KeyboardType.Text
            ),
            value = formState.value.officeManager,

            onValueChange = {
                formState.value =
                    formState.value.copy(officeManager = it.trimStart()) },
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            // Total Shift Field
            TdOutlinedTextField(
                modifier = Modifier.weight(1f),
                label = "Total Seats*",
                value = formState.value.totalSeats?.toString() ?: "",
                onValueChange = {
                    formState.value =
                        formState.value.copy(totalSeats = it.toIntOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )

            TdOutlinedTextField(
                modifier = Modifier.weight(1f),
                label = "Registration Fee*",
                value = formState.value.registrationFee?.fastRoundToInt()?.toString()?:"",
                onValueChange = {
                    formState.value =
                        formState.value.copy(registrationFee = it.toDoubleOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                },
                prefix = {
                    Text(text = "₹", style = TdResTextStyles.h4)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )

        }


/*        if(formState.value.shifts.isNotEmpty()) {

            Spacer(Modifier.height(20.dp))

            Text(
                "Shift",
                style = TdResTextStyles.h6,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(12.dp))

            // Shifts
            FlowRow(


                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                formState.value.shifts.forEach { shift ->
                    val selected = shift.id in formState.value.selectedShiftIds
                    ShiftChip(
                        shift = shift,
                        selected = selected,
                        onClick = {

                            formState.value = formState.value.copy(
                                selectedShiftIds = formState.value.selectedShiftIds.let {
                                    if (it.contains(shift.id)) it - shift.id else it + shift.id
                                }
                            )
                        }
                    )
                }
            }
        }*/

        Spacer(Modifier.height(16.dp))
        // 🔘 Locker Switch
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            Switch(
                checked = formState.value.lockerEnabled,
                onCheckedChange = {
                    formState.value = formState.value.copy(lockerEnabled = it)

                }
            )
            Text("Locker Facility", modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onSurface)

        }

        Spacer(modifier = Modifier.height(8.dp))

        // 🧾 Conditional Locker Fields
        if (formState.value.lockerEnabled) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
            ) {
                TdOutlinedTextField(
                    modifier = Modifier.weight(1f),
                    label = "Total Locker",
                    value = formState.value.totalLocker?.toString() ?: "",
                    onValueChange = {
                        formState.value =
                            formState.value.copy(totalLocker = it.toIntOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )

                TdOutlinedTextField(
                    modifier = Modifier.weight(1f),
                    label = "Locker Fee",
                    value = formState.value.lockerFee?.fastRoundToInt()?.toString()?:"",
                    onValueChange = {
                        formState.value =
                            formState.value.copy(lockerFee = it.toDoubleOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                    },
                    prefix = {
                        Text(text = "₹", style = TdResTextStyles.h4)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )
            }

        }

        Spacer(Modifier.height(24.dp))

        SubmitButtonWidget(
            submitLabel = "Save"
           ,
            isCancelVisible = formState.value.isModified(office = formState.value.office),

            isSubmitEnabled = formState.value.isEnabled,
            onCancel = {
                formState.value = formState.value.resetDto()
            },
            onSubmit = onSubmit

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
fun OfficeInfoFormWidgetPreview() {
    var state = remember {
        mutableStateOf(DummyDataOffice.FORM_INFO)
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
            OfficeInfoFormWidget(formState = state)
        }

    }
}