package com.parikshapro.library.ui.sections.seats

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
import com.parikshapro.library.data.dummy.DummyDataSeatAllocation
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.seats.filters.SeatFilterOption
import com.parikshapro.library.ui.sections.seats.filters.SeatFilterToggleWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 21-07-2025
 */
@Composable
fun SeatsSelectorWidget(

    modifier: Modifier = Modifier,
    totalSeatsCount: Int,
    allocations: List<SeatAllocationRM> = emptyList(),
    seatRequests: List<OWSeatRequestRM> = emptyList(),
    showFilter: Boolean =  true,

    leadingHeader: @Composable (() -> Unit)? = null,
//    availableShiftIds: List<Int>  = emptyList(),

    availableShifts: List<ShiftRM> = emptyList(),
//    selectedFilter: SeatFilterOption = SeatFilterOption.ALL,
//    onFilterChanged: (SeatFilterOption) -> Unit ={},
    selectedShiftWithSeats: List<Pair<Int, Int>> = emptyList(),
    onSelectedShiftWithSeat: (List<Pair<Int, Int>>) -> Unit = { },

    onlyClick: Boolean = false,
    onShiftWithSeatAlert: (List<Pair<Int, Int>>) -> Unit = { }

//    onSeatSelected: (Int) -> Unit = {},
) {
    var selectedFilter by remember { mutableStateOf(SeatFilterOption.ALL) }

    var isUnifiedView by remember { mutableStateOf(false) }




    Column(modifier = modifier) {


        SeatFilterToggleWidget(
            showFilter=showFilter,
            leadingHeader=leadingHeader,
            selectedFilter = selectedFilter,
            onFilterChanged = { selectedFilter = it },
            isUnifiedView = isUnifiedView,
            onViewToggle = { isUnifiedView = it },
        )

//        Spacer(modifier = Modifier.height(8.dp))

        SeatGridWidget(
            modifier = Modifier
                .fillMaxWidth()
                .padding( 12.dp),
            totalSeatsCount = totalSeatsCount,
            allocations = allocations,
            seatRequests = seatRequests,
            availableShifts = availableShifts,
            selectedShiftWithSeats = selectedShiftWithSeats,
            onSelectedShiftWithSeat = onSelectedShiftWithSeat,

            onlyClick = onlyClick,
            filter = selectedFilter,
            isUnifiedView = isUnifiedView,
            onShiftWithSeatAlert = onShiftWithSeatAlert
        )
    }
}

@Preview(
    heightDp = 1200
)
@Composable
fun SeatsSelectorWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
//            SeatsSelectorWidget(
//                office = DummyDataOffice.OFFICE
//            )

            SeatsSelectorWidget(
                totalSeatsCount = 20,
                availableShifts = DummyDataShift.SHIFTS.subList(0, 1),
                allocations = listOf(DummyDataSeatAllocation.ALLOCATION),
                selectedShiftWithSeats = listOf(Pair(204, 2)),

                )

            SeatsSelectorWidget(
                totalSeatsCount = 20,

                availableShifts = DummyDataShift.SHIFTS,
                allocations = listOf(DummyDataSeatAllocation.ALLOCATION),
//                selectedShiftWithSeats = listOf(Pair(204, 2)),


                )

        }
    }
}