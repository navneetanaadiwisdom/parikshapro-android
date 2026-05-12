package com.parikshapro.library.ui.pages.payments.edit.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.domain.parts.auth.states.rememberLibraryId
import com.parikshapro.library.domain.parts.tenants.states.rememberTenantById
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.payments.inputs.PaymentModeInputField
import com.parikshapro.library.ui.sections.payments.inputs.PaymentTypeInputField
import com.parikshapro.library.ui.sections.students.inputs.StudentInputField
import com.parikshapro.library.ui.sections.students.parts.StudentLockerAllocationCard
import com.parikshapro.library.ui.sections.students.parts.StudentSeatAllocationCard
import com.parikshapro.library.ui.shared.photo.PhotoButtonWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField
import com.parikshapro.library.ui.widgets.inputs.TdDateRangePickerField
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField


/**
 * Created by Niraj on 26-07-2025
 */
@Composable
fun PaymentEditFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<PaymentEditFormState>,
    student: StudentRM? = null,
    onPaymentTypeChanged: (paymentType: String) -> Unit = {},
    onPaymentModeChanged: (paymentMode: String) -> Unit = {},
    onClickOpenOffice:() -> Unit = {},
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {}
) {
    val state = formState.value

//    val student by rememberStudentById(formState.value.studentId)
    var tenantId by rememberLibraryId()
    var tenant by rememberTenantById(tenantId, isLocalFirst = true)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        StudentInputField(
            value = student,
            initialValueId = formState.value.initialStudentId,
            enabled = false,
            onValueChange = {
                formState.value = formState.value.copy(studentId = it?.id)
            }


        )

        // Amount


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            PaymentTypeInputField(
                modifier = Modifier.weight(3f),
                value = formState.value.paymentType,
                enabled = false,
                onValueChange = {
//                    formState.value = formState.value.updateAmountForPaymentType(
//                        it
//                    )
                    onPaymentTypeChanged(it)
                }

            )

            PaymentModeInputField(
                modifier = Modifier.weight(2f),
                value = formState.value.paymentMode,
                enabled = false,
                onValueChange = {
                    onPaymentModeChanged.invoke(it)
//                    formState.value = formState.value.copy(
//                        paymentMode = it
//                    )
                }

            )
        }

//        if()
        if (formState.value.paymentMode == DataConstants.Payment.MODE_UPI || formState.value.paymentMode == DataConstants.Payment.MODE_CASH) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(
                    TdResDimens.dp12
                ), verticalAlignment = Alignment.Bottom
            ) {

                if (formState.value.paymentMode == DataConstants.Payment.MODE_UPI && tenant?.qrCodePath != null) {

                    PhotoButtonWidget(
                        Modifier
                            .height(TextFieldDefaults.MinHeight)// 👇 will match the TextField height
                            .aspectRatio(1f),
                        iconSize = TdResDimens.dp28,
                        localIcon = R.drawable.ic_round_qr_code_2_24,
                        onlyIconInButton = true,
                        photoPath = tenant?.qrCodePath

                    )
                }
                TdOutlinedTextField(
                    modifier = Modifier.weight(1f),
                    label = if (formState.value.paymentMode == DataConstants.Payment.MODE_UPI) "Transaction Id*" else "Transaction Id",
                    value = formState.value.transactionId ?: "",
                    onValueChange = {
                        formState.value =
                            formState.value.copy(transactionId = it.trimStart().trimEnd())
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                )
            }


        }

        if (student != null) {
            if (formState.value.paymentType == DataConstants.Payment.TYPE_LOCKER_FEE) {
                StudentLockerAllocationCard(
//                modifier = Modifier.padding(horizontal = 20.dp),
                    student = student!!,
                    strictMode = true,
                    onLockerAllocation = null
                )
            } else if (formState.value.paymentType == DataConstants.Payment.TYPE_MONTHLY_FEE) {
                StudentSeatAllocationCard(
//                modifier = Modifier.padding(horizontal = 20.dp),
                    student = student!!,
                    onSeatAllocation = null
                )
            } else {
                // Office
                TdOutlinedTextField(
//                    modifier = Modifier.weight(1f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onClickOpenOffice() },
                    value = formState.value.office?.name ?: "",
                    onValueChange = {},
//                    enabled = false,
                    label = if(formState.value.office?.name!=null) "Office" else "",
                    placeholder = {
                        Text(
                            "Select Office",
                            style = TdResTextStyles.h5,
                            color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
                        )
                    },
//                    readOnly = true,
                    disableTypingForClick = true,

                    trailingIcon = {
                        Icon(Icons.Default.KeyboardArrowDown, contentDescription = null)
                    }
                )

            }
        }

        // TODO attach office


        TdOutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Amount",
            value = formState.value.transactionAmount?.let {
                if (it == it.toLong().toDouble()) it.toLong().toString() else it.toString()
            } ?: "",
            onValueChange = {
                formState.value =
                    formState.value.copy(transactionAmount = it.toDoubleOrNull())
            },
            prefix = {
                Text(text = "₹", style = TdResTextStyles.h4)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )

        if (formState.value.paymentType != DataConstants.Payment.TYPE_REGISTRATION_FEE) {
            TdDateRangePickerField(
                modifier = Modifier.fillMaxWidth(),
                label = "Period",

                startDate = formState.value.validFrom,
                endDate = formState.value.validTo,
                enabled = false,
                onDateRangeChange = { from, to ->
                    formState.value =
                        formState.value.copy(validFrom = from, validTo = to)
                }
            )
        }


        TdDatePickerField(
            modifier = Modifier.fillMaxWidth(),
            label = "Payment Date",

            value = formState.value.paymentDate,
            onValueChange = {
                formState.value =
                    formState.value.copy(paymentDate = it)
            }
        )

//
//        Spacer(Modifier.height(16.dp))
//
//        // Allocation Period
//        DateRangeSelector(
//            label = "Allocation Period",
//            startDate = state.validFrom,
//            endDate = state.validTo,
//            onDateChange = { from, to ->
//                formState.value = state.copy(validFrom = from, validTo = to)
//            }
//        )
//
//        Spacer(Modifier.height(16.dp))
//
//        // Payment Date
//        DatePickerInput(
//            label = "Payment Date",
//            selectedDate = state.paymentDate,
//            onDateSelected = {
//                formState.value = state.copy(paymentDate = it)
//            }
//        )

        Spacer(Modifier.height(24.dp))
        SubmitButtonWidget(
            submitLabel = "Save",
            isSubmitEnabled = formState.value.isEnabled,

            onSubmit = onSubmit,
//            onCancel = {
//                formState.value = formState.value.resetDto()
//            }
            onCancel = onCancel,

            )
    }
}


@Preview(showBackground = true)
@Composable
fun PaymentEditFormWidgetPreview() {
    val state = remember {
        mutableStateOf(DummyDataPayment.FORM_EDIT_STATE)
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
            PaymentEditFormWidget(formState = state,
                student = DummyDataStudent.STUDENT)
        }

    }
}
