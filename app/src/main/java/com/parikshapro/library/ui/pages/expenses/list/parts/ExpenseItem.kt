package com.parikshapro.library.ui.pages.expenses.list.parts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.R
import com.parikshapro.library.types.expenses.ExpenseRM
import com.parikshapro.library.domain.parts.offices.states.rememberOfficeById
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.images.SquareImageWidget
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Created by Niraj on 20/04/2026
 */
@Composable
fun ExpenseItem(
    expense: ExpenseRM,
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {}
) {
    var expandedMenu by remember { mutableStateOf(false) }
    val office by rememberOfficeById(expense.officeId)

    val controller = rememberExpenseItemController(
        expense = expense,
        onDelete = onDelete
    )

    // --- Alert Dialogs ---
    ExpenseItemAlerts(
        expense = expense,
        forDelete = controller.forDeleteDialog.value,
        onClickDelete = { controller.confirmDelete() },
        onClickCancel = { controller.cancel() }
    )

    val dateStr = try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault())
        val outputFormat = SimpleDateFormat("d MMM", Locale.getDefault())
        val date = inputFormat.parse(expense.expenseDate ?: "")
        outputFormat.format(date ?: "")
    } catch (e: Exception) {
        ""
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp16))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            .clickable { onEdit() }
            .padding(TdResDimens.dp12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SquareImageWidget(
            imageUrl = null, // OfficeRM doesn't have photoPath
            placeholderName = office?.name ?: expense.expensesFor,
            size = 48.dp
        )

        Spacer(modifier = Modifier.width(TdResDimens.dp12))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = expense.expensesFor ?: "Unknown",
                style = TdResTextStyles.h5Medium.copy(fontSize = 16.sp)
            )
            Text(
                text = "${office?.name ?: ""}${if (dateStr.isNotEmpty()) ", $dateStr" else ""}",
                style = TdResTextStyles.h6.copy(
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            )
        }

        Text(
            text = "₹${expense.amount}",
            style = TdResTextStyles.h5Medium.copy(fontSize = 16.sp, fontWeight = FontWeight.Bold)
        )

        Box {
            IconButton(onClick = { expandedMenu = true }) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_more_circle),
                    contentDescription = "More"
                )
            }
            DropdownMenu(
                expanded = expandedMenu,
                onDismissRequest = { expandedMenu = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Edit") },
                    onClick = {
                        expandedMenu = false
                        onEdit()
                    },
                    leadingIcon = {
                        Icon(painterResource(id = R.drawable.ic_if_edit_2_outlined), contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                )
                    DropdownMenuItem(
                        text = { Text("Delete") },
                        onClick = {
                            expandedMenu = false
                            controller.tryCheckDelete()
                        },
                        leadingIcon = {
                            Icon(painterResource(id = R.drawable.ic_if_trash_outlined), contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExpenseItemPreview() {
    ParikshaProLibraryTheme {
        ExpenseItem(
            expense = ExpenseRM(
                id = 1,
                expensesFor = "Maintenance",
                amount = 1000,
                expenseDate = "2026-11-08T18:30:00.000+0000",
                officeId = 1,
                year = 2026,
                month = 11,
                totalTransactionAmount = 1000
            )
        )
    }
}
