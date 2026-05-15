package com.parikshapro.library.ui.sections.payments.filters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.office.selector.OfficeSelectorModal
import com.parikshapro.library.ui.sections.shifts.selector.ShiftSelectorModal
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.MiniButtonWidget
import com.parikshapro.library.ui.widgets.filters.FilterDateRangeWidget
import com.parikshapro.library.ui.widgets.filters.FiltersButtonWidget
import de.palm.composestateevents.EventEffect


/**
 * Created by Niraj on 21-08-2025
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun  PaymentFiltersModal (
    initialFilters: PaymentFilters = PaymentFilters(),
    isCancelable: Boolean = true,
    dismissTouchOutside: () -> Unit,

    onApply: (PaymentFilters) -> Unit,
//    onDone: () -> Unit = {},
    viewModel: PaymentFiltersViewModel = hiltViewModel()
) {

    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(Unit) {
//        viewModel.init(officeId, selectedShifts)
        viewModel.setInitialState(initialFilters)
    }

    EventEffect(
        event = viewModel.uiState.eventCompleted,
        onConsumed = viewModel::onConsumedEventCompleted
    ) {
        sheetState.hide()
        onApply(it)


    }

    if (viewModel.uiState.isShiftSelectorOpen) {
        val officeId = viewModel.uiState.paymentFilters.office?.id
        if (officeId != null) {
            ShiftSelectorModal(
                officeId = officeId,
                selectedShifts = viewModel.uiState.paymentFilters.selectedShifts,
                dismissTouchOutside = {
                    viewModel.closeShiftSelector()
                },
                onDone = {
                    viewModel.closeShiftSelector()
                    viewModel.setSelectedShifts(it)
                }
            )
        }
    }

    if (viewModel.uiState.isOfficeSelectorOpen) {
        val office = viewModel.uiState.paymentFilters.office
        OfficeSelectorModal(
            selectedOffice = office,
            isGlobal = false,
            dismissTouchOutside = {
                viewModel.closeOfficeSelector()
            },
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

        Box(Modifier) {
            PaymentFiltersScreen(
                uiState = viewModel.uiState,
                onClearShifts = {
                    viewModel.clearShifts()
                },
                onSelectShifts = {
                    viewModel.openShiftSelector()
                },
                onRemoveShift = {
                    viewModel.removeShift(it)
                },
                onSelectOffice = {
                    viewModel.openOfficeSelector()
                },
                onClearOffice = {
                    viewModel.clearOffice()
                },
                onSetDateRange = {
                    viewModel.setDateRange(it)
                },
                onClickSubmit = {
                    viewModel.triggerEventComplete()
                    /*                    scope.launch {
                                            sheetState.hide()
                                            viewModel.onDone()
                                        }*/
                }

//                leadersStateFlow = viewModel.pagingDataState,
            )
        }


    }
//        sheetContent = {
//
//
//        }
//    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentFiltersScreen(
//    modifier: Modifier = Modifier.widthIn(max = 264.dp),
    uiState: PaymentFiltersUiState,
    onSelectOffice: () -> Unit = {},
    onClearOffice: () -> Unit = {},
    onSelectShifts: () -> Unit = {},
    onClearShifts: () -> Unit = {},
    onRemoveShift: (ShiftRM) -> Unit = {},
    onSetDateRange: (FilterDateRange) -> Unit = {},

    onDateClick: () -> Unit = {},
    onClickSubmit: () -> Unit = {},
