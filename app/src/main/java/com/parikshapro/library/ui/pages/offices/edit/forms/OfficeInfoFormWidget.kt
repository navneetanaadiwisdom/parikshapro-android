package com.parikshapro.library.ui.pages.offices.edit.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.shifts.ShiftChip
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
            value = formState.value.name,
            onValueChange = {
                formState.value =
                    formState.value.copy(name = it.trimStart().trimEnd())
                },
            label = "Name"
        )

        Spacer(Modifier.height(16.dp))

        // Manager Field
        TdOutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = formState.value.officeManager,
            onValueChange = {
                formState.value =
                    formState.value.copy(officeManager = it.trimStart().trimEnd()) },
            label = "Manager"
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
                value = formState.value.totalSeats?.toString() ?: "",
                onValueChange = {
                    formState.value =
                        formState.value.copy(totalSeats = it.toIntOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                },
                label = "Total Shift",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            TdOutlinedTextField(
                modifier = Modifier.weight(1f),
                value = formState.value.registrationFee?.toString() ?: "",
                onValueChange = {
                    formState.value =
                        formState.value.copy(registrationFee = it.toDoubleOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                },
                label = "Registration Fee",
                prefix = {
                    Text(text = "₹", style = TdResTextStyles.h4)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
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
                    value = formState.value.totalLocker?.toString() ?: "",
                    onValueChange = {
                        formState.value =
                            formState.value.copy(totalLocker = it.toIntOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                    },
                    label = "Total Locker",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                TdOutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = formState.value.lockerFee?.toString() ?: "",
                    onValueChange = {
                        formState.value =
                            formState.value.copy(lockerFee = it.toDoubleOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                    },
                    label = "Locker Fee",
                    prefix = {
                        Text(text = "₹", style = TdResTextStyles.h4)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }

        }

        Spacer(Modifier.height(24.dp))

        SubmitButtonWidget(
            submitLabel = "Save"
           ,
            isSubmitEnabled = formState.value.isEnabled,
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
fun AuthLoginFormWidgetPreview() {
    var state = remember {
        mutableStateOf(OfficeInfoFormState(

            name = "Common Library",
            officeManager = "Hari Sadu",
            totalSeats = 100,
            selectedShiftIds = setOf(204),
            lockerEnabled = true,
            shifts = listOf(
                ShiftRM(
                    id = 204,
                    officeId = null,
                    shiftName = "Morning",
                    startTime = "08:00",
                    endTime = "10:00",
                    amountPerMonth = 500.0,
                    isActive = true
                ),
                ShiftRM(
                    id = 205,
                    officeId = null,
                    shiftName = "Evening",
                    startTime = "18:00",
                    endTime = "23:00",
                    amountPerMonth = 1000.0,
                    isActive = true
                )
            ),
            usernameError = null,
            isEnabled = true,
            submissionSuccess = false
        ))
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