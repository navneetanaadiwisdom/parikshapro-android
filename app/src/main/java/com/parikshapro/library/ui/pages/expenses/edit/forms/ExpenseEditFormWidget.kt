package com.parikshapro.library.ui.pages.expenses.edit.forms

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.parikshapro.library.domain.parts.expenses.states.rememberExpenseTypeByFor
import com.parikshapro.library.domain.parts.offices.states.rememberOfficeById
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.pages.expenses.edit.forms.ExpenseFormState
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.expenses.inputs.ExpenseTypeInputField
import com.parikshapro.library.ui.sections.office.inputs.OfficeInputField
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField

import java.util.Date

/**
 * Created by Niraj on 21/04/2026
 */
@Composable
fun ExpenseEditFormWidget(
    modifier: Modifier = Modifier,
    formState: ExpenseFormState,
    onExpenseForChange: (String) -> Unit,
    onAmountChange: (String) -> Unit,
    onDateChange: (Date?) -> Unit,
    onOfficeChanged: (OfficeRM?) -> Unit = { },
    onSubmit: () -> Unit
) {
    val office by rememberOfficeById(formState.officeId, allowNullable = true)
    val expenseType by rememberExpenseTypeByFor(formState.expensesFor, allowNullable = true)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(TdResDimens.dp20),
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
    ) {

        // Office
        OfficeInputField(
            modifier = Modifier.fillMaxWidth(),
            value = office,
            onValueChange = {
                onOfficeChanged(it)
            },
        )

        // Expense Type
        ExpenseTypeInputField(
            modifier = Modifier.fillMaxWidth(),
            value = expenseType,
            onValueChange = {
                onExpenseForChange(it?.expenseType ?: "")
            }
        )

//        TdOutlinedTextField(
//            value = formState.expensesFor,
//            onValueChange = onExpenseForChange,
//            label = "Expense For",
//            placeholder = { Text("e.g. Electricity Bill") },
//            modifier = Modifier.fillMaxWidth()
//        )

        TdOutlinedTextField(
            value = formState.amount,
            onValueChange = onAmountChange,
            label = "Amount",
            placeholder = { Text("0") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        TdDatePickerField(
            value = formState.expenseDate,
            onValueChange = onDateChange,
            label = "Date",
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onSubmit,
                enabled = formState.isEnabled,
                modifier = Modifier
                    .height(TdResDimens.dp48)
                    .padding(horizontal = TdResDimens.dp8),
                shape = RoundedCornerShape(TdResDimens.dp20)
            ) {
                Text(
                    text = "Save Expense",
                    style = TdResTextStyles.button
                )
            }
        }
    }
}
