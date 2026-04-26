package com.parikshapro.library.ui.pages.expenses.list.parts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataExpense
import com.parikshapro.library.types.expenses.ExpenseRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AlertNoButton
import com.parikshapro.library.ui.widgets.buttons.AlertOkButton

/**
 * Created by Niraj on 20/04/2026
 */
@Composable
fun ExpenseItemAlerts(
    expense: ExpenseRM,
    forDelete: Boolean = false,
    onClickDelete: () -> Unit = {},
    onClickCancel: () -> Unit = {}
) {
    if (forDelete) {
        AlertDialog(
            onDismissRequest = onClickCancel,
            confirmButton = {
                AlertOkButton(
                    label = "Delete",
                    onClick = onClickDelete
                )
            },
            dismissButton = {
                AlertNoButton(
                    label = "Cancel",
                    onClick = onClickCancel
                )
            },
            title = { Text("Delete Expense") },
            text = {
                Column {
                    Text("Are you sure?")
                    Text("You want to delete this expense.")

                    SuggestionChip(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        onClick = {},
                        colors = SuggestionChipDefaults.suggestionChipColors(
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                            labelColor = TdResColors.blendColors(
                                MaterialTheme.colorScheme.onSurface.copy(0.8f),
                                MaterialTheme.colorScheme.primary
                            ),
                        ),
                        shape = RoundedCornerShape(12.dp),
                        label = {
                            Text(expense.expensesFor ?: "", style = TdResTextStyles.h6Medium)
                        },
                    )
                }
            }
        )
    }
}

@Preview(widthDp = 400)
@Composable
fun ExpenseItemAlertsPreview() {
    ParikshaProLibraryTheme(
        darkTheme = true,
        dynamicColor = false,
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ExpenseItemAlerts(
                expense = DummyDataExpense.EXPENSE_LIST.first(),
                forDelete = true
            )
        }
    }
}
