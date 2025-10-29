package com.parikshapro.library.ui.sections.students.filters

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
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.FilterIconBadgeWidget


/**
 * Created by Niraj on 17-08-2025
 */
@Composable
fun StudentFilterWidget(
    modifier: Modifier = Modifier, filters: StudentFilters,                       // ✅ now parameter
    onFiltersChanged: (StudentFilters) -> Unit = {}
) {

//    var filterState by remember { mutableStateOf(StudentFilters()) }
    var isModalOpen by remember { mutableStateOf(false) }

    // Count chips -> office + shifts + maybe date
    val activeFiltersCount =
        (if (filters.office != null) 1 else 0) +
                filters.selectedShifts.size +
                (if (filters.status != DataConstants.Student.STATUS_ACTIVE) 1 else 0) +

                (if (filters.seatNumber != null) 1 else 0) +
                (if (filters.lockerNumber != null) 1 else 0) +

                (if (filters.dateRange.hasValue()) 1 else 0)

//    +
//                (if (filterState.dateFilter != null) 1 else 0)

    FilterIconBadgeWidget(
        modifier = modifier,
        count = activeFiltersCount,
        onClick = { isModalOpen = true }
    )

    if (isModalOpen) {
        StudentFiltersModal(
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
fun StudentFilterWidgetPreview() {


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
            StudentFilterWidget(
                filters = StudentFilters()


            )
            StudentFilterWidget(
                filters = StudentFilters(
                    office = DummyDataOffice.OFFICE
                )

            )

            StudentFilterWidget(
                filters = StudentFilters(

                    office = DummyDataOffice.OFFICE,
                    selectedShifts = DummyDataShift.SHIFTS
                )

            )


        }
    }
}