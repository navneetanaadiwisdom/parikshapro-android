package com.parikshapro.library.ui.pages.expenses.list.filters

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.office.selector.OfficeSelectorModal
import com.parikshapro.library.ui.widgets.buttons.MiniButtonWidget
import com.parikshapro.library.ui.widgets.filters.FilterDateRangeWidget
import com.parikshapro.library.ui.widgets.filters.FiltersButtonWidget
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj on 25/04/2026
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseFiltersModal(
    initialFilters: ExpenseFilters = ExpenseFilters(),
    dismissTouchOutside: () -> Unit,
    onApply: (ExpenseFilters) -> Unit,
    viewModel: ExpenseFiltersViewModel = hiltViewModel()
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(Unit) {
        viewModel.setInitialState(initialFilters)
    }

    EventEffect(
        event = viewModel.uiState.eventCompleted,
        onConsumed = viewModel::onConsumedEventCompleted
    ) {
        onApply(it)
    }

    if (viewModel.uiState.isOfficeSelectorOpen) {
        OfficeSelectorModal(
            selectedOffice = viewModel.uiState.expenseFilters.office,
            isGlobal = false,
            dismissTouchOutside = { viewModel.closeOfficeSelector() },
            onDone = {
                viewModel.closeOfficeSelector()
                viewModel.setOffice(it)
            }
        )
    }

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = dismissTouchOutside,
        shape = RoundedCornerShape(topStart = TdResDimens.dp20, topEnd = TdResDimens.dp20),
        dragHandle = null,
    ) {
        ExpenseFiltersScreen(
            uiState = viewModel.uiState,
            onSelectOffice = { viewModel.openOfficeSelector() },
            onClearOffice = { viewModel.clearOffice() },
            onSetDateRange = { viewModel.setDateRange(it) },
            onClickSubmit = { viewModel.triggerEventComplete() }
        )
    }
}

@Composable
fun ExpenseFiltersScreen(
    uiState: ExpenseFiltersUiState,
    onSelectOffice: () -> Unit,
    onClearOffice: () -> Unit,
    onSetDateRange: (FilterDateRange) -> Unit,
    onClickSubmit: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight(0.85f)
            .padding(TdResDimens.dp16),
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp24)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Active Filters", style = TdResTextStyles.h5)
            TextButton(onClick = onClickSubmit) {
                Text(
                    "Done",
                    color = TdResColors.blendColors(
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                        MaterialTheme.colorScheme.primary
                    ),
                    style = TdResTextStyles.button
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp6)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Office", style = TdResTextStyles.h6)
                if (uiState.expenseFilters.office != null) {
                    MiniButtonWidget(label = "Clear", onClick = onClearOffice)
                }
            }
            FiltersButtonWidget(
                modifier = Modifier.fillMaxWidth(),
                defaultLabel = "Select an office",
                selectedLabel = uiState.expenseFilters.office?.name,
                onClick = onSelectOffice
            )
        }

        FilterDateRangeWidget(
            modifier = Modifier.fillMaxWidth(),
            filterDateRange = uiState.expenseFilters.dateRange,
            dateForLabels = ExpenseFilters.DATE_FOR_LABELS,
            onClear = { onSetDateRange(it) },
            onChanged = { onSetDateRange(it) }
        )
    }
}
