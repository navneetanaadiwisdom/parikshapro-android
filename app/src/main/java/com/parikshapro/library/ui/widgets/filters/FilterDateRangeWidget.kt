package com.parikshapro.library.ui.widgets.filters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.filters.FilterDateRange
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.filters.StudentFilters
import com.parikshapro.library.ui.sections.students.filters.StudentFiltersScreen
import com.parikshapro.library.ui.sections.students.filters.StudentFiltersUiState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.MiniButtonWidget
import com.parikshapro.library.ui.widgets.pickers.MonthPickerBottomSheet
import com.parikshapro.library.ui.widgets.pickers.YearPickerBottomSheet


/**
 * Created by Niraj on 19-08-2025
 */
@Composable
fun FilterDateRangeWidget(
    modifier: Modifier = Modifier,
    filterDateRange: FilterDateRange = FilterDateRange(),
    dateForLabels: Map<Int, String> = mapOf(),
    onClear: (FilterDateRange) -> Unit = {},
    onChanged: (FilterDateRange) -> Unit = {}
) {

    var paymentForExpandedState by remember { mutableStateOf(false) }
    var paymentOperatorExpandedState by remember { mutableStateOf(false) }

    var expandedYearPicker by remember { mutableStateOf(false) }

    var expandedMonthPicker by remember { mutableStateOf(false) }

    /*val selectedLabel = remember(value) {
        DataConstants.Payment.TYPE_LABELS.find { it.first == value }?.second ?: value
    }*/

    if (expandedYearPicker) {

        YearPickerBottomSheet(
            selectedYear = filterDateRange.dateYear,
            dismissTouchOutside = {
                expandedYearPicker = false
            },
            onSubmit = { newYear ->
                onChanged(filterDateRange.setDateYear(newYear))
                expandedYearPicker = false
            })
    }


    if (expandedMonthPicker) {

        MonthPickerBottomSheet(
            selectedMonth = filterDateRange.dateMonth,
            dismissTouchOutside = {
                expandedMonthPicker = false
            },
            onSubmit = { newMonth ->
                onChanged(filterDateRange.setDateMonth(newMonth))
                expandedMonthPicker = false
            })
    }

    Column(
        modifier = modifier,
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
                "Date",
                modifier = Modifier.padding(start = 8.dp),
                style = TdResTextStyles.h6,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (filterDateRange.dateFor != null) {
                MiniButtonWidget(
                    label = "Clear"
                ) {
                    onClear.invoke(filterDateRange.clear())
                }
            }
        }

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(modifier = Modifier.weight(1f)) {
                FiltersButtonWidget(
                    modifier =
                        modifier.fillMaxWidth(),

                    isDropdownAction = true,
                    selectedLabel = filterDateRange.dateFor?.let { dateForLabels[it] },
                    defaultLabel = "For",
                    color = if (filterDateRange.dateFor != null) MaterialTheme.colorScheme.onSurface
                    else MaterialTheme.colorScheme.primary,
                ) {
                    paymentForExpandedState = true
//                filterDateRange.setDateFor(it)
//                    onSelectDate.invoke()
                }

                DropdownMenu(
                    expanded = paymentForExpandedState,
                    onDismissRequest = { paymentForExpandedState = false }
                ) {
                    dateForLabels.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option.value) },
                            onClick = {
//                        Timber.d("expandedGender ${expandedState}")
                                onChanged(filterDateRange.setDateFor(option.key))
                                paymentForExpandedState = false
                            }
                        )
                    }
                }
            }

            Box(modifier = Modifier.weight(1f)) {

                FiltersButtonWidget(
                    modifier =
                        modifier.fillMaxWidth(),

                    disabled = filterDateRange.dateFor == null,
                    defaultLabel = "Date Operator",
                    selectedLabel = filterDateRange.dateOperation?.let { FilterDateRange.DATE_OPERATOR_LABELS[it] },

                    color = if (filterDateRange.dateOperation == null && filterDateRange.dateFor != null) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface,
                ) {
                    paymentOperatorExpandedState = true
//                    onSelectDate.invoke()
                }

                DropdownMenu(
                    expanded = paymentOperatorExpandedState,
                    onDismissRequest = { paymentOperatorExpandedState = false }
                ) {
                    FilterDateRange.DATE_OPERATOR_LABELS.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option.value) },
                            onClick = {
//                        Timber.d("expandedGender ${expandedState}")
                                onChanged(filterDateRange.setDateOperator(option.key))
                                paymentOperatorExpandedState = false
                            }
                        )
                    }
                }
            }

            if (filterDateRange.dateOperation == FilterDateRange.DATE_OPERATOR_BY_MONTH) {
                FiltersButtonWidget(
                    modifier =
                        Modifier.fillMaxWidth(),
                    isDropdownAction = true,
                    defaultLabel = "Select Month",
                    selectedLabel = filterDateRange.dateMonth?.let { DataConstants.Common.MONTHS_DETAIL_LABELS[it - 1] },
                    color = if (filterDateRange.dateMonth == null) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface,

                ) {

                    expandedMonthPicker =  true
                }
            }

            if (filterDateRange.dateOperation == FilterDateRange.DATE_OPERATOR_BY_YEAR) {

                FiltersButtonWidget(
                    modifier =
                        Modifier.fillMaxWidth(),
                    isDropdownAction = true,
                    defaultLabel = "Select Year",
                    selectedLabel = filterDateRange.dateYear?.toString(),
                    color = if (filterDateRange.dateYear == null) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface,

                ) {

                    expandedYearPicker =  true
                }
            }

            if (filterDateRange.dateOperation == FilterDateRange.DATE_OPERATOR_RANGE) {

                FilterDateRangeButtonWidget(
                    modifier =
                        Modifier.fillMaxWidth(),
                    startDate = filterDateRange.dateFrom,
                    endDate = filterDateRange.dateTo,
                    color = if (filterDateRange.dateFrom != null || filterDateRange.dateTo != null) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface,
                    onDateRangeChange = { start, end ->
//                            onRemoveShift.invoke(shift)
                        onChanged(filterDateRange.setDate(start, end))

                    }
                )
            }
        }


    }
}


