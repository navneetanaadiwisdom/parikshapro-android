package com.parikshapro.library.ui.sections.seats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataAllocation
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import kotlin.math.max

/**
 * Created by Niraj on 19-07-2025
 */


@Composable
fun SeatGridWidget(
    modifier: Modifier = Modifier,
    office: OfficeRM,
    allocations: List<SeatAllocationRM> = emptyList(),
    selectedShiftIds: List<Int> = emptyList(),
//    selectedSeat: Int? = null,
    selectedShiftWithSeats: List<Pair<Int, Int>> = emptyList(),
    onSelectedShiftWithSeat: (Int, Int) -> Unit = { shift, seat -> {} },
    filter: SeatFilterOption = SeatFilterOption.ALL,
    isUnifiedView: Boolean = true, // new param
    seatSize: Dp = 56.dp,
    seatSpacing: Dp = 8.dp
) {
//
    var selectedSeatRestriction = remember(selectedShiftWithSeats) {
        selectedShiftWithSeats.firstOrNull()

    }

    val windowInfo = LocalWindowInfo.current
    val screenWidth = with(LocalDensity.current) { windowInfo.containerSize.width.toDp() }
    val columns = max(1, (screenWidth / (seatSize + seatSpacing)).toInt())

    if (isUnifiedView || selectedShiftIds.size <= 1) {
        SingleShiftSeatGrid(
            shiftIds = selectedShiftIds,
            allocations = allocations,
            office = office,
            selectedSeat = selectedShiftWithSeats.map { it.second }.toSet().toList().firstOrNull(),
            onSeatSelected = {

                selectedShiftIds.forEach { shiftId ->
                    onSelectedShiftWithSeat(shiftId, it)
                }
            },
            filter = filter,
            seatSize = seatSize,
            seatSpacing = seatSpacing,
            columns = columns
        )
    } else {
        Column {
            selectedShiftIds.forEach { shiftId ->
                Text(
                    text = "Shift $shiftId",
                    modifier = Modifier.padding(start = 8.dp, top = 12.dp),
                    fontWeight = FontWeight.SemiBold
                )

                SingleShiftSeatGrid(
                    shiftIds = listOf(shiftId),
                    allocations = allocations,
                    office = office,
                    restrictForSelectedSeat = if (selectedSeatRestriction != null && selectedSeatRestriction.first != shiftId) {
                        selectedSeatRestriction.second
                    } else null,
                    selectedSeat = selectedShiftWithSeats.firstOrNull { it.first == shiftId }?.second,
                    onSeatSelected = {
//                        if(selectedShiftIds.)
                        selectedShiftIds.firstOrNull()?.let { shiftId ->
                            onSelectedShiftWithSeat(shiftId, it)
                        }
                    },
                    filter = filter,
                    seatSize = seatSize,
                    seatSpacing = seatSpacing,
                    columns = columns
                )
            }
        }
    }
}


