package com.parikshapro.library.ui.sections.payments.filters

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.students.filters.StudentFilterWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.FilterIconBadgeWidget
import com.parikshapro.library.ui.widgets.search.SearchInputWidget


/**
 * Created by Niraj on 21-08-2025
 */
@Composable
fun PaymentFilterWidget(
    modifier: Modifier = Modifier, filters: PaymentFilters,
    onFiltersChanged: (PaymentFilters) -> Unit = {}
) {

    //    var filterState by remember { mutableStateOf(PaymentFilters()) }
    var isModalOpen by remember { mutableStateOf(false) }

    // Count chips -> office + shifts + maybe date
    val activeFiltersCount =
        (if (filters.office != null) 1 else 0) +
                filters.selectedShifts.size +
                (if (filters.dateRange.hasValue()) 1 else 0)

//    +
//                (if (filterState.dateFilter != null) 1 else 0)

    /*FilterIconBadgeWidget(
        modifier = modifier,
        count = activeFiltersCount,
        onClick = { isModalOpen = true }
    )*/

    SearchInputWidget(
        modifier.clickable{
            isModalOpen = true
        },
        hint = "Apply Filter ..",
        disableTypingForClick = true,
        trailingIcon = {

            FilterIconBadgeWidget(
                modifier = modifier,
                count = activeFiltersCount,
                onClick = { isModalOpen = true }
            )
            /*StudentFilterWidget(
                modifier = Modifier,
                filters = uiState.filters,
                onFiltersChanged = {
                    onFiltersChanged?.invoke(it)
                }
            )*/
        },

    )

    if (isModalOpen) {
        PaymentFiltersModal(
            initialFilters = filters,
            dismissTouchOutside = { isModalOpen = false },
            onApply = { appliedState ->
//                filters = appliedState
                onFiltersChanged(appliedState)
                isModalOpen = false
            }
        )
    }

    /* FilterIconBadgeWidget(
         modifier = modifier,
         count = 2,
         onClick = {

         }

     )*/
}

@Preview()
@Composable
fun PaymentFilterWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            modifier = Modifier.defaultMinSize(64.dp),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
            horizontalAlignment = Alignment.Start
        ) {
            PaymentFilterWidget(
                filters = PaymentFilters()


            )
            PaymentFilterWidget(
                filters = PaymentFilters(
                    office = DummyDataOffice.OFFICE
                )

            )

            PaymentFilterWidget(
                filters = PaymentFilters(

                    office = DummyDataOffice.OFFICE,
                    selectedShifts = DummyDataShift.SHIFTS
                )

            )


        }
    }
}