@Preview(
    widthDp = 400
)
@Composable
fun FilterDateRangeWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {

        Column(verticalArrangement = Arrangement.spacedBy(32.dp)) {
            FilterDateRangeWidget(
                modifier = Modifier.fillMaxWidth(),
                filterDateRange = FilterDateRange(

                )
            )

            FilterDateRangeWidget(
                modifier = Modifier.fillMaxWidth(),
                filterDateRange = FilterDateRange(

                    dateFor = StudentFilters.DATE_FOR_REGISTRATION
                ),
                dateForLabels = StudentFilters.DATE_FOR_LABELS
            )

            FilterDateRangeWidget(
                modifier = Modifier.fillMaxWidth(),
                filterDateRange = FilterDateRange(
                    dateFor = StudentFilters.DATE_FOR_REGISTRATION,
                    dateOperation = FilterDateRange.DATE_OPERATOR_BY_YEAR,
                    dateYear = 2015
                ),
                dateForLabels = StudentFilters.DATE_FOR_LABELS
            )

            FilterDateRangeWidget(
                modifier = Modifier.fillMaxWidth(),
                filterDateRange = FilterDateRange(
                    dateFor = StudentFilters.DATE_FOR_REGISTRATION,
                    dateOperation = FilterDateRange.DATE_OPERATOR_BY_MONTH,
                    dateMonth = 4
                ),
                dateForLabels = StudentFilters.DATE_FOR_LABELS
            )

            FilterDateRangeWidget(
                modifier = Modifier.fillMaxWidth(),
                filterDateRange = FilterDateRange(
                    dateFor = StudentFilters.DATE_FOR_REGISTRATION,
                    dateOperation = FilterDateRange.DATE_OPERATOR_THIS_WEEK
                ),
                dateForLabels = StudentFilters.DATE_FOR_LABELS
            )
            Spacer(Modifier.height(2.dp))

            /* FilterDateRangeWidget(

                 filterDateRange = FilterDateRange()
             )*/
        }

    }
}