package com.parikshapro.library.ui.pages.payments.edit.forms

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastRoundToInt
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.domain.parts.students.states.rememberStudentById
import com.parikshapro.library.types.offices.OfficePaymentSettingRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.payments.inputs.PaymentModeInputField
import com.parikshapro.library.ui.sections.payments.inputs.PaymentTypeInputField
import com.parikshapro.library.ui.sections.students.inputs.StudentInputField
import com.parikshapro.library.ui.sections.students.parts.StudentLockerAllocationCard
import com.parikshapro.library.ui.sections.students.parts.StudentSeatAllocationCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField
import com.parikshapro.library.ui.widgets.inputs.TdDateRangePickerField
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField


/**
 * Created by Niraj on 26-07-2025
 */
@Composable
fun PaymentFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<PaymentFormState>,
    student: StudentRM? = null,
    onPaymentTypeChanged: (paymentType: String) -> Unit = {},
    onSeatAllocation: () ->  Unit = {},
    onLockerAllocation: () ->  Unit = {},
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {}
) {
    val state = formState.value

    val student by rememberStudentById(formState.value.studentId)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        StudentInputField(
            value = student,
            initialValueId = formState.value.initialStudentId,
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
                onValueChange = {
                    onPaymentTypeChanged.invoke(it)
//                    formState.value = formState.value.copy(
//                        paymentMode = it
//                    )
                }

            )
        }

        if (student != null) {
            if (formState.value.paymentType == DataConstants.Payment.TYPE_LOCKER_FEE) {

                StudentLockerAllocationCard(
//                modifier = Modifier.padding(horizontal = 20.dp),
                    student = student!!,
                    strictMode = true,
                    onLockerAllocation = onLockerAllocation
                )
            }else  {

                StudentSeatAllocationCard(
//                modifier = Modifier.padding(horizontal = 20.dp),
                    student = student!!,
                    onSeatAllocation = onSeatAllocation
                )
            }
        }

        TdOutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Amount",
            value = formState.value.transactionAmount?.fastRoundToInt()?.toString()?:"",
            onValueChange = {
                formState.value =
                    formState.value.copy(transactionAmount = it.toDoubleOrNull())
//                text = it
//                it.toIntOrNull()?.let(onValueChange)
            },
            prefix = {
                Text(text = "₹", style = TdResTextStyles.h4)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )

        if(formState.value.paymentType != DataConstants.Payment.TYPE_REGISTRATION_FEE) {
            TdDateRangePickerField(
                modifier = Modifier.fillMaxWidth(),
                label = "Period",

                startDate = formState.value.validFrom,
                endDate = formState.value.validTo,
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
fun PaymentFormWidgetPreview() {
    var state = remember {
        mutableStateOf(DummyDataPayment.FORM_EDIT)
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
            PaymentFormWidget(formState = state)
        }

    }
}