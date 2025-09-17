package com.parikshapro.library.ui.pages.configure.forms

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

import com.parikshapro.library.data.dummy.DummyDataTenant
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.images.DocumentPickerWidget
import com.parikshapro.library.ui.widgets.images.ImagePickerWidget
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField
import timber.log.Timber


/**
 * Created by Niraj on 14/08/2025
 */
@Composable
fun TenantInfoFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<TenantInfoFormState>,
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

        Spacer(Modifier.height(16.dp))

        DocumentPickerWidget(
            imageUrl = if (formState.value.logoPath?.isNotBlank() == true) DataConstants.URLS.PHOTO + formState.value.logoPath else null,
            imageUri = formState.value.avatarUri,
            uploadLabel="Upload Logo",

            onPicked = {
                if(it!=null) {
                    Timber.d("Image Picked ${it.path}")
                    formState.value = formState.value.copy(
                        avatarUri = it,
                        avatarSynced = false
                    )
                }
            }
        )

        /*ImagePickerWidget(
            size = TdResDimens.dp108,
            imageUrl = if (formState.value.logoPath?.isNotBlank() == true) DataConstants.URLS.PHOTO + formState.value.logoPath else null,
            imageUri = formState.value.avatarUri,
            labelAddImage = "Upload Logo",

            onPicked = {
                if (it != null) {
                    Timber.d("Image Picked ${it.path}")
                    formState.value = formState.value.copy(
                        avatarUri = it,
                        avatarSynced = false
                    )
                }
            }
        )*/



        Spacer(Modifier.height(16.dp))



        TdOutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words, // Capitalize first letter of each word
                keyboardType = KeyboardType.Text
            ),
            value = formState.value.organizationName,
            onValueChange = {
                formState.value =
                    formState.value.copy(organizationName = it.trimStart())
            },
            label = "Organization Name*",
        )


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
fun TenantInfoFormWidgetPreview() {
    var state = remember {
        mutableStateOf(DummyDataTenant.FORM_INFO)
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
            TenantInfoFormWidget(formState = state)
        }

    }
}