package com.parikshapro.library.ui.sections.expenses.types.selector

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseTypeSelectorModal(
    selectedType: ExpenseTypeRM? = null,
    dismissTouchOutside: () -> Unit,
    onDone: (ExpenseTypeRM?) -> Unit = {},
    viewModel: ExpenseTypeSelectorViewModel = hiltViewModel()
) {
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(Unit) {
        viewModel.init(selectedType)
    }

    EventEffect(
        event = viewModel.uiState.eventCompleted,
        onConsumed = viewModel::onConsumedEventCompleted
    ) {
        scope.launch {
            sheetState.hide()
            onDone(it)
        }
    }

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = dismissTouchOutside,
        shape = RoundedCornerShape(topStart = TdResDimens.dp20, topEnd = TdResDimens.dp20),
        dragHandle = null,
    ) {
        ExpenseTypeSelectorScreen(
            uiState = viewModel.uiState,
            onSelected = viewModel::onSelected,
            onClickDone = dismissTouchOutside,
            onAddClick = viewModel::onAddClick,
            onEditClick = viewModel::onEditClick,
            onCancelEdit = viewModel::onCancelEdit,
            onSaveType = viewModel::onSaveType,
            onEditingTypeNameChange = viewModel::onEditingTypeNameChange
        )
    }
}

@Composable
fun ExpenseTypeSelectorScreen(
    uiState: ExpenseTypeSelectorUiState,
    onSelected: (ExpenseTypeRM?) -> Unit,
    onClickDone: () -> Unit,
    onAddClick: () -> Unit,
    onEditClick: (ExpenseTypeRM) -> Unit,
    onCancelEdit: () -> Unit,
    onSaveType: () -> Unit,
    onEditingTypeNameChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight(0.7f)
            .padding(TdResDimens.dp16),
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
    ) {
        if (uiState.isEditing) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (uiState.editingType == null) "Add Expense Type" else "Edit Expense Type",
                        style = TdResTextStyles.h5,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    IconButton(onClick = onCancelEdit) {
                        Icon(Icons.Default.Close, contentDescription = "Cancel")
                    }
                }

                OutlinedTextField(
                    value = uiState.editingTypeName,
                    onValueChange = onEditingTypeNameChange,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Type name") },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onCancelEdit,
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                            contentColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = onSaveType,
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(24.dp),
                        enabled = uiState.editingTypeName.isNotBlank()
                    ) {
                        Text(if (uiState.editingType == null) "Add Type" else "Update Type")
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Select Expense Type", style = TdResTextStyles.h5, color = MaterialTheme.colorScheme.onSurface)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    TextButton(onClick = onAddClick) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("Add New", style = TdResTextStyles.button, color = MaterialTheme.colorScheme.primary)
                    }
                    TextButton(onClick = onClickDone) {
                        Text("Done", style = TdResTextStyles.button, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }

            if (uiState.isInProgress) {
                Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.expenseTypes) { type ->
                        val isSelected = type.id == uiState.selectedType?.id
                        ExpenseTypeSelectorItemWidget(
                            type = type,
                            isSelected = isSelected,
                            onSelected = onSelected,
                            onEditClick = onEditClick
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ExpenseTypeSelectorItemWidget(
    type: ExpenseTypeRM,
    isSelected: Boolean,
    onSelected: (ExpenseTypeRM?) -> Unit,
    onEditClick: (ExpenseTypeRM) -> Unit
) {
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
                IconButton(onClick = { onEditClick(type) }) {
                    Icon(
                        Icons.Default.Edit, 
                        contentDescription = "Edit", 
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(4.dp)
                    )
                }
                if (isSelected) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = TdResColors.ParikshaProGreen)
                }
            }
        }
    }
}
