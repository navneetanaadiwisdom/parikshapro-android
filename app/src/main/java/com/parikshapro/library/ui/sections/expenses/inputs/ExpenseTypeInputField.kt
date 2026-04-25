package com.parikshapro.library.ui.sections.expenses.inputs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.expenses.types.selector.ExpenseTypeSelectorModal
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField

/**
 * Created by Niraj on 25/04/2026
 */
@Composable
fun ExpenseTypeInputField(
    modifier: Modifier = Modifier,
    value: ExpenseTypeRM? = null,
    onValueChange: (ExpenseTypeRM?) -> Unit = { },
) {
    val showSelector = remember { mutableStateOf(false) }

    if (showSelector.value) {
        ExpenseTypeSelectorModal(
            selectedType = value,
            dismissTouchOutside = {
                showSelector.value = false
            },
            onDone = {
                onValueChange.invoke(it)
                showSelector.value = false
            }
        )
    }

    TdOutlinedTextField(
        modifier = modifier
            .clickable {
                showSelector.value = true
            },
        label = if (value?.expenseType != null) "Expense Type" else "",
        placeholder = {
            Text(
                "Select Expense Type",
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
            )
        },
        readOnly = true,
        disableTypingForClick = true,
        value = value?.expenseType ?: "",
        onValueChange = { },
        trailingIcon = {
            Icon(Icons.Default.ArrowDropDown, contentDescription = null)
        }
    )
}
