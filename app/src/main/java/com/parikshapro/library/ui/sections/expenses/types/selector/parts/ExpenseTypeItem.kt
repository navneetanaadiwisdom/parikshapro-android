package com.parikshapro.library.ui.sections.expenses.types.selector.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles

/**
 * Created by Niraj on 20/04/2026
 */
@Composable
fun ExpenseTypeItem(
    type: ExpenseTypeRM,
    isSelected: Boolean,
    onSelected: (ExpenseTypeRM?) -> Unit,
    onEditClick: (ExpenseTypeRM) -> Unit,
    onDeleteClick: (ExpenseTypeRM) -> Unit
) {
    val controller = rememberExpenseItemTypeController(
        type = type,
        onDelete = onDeleteClick
    )

    ExpenseTypeItemAlerts(
        type = type,
        forDelete = controller.forDeleteDialog.value,
        cantDelete = controller.cantDeleteDialog.value,
        onClickDelete = { controller.confirmDelete() },
        onClickCancel = { controller.cancel() }
    )

    val bgColor = if (isSelected) TdResColors.ParikshaProGreen.copy(alpha = 0.1f)
    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable { onSelected(if (isSelected) null else type) }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(type.expenseType ?: "", style = TdResTextStyles.h5, color = MaterialTheme.colorScheme.onSurface)
            Row(verticalAlignment = Alignment.CenterVertically) {
                /*IconButton(onClick = { onEditClick(type) }) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Edit",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(4.dp).size(20.dp)
                    )
                }*/
                IconButton(onClick = { controller.tryCheckDelete() }) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f),
                        modifier = Modifier.padding(4.dp).size(20.dp)
                    )
                }
                if (isSelected) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = TdResColors.ParikshaProGreen)
                }
            }
        }
    }
}
