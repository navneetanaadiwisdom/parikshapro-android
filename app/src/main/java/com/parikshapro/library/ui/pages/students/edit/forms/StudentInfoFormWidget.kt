package com.parikshapro.library.ui.pages.students.edit.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.input.KeyboardCapitalization
import com.parikshapro.library.data.DataConstants

import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.images.ImagePickerWidget
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField
import timber.log.Timber


/**
 * Created by Niraj on 15/07/2025
 */
@Composable
fun StudentInfoFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<StudentInfoFormState>,
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {}
) {

    val genderOptions = listOf("MALE", "FEMALE", "OTHER")
    var expandedGender by remember { mutableStateOf(false) }


    val bloodOptions = listOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")
    var expandedBlood by remember { mutableStateOf(false) }




    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {

        Text("Basic Info", style = TdResTextStyles.h4, color = MaterialTheme.colorScheme.onSurface)

        Spacer(Modifier.height(8.dp))

        ImagePickerWidget(
            size = TdResDimens.dp108,
            imageUrl = if (formState.value.photoPath?.isNotBlank() == true) DataConstants.URLS.PHOTO + formState.value.photoPath else null,
            imageUri = formState.value.avatarUri,

            onPicked = {
                if (it != null) {
                    Timber.d("Image Picked ${it.path}")
                    formState.value = formState.value.copy(
                        avatarUri = it,
                        avatarSynced = false
                    )
                }
            }
        )



        Spacer(Modifier.height(16.dp))

        // Name Field
        FlowRow(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            itemVerticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)

        ) {
            TdOutlinedTextField(
                modifier = Modifier
                    .defaultMinSize(minWidth = 1.dp)
                    .fillMaxWidth(0.48f),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                    keyboardType = KeyboardType.Text
                ),
                value = formState.value.firstName,
                onValueChange = {
                    formState.value =
                        formState.value.copy(firstName = it.trimStart().trimEnd())
                },
                label = "First*",
            )
            TdOutlinedTextField(
                modifier = Modifier
                    .defaultMinSize(minWidth = 100.dp)
                    .fillMaxWidth(0.48f),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                    keyboardType = KeyboardType.Text
                ),
                value = formState.value.middleName,

                onValueChange = {
                    formState.value =
                        formState.value.copy(middleName = it.trimStart().trimEnd())
                },
                label = "Middle",
            )

            TdOutlinedTextField(
                modifier = Modifier
                    .defaultMinSize(minWidth = 100.dp)

                    .fillMaxWidth(0.48f),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                    keyboardType = KeyboardType.Text
                ),
                value = formState.value.lastName,
                onValueChange = {
                    formState.value =
                        formState.value.copy(lastName = it.trimStart().trimEnd())
                },
                label = "Last",
            )
        }




        Spacer(Modifier.height(16.dp))

        TdOutlinedTextField(
            value = formState.value.emailId,
            onValueChange = {
                formState.value =
                    formState.value.copy(emailId = it.trimStart().trimEnd())
            },
            label = "Email*",
            modifier = Modifier.fillMaxWidth()
        )


        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TdOutlinedTextField(
                value = formState.value.contactCode,
                onValueChange = {
                    formState.value =
                        formState.value.copy(contactCode = it.trimStart().trimEnd())
                },
                modifier = Modifier.width(80.dp),
//                label = "Code",

                readOnly = true
            )
            TdOutlinedTextField(
                value = formState.value.contact,
                onValueChange = {
                    formState.value =
                        formState.value.copy(contact = it.trimStart().trimEnd())
                },
                modifier = Modifier.weight(1f),
                label = "Contact*",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }



        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = formState.value.sameAsContact,
                onCheckedChange = {
                    formState.value =
                        formState.value.toggleSameAsContact(it)

                }
            )
            Text(
                "Same as Contact",
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface
            )
        }


        Row(
            modifier = Modifier.alpha(if (formState.value.sameAsContact) 0.4f else 1.0f),

            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TdOutlinedTextField(
                value = if (formState.value.sameAsContact) formState.value.contactCode else formState.value.whatsAppContactCode,
                onValueChange = {
                    formState.value =
                        formState.value.copy(whatsAppContactCode = it.trimStart().trimEnd())
                },
                modifier = Modifier.width(80.dp),
//                    label = "Code",
                readOnly = true
            )
            TdOutlinedTextField(
                value = if (formState.value.sameAsContact) formState.value.contact else formState.value.whatsAppContact,
                onValueChange = {
                    formState.value =
                        formState.value.copy(whatsAppContact = it.trimStart().trimEnd())
                },
                modifier = Modifier.weight(1f),
                label = "Whatsapp Contact",
                readOnly = formState.value.sameAsContact,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }



        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(modifier = Modifier.weight(3f)) {
                TdOutlinedTextField(
                    value = formState.value.gender,
                    onValueChange = {},
                    label = "Gender*",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expandedGender = true },
                    disableTypingForClick = true,
                    trailingIcon = {
                        Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                    }
                )
                DropdownMenu(
                    expanded = expandedGender,
                    onDismissRequest = { expandedGender = false }
                ) {
                    genderOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                Timber.d("expandedGender ${expandedGender}")
                                formState.value = formState.value.copy(gender = option)
                                expandedGender = false
                            }
                        )
                    }
                }
            }

            Box(modifier = Modifier.weight(4f)) {
                TdOutlinedTextField(
                    value = formState.value.bloodGroup,
                    onValueChange = {},
                    label = "Blood Group",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expandedBlood = true },
                    disableTypingForClick = true,
                    trailingIcon = {
                        Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                    }
                )
                DropdownMenu(
                    expanded = expandedBlood,
                    onDismissRequest = { expandedBlood = false }
                ) {
                    bloodOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                formState.value = formState.value.copy(bloodGroup = option)
                                expandedBlood = false
                            }
                        )
                    }
                }
            }

        }



        Spacer(Modifier.height(16.dp))



        TdDatePickerField(
            modifier = Modifier.fillMaxWidth(),
            label = "Registration Date*",

            value = formState.value.registrationDate,
            onValueChange = {
                formState.value =
                    formState.value.copy(registrationDate = it)
            }
        )

        Spacer(Modifier.height(16.dp))

        TdOutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                keyboardType = KeyboardType.Text
            ),
            value = formState.value.educationalQualification,
            onValueChange = {
                formState.value =
                    formState.value.copy(educationalQualification = it.trimStart())
            },
            label = "Educational Qualification",
        )

        Spacer(Modifier.height(16.dp))
        TdOutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = formState.value.exam,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                keyboardType = KeyboardType.Text
            ),
            onValueChange = {
                formState.value =
                    formState.value.copy(exam = it.trimStart())
            },
            label = "Exam*",
        )


        Spacer(Modifier.height(16.dp))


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


        SubmitButtonWidget(
            submitLabel = "Save",
            isSubmitEnabled = formState.value.isEnabled,
            onSubmit = onSubmit,
            onCancel = onCancel

        )

        // Actions
//        OfficeEditActions(
//            onCancel = onCancel,
//            onSave = { viewModel.submit(onSave) }
//        )
    }
}

@Preview(
    showBackground = true,
    heightDp = 1200
)
@Composable
fun StudentInfoFormWidgetPreview() {
    var state = remember {
        mutableStateOf(DummyDataStudent.FORM_INFO)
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
            StudentInfoFormWidget(formState = state)
        }

    }
}