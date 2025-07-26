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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataAllocation
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.domain.parts.students.states.rememberStudentById
import com.parikshapro.library.ui.pages.allocations.seats.edit.forms.SeatAllocationFormWidget
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.payments.inputs.PaymentTypeInputField
import com.parikshapro.library.ui.sections.students.inputs.StudentInputField
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField


/**
 * Created by Niraj on 26-07-2025
 */
@Composable
fun PaymentFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<PaymentFormState>,
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {}
) {
    val state = formState.value

    val student by rememberStudentById(formState.value.studentId)
    Column(
    modifier = modifier
    .verticalScroll(rememberScrollState())
    .padding(16.dp),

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

        TdOutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Amount",
            value = formState.value.transactionAmount?.toString() ?: "",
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
        PaymentTypeInputField(
            value = formState.value.paymentType,
            onValueChange = {
                formState.value = formState.value.copy(
                    paymentType = it
                )
            }

        )

//        ExposedDropdownMenuBoxWithOptions(
//            label = "Mode",
//            options = listOf("CASH", "UPI", "CARD"),
//            selected = state.paymentMode,
//            onSelected = {
//                formState.value = state.copy(paymentMode = it)
//            }
//        )

//
//        Spacer(Modifier.height(16.dp))
//
//        // Mode
//        ExposedDropdownMenuBoxWithOptions(
//            label = "Mode",
//            options = listOf("CASH", "UPI", "CARD"),
//            selected = state.paymentMode,
//            onSelected = {
//                formState.value = state.copy(paymentMode = it)
//            }
//        )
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
            onCancel = onCancel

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
            PaymentFormWidget(formState = state,)
        }

    }
}