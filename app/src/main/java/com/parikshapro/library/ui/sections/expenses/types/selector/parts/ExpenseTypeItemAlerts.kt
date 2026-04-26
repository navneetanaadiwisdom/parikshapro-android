package com.parikshapro.library.ui.sections.expenses.types.selector.parts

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
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.widgets.buttons.AlertNoButton
import com.parikshapro.library.ui.widgets.buttons.AlertOkButton

/**
 * Created by Niraj on 20/04/2026
 */
@Composable
fun ExpenseTypeItemAlerts(
    type: ExpenseTypeRM,
    forDelete: Boolean = false,
    cantDelete: Boolean = false,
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
            title = { Text("Delete Expense Type") },
            text = {
                Column {
                    Text("Are you sure you want to delete it?")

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
                            Text(type.expenseType ?: "", style = TdResTextStyles.h6Medium)
                        },
                    )
                }
            }
        )
    } else if (cantDelete) {
        AlertDialog(
            onDismissRequest = onClickCancel,
            confirmButton = {
                AlertOkButton(
                    label = "OK",
                    onClick = onClickCancel
                )
            },
            title = { Text("Can't Delete") },
            text = { Text("${type.expenseType ?: ""} type is already used in expenses, so it cannot be deleted!") }
        )
    }
}