@Composable
fun SingleShiftSeatGrid(
    shiftIds: List<Int>,
    allocations: List<SeatAllocationRM>,
    office: OfficeRM,
    selectedSeat: Int?,
    restrictForSelectedSeat: Int? = null,
    onSeatSelected: (Int) -> Unit,
    filter: SeatFilterOption,
    seatSize: Dp,
    seatSpacing: Dp,
    columns: Int
) {
    val totalSeats = office.totalSeat ?: 0

    val allocatedSeats = remember(allocations, shiftIds) {
        allocations
            .filter { allocation ->
                val seatShifts =
                    allocation.shiftId?.split(",")?.mapNotNull { it.toIntOrNull() } ?: emptyList()
                seatShifts.any { it in shiftIds }
            }
            .map { it.seatNumber }
            .toSet()
    }

    val seats = remember(filter, allocatedSeats, totalSeats, restrictForSelectedSeat) {
        when (filter) {
            SeatFilterOption.ALL -> (1..totalSeats).toList()
            SeatFilterOption.AVAILABLE -> (1..totalSeats).filterNot { allocatedSeats.contains(it) || (restrictForSelectedSeat != null && restrictForSelectedSeat != it) }
            SeatFilterOption.ALLOCATED -> allocatedSeats.toList().sorted()
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        verticalArrangement = Arrangement.spacedBy(seatSpacing),
        horizontalArrangement = Arrangement.spacedBy(seatSpacing),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        seats.forEach { seatNumber ->
            item {
                val state = when {
                    selectedSeat == seatNumber -> SeatVisualState.SELECTED
                    allocatedSeats.contains(seatNumber) -> SeatVisualState.ALLOCATED
                    restrictForSelectedSeat != null && seatNumber != restrictForSelectedSeat -> SeatVisualState.DiSABLED
                    else -> SeatVisualState.AVAILABLE
                }

                SeatBoxWidget(
                    seatNumber = seatNumber,
                    seatState = state,
                    seatSize = seatSize,
                    onClick = {
                        if (state != SeatVisualState.ALLOCATED) onSeatSelected(seatNumber)
                    }
                )
            }
        }
    }
}


@Composable
fun SeatGridWidgetOld(
    modifier: Modifier = Modifier,
    office: OfficeRM,
    allocations: List<SeatAllocationRM> = emptyList<SeatAllocationRM>(),
    selectedShiftIds: List<Int> = emptyList<Int>(),
    selectedSeat: Int? = null,
    onSeatSelected: (Int) -> Unit = {},
    filter: SeatFilterOption = SeatFilterOption.ALL,
    seatSize: Dp = 56.dp,          // Size of each seat box (you can adjust as needed)
    seatSpacing: Dp = 8.dp
) {
    val totalSeats = office.totalSeat ?: 0
    val allocatedSeats = remember(allocations, selectedShiftIds) {
        allocations
            .filter { allocation ->
                val seatShifts = allocation.shiftId?.split(",")
                    ?.mapNotNull { it.toIntOrNull() } ?: emptyList()

                seatShifts.any { it in selectedShiftIds }
            }
            .map { it.seatNumber }
            .toSet()
    }

    val seats = remember(filter, allocatedSeats, totalSeats) {
        when (filter) {
            SeatFilterOption.ALL -> (1..totalSeats).toList()
            SeatFilterOption.AVAILABLE -> (1..totalSeats).filterNot { allocatedSeats.contains(it) }
            SeatFilterOption.ALLOCATED -> allocatedSeats.toList().sorted()
        }
    }

    val windowInfo = LocalWindowInfo.current
    val screenWidthPx = windowInfo.containerSize.width
    val screenWidth = with(LocalDensity.current) { screenWidthPx.toDp() }

    val columns = max(1, (screenWidth / (seatSize + seatSpacing)).toInt())


    LazyVerticalGrid(
        modifier = modifier.padding(8.dp),
        columns = GridCells.Fixed(columns),
        verticalArrangement = Arrangement.spacedBy(seatSpacing),
        horizontalArrangement = Arrangement.spacedBy(seatSpacing),
    ) {
        seats.forEach { seatNumber ->
            item {
                val state = when {
                    selectedSeat == seatNumber -> SeatVisualState.SELECTED
                    allocatedSeats.contains(seatNumber) -> SeatVisualState.ALLOCATED
                    else -> SeatVisualState.AVAILABLE
                }

                SeatBoxWidget(
                    seatNumber = seatNumber,
                    seatState = state,
                    seatSize = seatSize,
                    onClick = { if (state != SeatVisualState.ALLOCATED) onSeatSelected(seatNumber) }
                )
            }
        }
    }
}

@Preview(
    heightDp = 1500
)
@Composable
fun SeatGridWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            SeatGridWidget(
                office = DummyDataOffice.OFFICE
            )

            SeatGridWidget(
                office = DummyDataOffice.OFFICE,
                selectedShiftIds = listOf(204),
                allocations = listOf(DummyDataAllocation.ALLOCATION),
                selectedShiftWithSeats = listOf(Pair(204, 2)),

                )

            SeatGridWidget(
                office = DummyDataOffice.OFFICE,
                selectedShiftIds = listOf(204, 201),
                allocations = listOf(DummyDataAllocation.ALLOCATION),
                selectedShiftWithSeats = listOf(Pair(204, 2)),
                isUnifiedView = false

            )

        }
    }
}