package com.parikshapro.library.ui.pages.offices.edit.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField
import timber.log.Timber


/**
 * Created by Niraj on 2/07/2025
 */

@Composable
fun OfficeAddressFormWidget( modifier: Modifier = Modifier,
                             formState: MutableState<OfficeAddressFormState>,
                             onCancel: () -> Unit = {},
                             onSubmit: () -> Unit = {}
) {

    val indianStateOptions = DataConstants.Common.INDIAN_STATES
    var expandedState by remember { mutableStateOf(false) }


    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {

        Spacer(Modifier.height(16.dp))

        // Name Field
        TdOutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Address Line*",
            value = formState.value.address,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences, // Capitalize first letter of each word
                keyboardType = KeyboardType.Text
            ),
            onValueChange = {
                formState.value =
                    formState.value.copy(address = it.trimStart())
            },
            singleLine = false,
        )

        Spacer(Modifier.height(16.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            // Total Shift Field
            TdOutlinedTextField(
                modifier = Modifier.weight(3f),
                label = "City*",
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                    keyboardType = KeyboardType.Text
                ),
                value = formState.value.city,
                onValueChange = {
                    formState.value =
                        formState.value.copy(city = it.trimStart())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                },
            )

            TdOutlinedTextField(
                modifier = Modifier.weight(2f),
                label = "Pin Code*",
                value = formState.value.zipcode,
                onValueChange = {
                    formState.value =
                        formState.value.copy(zipcode = it.trimStart().trimEnd())
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )



            /*TdOutlinedTextField(
                modifier = Modifier.weight(1f),
                label = "State",
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                    keyboardType = KeyboardType.Text
                ),
                value = formState.value.state,
                onValueChange = {
                    formState.value =
                        formState.value.copy(state = it.trimStart())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                },
            )*/



        }


        Spacer(Modifier.height(16.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {




            Box(modifier = Modifier.weight(3f)) {
                TdOutlinedTextField(
//                    modifier = Modifier.weight(1f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expandedState = true },
                    label = "State*",
                    disableTypingForClick = true,

                    value = formState.value.state,
                    onValueChange = {
//                        formState.value =
//                            formState.value.copy(state = it.trimStart().trimEnd())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                    },
                    trailingIcon = {
                        Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                    }
                )
                DropdownMenu(
                    expanded = expandedState,
                    onDismissRequest = { expandedState = false }
                ) {
                    indianStateOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                Timber.d("expandedGender ${expandedState}")
                                formState.value = formState.value.copy(state = option)
                                expandedState = false
                            }
                        )
                    }
                }
            }

            TdOutlinedTextField(
                modifier = Modifier.weight(2f),
                label = "Country",
                value = formState.value.country,
                onValueChange = {
                    formState.value =
                        formState.value.copy(country = it.trimStart().trimEnd())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
                },
            )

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
fun OfficeAddressFormWidgetPreview() {
    var state = remember {
        mutableStateOf(DummyDataOffice.FORM_ADDRESS)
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
            OfficeAddressFormWidget(formState = state)
        }

    }
}