package com.parikshapro.library.ui.sections.seats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataAllocation
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 21-07-2025
 */
@Composable
fun SeatsSelectorWidget(

    modifier: Modifier = Modifier,
    office: OfficeRM,
    allocations: List<SeatAllocationRM>  = emptyList(),
    selectedShiftIds: List<Int>  = emptyList(),
//    selectedFilter: SeatFilterOption = SeatFilterOption.ALL,
//    onFilterChanged: (SeatFilterOption) -> Unit ={},
    selectedShiftWithSeats: List<Pair<Int, Int>> = emptyList(),
    onSelectedShiftWithSeat: (Int, Int) -> Unit = { shift, seat -> {} },

//    onSeatSelected: (Int) -> Unit = {},
) {
    var selectedFilter by remember { mutableStateOf(SeatFilterOption.ALL) }

    var isUnifiedView by remember { mutableStateOf(true) }


    Column(modifier = modifier) {
        SeatFilterToggleWidget(
            selectedFilter = selectedFilter,
            onFilterChanged = {  selectedFilter = it },
            isUnifiedView = isUnifiedView,
            onViewToggle = { isUnifiedView = it },
        )

        Spacer(modifier = Modifier.height(8.dp))

        SeatGridWidget(
            office = office,
            allocations = allocations,
            selectedShiftIds = selectedShiftIds,
            selectedShiftWithSeats = selectedShiftWithSeats,
            onSelectedShiftWithSeat =  onSelectedShiftWithSeat,
            filter = selectedFilter,
            isUnifiedView = isUnifiedView,
        )
    }
}

@Preview(
    heightDp = 800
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
                office = DummyDataOffice.OFFICE,
                selectedShiftIds = listOf(204),
                allocations = listOf(DummyDataAllocation.ALLOCATION),
                selectedShiftWithSeats = listOf(Pair(204, 2)),

                )

            SeatsSelectorWidget(
                office = DummyDataOffice.OFFICE,
                selectedShiftIds = listOf(204, 201),
                allocations = listOf(DummyDataAllocation.ALLOCATION),
                selectedShiftWithSeats = listOf(Pair(204, 2)),


                )

        }
    }
}