//    clearSelection: () -> Unit = {},
) {

    var context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxHeight(0.85f)
            .padding(TdResDimens.dp16),
        verticalArrangement = Arrangement.spacedBy(
            TdResDimens.dp24
        )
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
            TextButton(onClick = {
                onClickSubmit()
//                scope.launch { sheetState.hide(); onDone() }
            }) {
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


        Column(
            verticalArrangement = Arrangement.spacedBy(
                TdResDimens.dp6
            )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Office",
                    modifier = Modifier.padding(start = 8.dp),
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (uiState.paymentFilters.office != null) {
                    MiniButtonWidget(
                        label = "Clear"
                    ) {
                        onClearOffice.invoke()
                    }
                }
            }

            FiltersButtonWidget(
                modifier = Modifier.fillMaxWidth(),
                defaultLabel = "Select an office",
                color = if (uiState.paymentFilters.office != null) MaterialTheme.colorScheme.onSurface
                else MaterialTheme.colorScheme.primary,
                selectedLabel = uiState.paymentFilters.office?.name,
            ) {
                onSelectOffice.invoke()
            }
        }
        /*
        if (uiState.paymentFilters.office != null) {

            Column(
                verticalArrangement = Arrangement.spacedBy(
                    TdResDimens.dp6
                )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Shift",
                        modifier = Modifier.padding(start = 8.dp),
                        style = TdResTextStyles.h6,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (uiState.paymentFilters.selectedShifts.isNotEmpty()) {
                        MiniButtonWidget(
                            label = "Clear"
                        ) {
                            onClearShifts.invoke()
                        }
                    }
                }

                FlowRow(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FiltersButtonWidget(
                        modifier = if (uiState.paymentFilters.selectedShifts.isNotEmpty()) {
                            Modifier
                        } else {
                            Modifier.fillMaxWidth()
                        },
                        defaultLabel = "Add Shift",
                        color = if (uiState.paymentFilters.selectedShifts.isNotEmpty()) MaterialTheme.colorScheme.onSurface
                        else MaterialTheme.colorScheme.primary,
                    ) {
                        onSelectShifts.invoke()
                    }
                    uiState.paymentFilters.selectedShifts.forEach { shift ->

                        FiltersButtonWidget(
                            modifier =
                                Modifier,
                            isClearable = true,
                            defaultLabel = "",
                            selectedLabel = shift.getTimeRange(),
                            onClickRemove = {
                                onRemoveShift.invoke(shift)
                            }
                        ) {
                            onSelectShifts.invoke()
                        }

                    }

                }


            }
        }
        */


        FilterDateRangeWidget(
            modifier = Modifier.fillMaxWidth(),
            filterDateRange = uiState.paymentFilters.dateRange,
            dateForLabels = PaymentFilters.DATE_FOR_LABELS,
            onClear = {
                onSetDateRange.invoke(it)
            },
            onChanged = {
                onSetDateRange.invoke(it)
            }

        )


        /*// Date
        Text("Date", style = MaterialTheme.typography.bodyMedium)
        Button(onClick = onDateClick) {
            Text(uiState.dateFilter?.label ?: "For")
        }*/


        /*  uiState.offices.forEach { office ->
              val isSelected = office == uiState.selectedOffice
              val bgColor =
                  if (isSelected) TdResColors.ParikshaProGreen.copy(alpha = 0.1f) else MaterialTheme.colorScheme.onSurface.copy(
                      alpha = 0.04f
                  )

              Box(
                  modifier = Modifier
                      .fillMaxWidth()
                      .clip(RoundedCornerShape(12.dp))
                      .background(bgColor)
                      .clickable { onSelected(office) }
                      .padding(16.dp)
              ) {
                  Row(
                      modifier = Modifier.fillMaxWidth(),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.SpaceBetween
                  ) {
                      Text(office.name ?: "")
                      if (isSelected) {
                          Icon(Icons.Default.Check, contentDescription = null)
                      }
                  }
              }

              Spacer(modifier = Modifier.height(8.dp))
          }*/
    }

}

@Preview()
@Composable
fun PaymentFiltersScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        PaymentFiltersScreen(
            uiState = PaymentFiltersUiState(
                paymentFilters = PaymentFilters(
                    office = DummyDataOffice.OFFICE,
                    selectedShifts = listOf(DummyDataShift.SHIFTS.first())

                )
            )
        )
    }
}