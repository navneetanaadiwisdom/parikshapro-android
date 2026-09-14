package com.parikshapro.library.ui.student.pages.dashboard.payments.parts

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
import com.parikshapro.library.ui.student.sections.tenant.selector.STTenantSelectorModal
import com.parikshapro.library.ui.widgets.buttons.MiniButtonWidget
import com.parikshapro.library.ui.widgets.filters.FilterDateRangeWidget
import com.parikshapro.library.ui.widgets.filters.FiltersButtonWidget
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.launch

/**
 * Created by Niraj Agent on 14-09-2026
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun STPaymentFiltersModal(
    initialFilters: STPaymentFilters = STPaymentFilters(),
    dismissTouchOutside: () -> Unit,
    onApply: (STPaymentFilters) -> Unit,
    viewModel: STPaymentFiltersViewModel = hiltViewModel()
) {
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(Unit) {
        viewModel.setInitialState(initialFilters)
    }

    EventEffect(
        event = viewModel.uiState.eventCompleted,
        onConsumed = viewModel::onConsumedEventCompleted
    ) {
        scope.launch {
            sheetState.hide()
            onApply(it)
        }
    }

    if (viewModel.uiState.isLibrarySelectorOpen) {
        STTenantSelectorModal(
            selectedTenant = viewModel.uiState.paymentFilters.library,
            dismissTouchOutside = { viewModel.closeLibrarySelector() },
            onDone = {
                viewModel.closeLibrarySelector()
                viewModel.setLibrary(it)
            }
        )
    }

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = dismissTouchOutside,
        shape = RoundedCornerShape(topStart = TdResDimens.dp20, topEnd = TdResDimens.dp20),
        dragHandle = null,
    ) {
        STPaymentFiltersScreen(
            uiState = viewModel.uiState,
            onSelectLibrary = { viewModel.openLibrarySelector() },
            onClearLibrary = { viewModel.clearLibrary() },
            onSetDateRange = { viewModel.setDateRange(it) },
            onClickSubmit = { viewModel.triggerEventComplete() }
        )
    }
}

@Composable
fun STPaymentFiltersScreen(
    uiState: STPaymentFiltersUiState,
    onSelectLibrary: () -> Unit = {},
    onClearLibrary: () -> Unit = {},
    onSetDateRange: (FilterDateRange) -> Unit = {},
    onClickSubmit: () -> Unit = {},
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
            Text(
                "Active Filters",
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface
            )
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

        // Library Filter
        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp6)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Library",
                    modifier = Modifier.padding(start = 8.dp),
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (uiState.paymentFilters.library != null) {
                    MiniButtonWidget(label = "Clear") {
                        onClearLibrary()
                    }
                }
            }

            FiltersButtonWidget(
                modifier = Modifier.fillMaxWidth(),
                defaultLabel = "Select a library",
                color = if (uiState.paymentFilters.library != null) MaterialTheme.colorScheme.onSurface
                        else MaterialTheme.colorScheme.primary,
                selectedLabel = uiState.paymentFilters.library?.organizationName,
            ) {
                onSelectLibrary()
            }
        }

        // Date Filter
        FilterDateRangeWidget(
            modifier = Modifier.fillMaxWidth(),
            filterDateRange = uiState.paymentFilters.dateRange,
            dateForLabels = STPaymentFilters.DATE_FOR_LABELS,
            onClear = { onSetDateRange(it) },
            onChanged = { onSetDateRange(it) }
        )
    }
}
