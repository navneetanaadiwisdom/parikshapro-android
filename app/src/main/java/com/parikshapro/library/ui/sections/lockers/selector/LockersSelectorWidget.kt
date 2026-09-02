package com.parikshapro.library.ui.sections.lockers.selector

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataLockerAllocation
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.students.OWLockerRequestRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.lockers.LockerGridWidget
import com.parikshapro.library.ui.sections.lockers.filters.LockerFilterOption
import com.parikshapro.library.ui.sections.lockers.filters.LockerFilterToggleWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 27-08-2025
 */
@Composable
fun LockersSelectorWidget(
    modifier: Modifier = Modifier,
    totalLockersCount: Int,
    allocations: List<LockerAllocationRM> = emptyList(),
    lockerRequests: List<OWLockerRequestRM> = emptyList(),
    showFilter: Boolean = true,
    leadingHeader: @Composable (() -> Unit)? = null,
    selectedLocker: Int? = null,
    onSelectedLocker: (Int?) -> Unit = { },
    onlyClick: Boolean = false,
    onLockerAlert: (Int) -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf(LockerFilterOption.ALL) }



    Column(modifier = modifier) {


        LockerFilterToggleWidget(
            showFilter=showFilter,
            leadingHeader=leadingHeader,
            selectedFilter = selectedFilter,
            onFilterChanged = { selectedFilter = it },
        )

//        Spacer(modifier = Modifier.height(8.dp))

        LockerGridWidget(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            totalLockersCount = totalLockersCount,
            allocations = allocations,
            lockerRequests = lockerRequests,
            selectedLocker = selectedLocker,
            onSelectedLocker = onSelectedLocker,

            onLockerAlert = onLockerAlert,
            onlyClick = onlyClick,
            filter = selectedFilter,
        )
    }
}

@Preview(
    heightDp = 800
)
@Composable
fun LockersSelectorWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
//            LockersSelectorWidget(
//                office = DummyDataOffice.OFFICE
//            )

            LockersSelectorWidget(
                totalLockersCount = 20,
                allocations = listOf(DummyDataLockerAllocation.ALLOCATION),
                selectedLocker = 2,


                )

            LockersSelectorWidget(
                totalLockersCount = 20,
                allocations = listOf(DummyDataLockerAllocation.ALLOCATION),
            )

        }
    }
}