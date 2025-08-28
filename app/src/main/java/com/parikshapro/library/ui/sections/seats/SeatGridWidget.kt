package com.parikshapro.library.ui.sections.seats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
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
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataSeatAllocation
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.domain.parts.shifts.states.rememberShiftById
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.seats.box.SeatBoxWidget
import com.parikshapro.library.ui.sections.seats.box.SeatVisualState
import com.parikshapro.library.ui.sections.seats.filters.SeatFilterOption
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber
import kotlin.math.max

/**
 * Created by Niraj on 19-07-2025
 */


@Composable
fun SeatGridWidget(
    modifier: Modifier = Modifier,
    totalSeatsCount: Int,
    allocations: List<SeatAllocationRM> = emptyList(),
//    availableShiftIds: List<Int> = emptyList(),
    availableShifts: List<ShiftRM> = emptyList(),
//    selectedSeat: Int? = null,
    onlyClick: Boolean = false,
    selectedShiftWithSeats: List<Pair<Int, Int>> = emptyList(),
    onSelectedShiftWithSeat: (List<Pair<Int, Int>>) -> Unit = { },
    filter: SeatFilterOption = SeatFilterOption.ALL,
    isUnifiedView: Boolean = true, // new param
    seatSize: Dp = 56.dp,
    seatSpacing: Dp = 8.dp
) {
//
    var selectedSeatRestriction = remember(selectedShiftWithSeats) {
        selectedShiftWithSeats.firstOrNull()

    }



    Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        when {
            availableShifts.isEmpty() -> {

            }
            isUnifiedView || availableShifts.size <= 1 -> {
                SingleShiftSeatGrid(
    //            modifier = modifier,
                    shiftIds = availableShifts.map { it.id },
                    allocations = allocations,
                    totalSeatsCount = totalSeatsCount,
                    selectedSeat = selectedShiftWithSeats.map { it.second }.toSet().toList()
                        .firstOrNull(),
    //                onSeatSelected = {
    //                    onSelectedShiftWithSeat(availableShifts.map { shift -> Pair(shift.id, it) })
    //                },
                    onSeatToggled = if(onlyClick) null else { it, isSelected ->

                        if (isSelected) {
                            onSelectedShiftWithSeat(availableShifts.map { shift -> Pair(shift.id, it) })
                        } else {
                            onSelectedShiftWithSeat(emptyList())
                        }

                    },
                    onSeatClicked = {
                        onSelectedShiftWithSeat(availableShifts.map { shift -> Pair(shift.id, it) })
                    },
                    filter = filter,
                    seatSize = seatSize,
                    seatSpacing = seatSpacing,
                )

            }
            else -> {
                availableShifts.forEach { shift ->

                    Column {
                        SingleShiftHeader(
                            modifier = Modifier.padding(bottom = 8.dp),
                            shift,
                            shiftId = shift.id
                        )

                        SingleShiftSeatGrid(
                            shiftIds = listOf(shift.id),
                            allocations = allocations,
                            totalSeatsCount = totalSeatsCount,
                            restrictForSelectedSeat = if (selectedSeatRestriction != null && selectedSeatRestriction.first != shift.id) {
                                selectedSeatRestriction.second
                            } else null,
                            selectedSeat = selectedShiftWithSeats.firstOrNull { it.first == shift.id }?.second,
                            //                    onSeatSelected = { it ->
                            //
                            //                        onSelectedShiftWithSeat(
                            //                            selectedShiftWithSeats
                            //                                .filter { it1 -> it1.second == it } + (shift.id to it))
                            //
                            //                    },
                            onSeatToggled = if (onlyClick) null else { it, isSelected ->

                                if (isSelected) {

                                    Timber.d("onSeatToggled: ${it} ${isSelected} ${shift.id}")
                                    onSelectedShiftWithSeat(
                                        selectedShiftWithSeats
                                            .filter { it1 -> (it1.first != shift.id && it1.second == it) } + (shift.id to it))
                                } else {

                                    onSelectedShiftWithSeat(
                                        selectedShiftWithSeats
                                            .filter { it1 -> it1.first != shift.id })
                                }

                            },

                            onSeatClicked = {
                                onSelectedShiftWithSeat(listOf(Pair(shift.id, it)))
                            },
                            filter = filter,
                            seatSize = seatSize,
                            seatSpacing = seatSpacing,
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun SingleShiftHeader(
    modifier: Modifier = Modifier,
    initialShift: ShiftRM? = null,
    shiftId: Int
) {
    var shift by rememberShiftById(shiftId, initialShift = initialShift)


    Text(
        text = "Shift : ${shift?.getDetailLine() ?: ""}",
        modifier = modifier.padding(start = 8.dp, top = 12.dp),
        style = TdResTextStyles.h6,
        color = MaterialTheme.colorScheme.onSurface
    )

}


@Composable
fun SingleShiftSeatGrid(
    shiftIds: List<Int>,
    allocations: List<SeatAllocationRM>,
    totalSeatsCount: Int,
    selectedSeat: Int?,
    restrictForSelectedSeat: Int? = null,
    onSeatClicked: (Int) -> Unit = {},
    onSeatToggled: ((seat: Int, isSelected: Boolean) -> Unit)? = null,
    filter: SeatFilterOption,
    seatSize: Dp,
    seatSpacing: Dp,
) {
//    val totalSeats = office.totalSeat ?: 0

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


    val seats = remember(filter, allocatedSeats, totalSeatsCount, restrictForSelectedSeat) {
        when (filter) {
            SeatFilterOption.ALL -> (1..totalSeatsCount).toList()
            SeatFilterOption.AVAILABLE -> (1..totalSeatsCount).filterNot {
                allocatedSeats.contains(
                    it
                ) || (restrictForSelectedSeat != null && restrictForSelectedSeat != it)
            }

            SeatFilterOption.ALLOCATED -> allocatedSeats.toList().sorted()
        }
    }
    NonLazySeatGrid(
        seats,
        allocatedSeats,
        selectedSeat,
        restrictForSelectedSeat,
        seatSize,
        seatSpacing,
//        onSeatSelected,
        onSeatClicked,
        onSeatToggled = onSeatToggled

    )

}


@Composable
fun NonLazySeatGrid(
    seats: List<Int>,
    allocatedSeats: Set<Int>,
    selectedSeat: Int?,
    restrictForSelectedSeat: Int? = null,
    seatSize: Dp,
    seatSpacing: Dp,
    onSeatClicked: (Int) -> Unit = {},
    onSeatToggled: ((seat: Int, isSelected: Boolean) -> Unit)? = null
) {
    var containerWidthDp by remember { mutableStateOf(0.dp) }

    val density = LocalDensity.current
    val columns = if (containerWidthDp > 0.dp) {
        max(1, ((containerWidthDp + seatSpacing).div(seatSize + seatSpacing)).toInt())
    } else 0

    val actualSeatSize =
        if (columns > 0) {

            containerWidthDp.minus(seatSpacing.times(columns - 1)).div(columns)


        } else seatSize;


    val rows = if (columns > 0) seats.chunked(columns) else emptyList()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .onGloballyPositioned { coordinates ->
                val widthPx = coordinates.size.width
                containerWidthDp = with(density) { widthPx.toDp() }
            },
        verticalArrangement = Arrangement.spacedBy(seatSpacing),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        rows.forEach { rowSeats ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(seatSpacing)
            ) {
                rowSeats.forEach { seatNumber ->
                    val state = when {
                        selectedSeat == seatNumber -> SeatVisualState.SELECTED
                        allocatedSeats.contains(seatNumber) -> SeatVisualState.ALLOCATED
                        restrictForSelectedSeat != null && seatNumber != restrictForSelectedSeat -> SeatVisualState.DiSABLED
                        else -> SeatVisualState.AVAILABLE
                    }

                    SeatBoxWidget(
                        seatNumber = seatNumber,
                        seatState = state,
                        enabled = state != SeatVisualState.ALLOCATED || onSeatToggled==null,
                        seatSize = actualSeatSize,
                        onClick = {

                            Timber.d("SeatBoxWidget onClick: ${seatNumber}")
                            if(onSeatToggled!=null) {
                                Timber.d("SeatBoxWidget onClick 1: ")

                                if (state != SeatVisualState.ALLOCATED && state != SeatVisualState.DiSABLED) {
                                    onSeatToggled.invoke(
                                        seatNumber,
                                        selectedSeat != seatNumber
                                    )
                                }
                            }else {
                                Timber.d("SeatBoxWidget onClick 2: ")
                                onSeatClicked.invoke(seatNumber)
                            }
                        }
                    )
                }
            }
        }

    }
}


@Composable
fun SingleShiftSeatGridOld(
    shiftIds: List<Int>,
    allocations: List<SeatAllocationRM>,
    totalSeatsCount: Int,
    selectedSeat: Int?,
    restrictForSelectedSeat: Int? = null,
    onSeatSelected: (Int) -> Unit,
    filter: SeatFilterOption,
    seatSize: Dp,
    seatSpacing: Dp,
    columns: Int
) {
//    val totalSeats = office.totalSeat ?: 0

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

    val seats = remember(filter, allocatedSeats, totalSeatsCount, restrictForSelectedSeat) {
        when (filter) {
            SeatFilterOption.ALL -> (1..totalSeatsCount).toList()
            SeatFilterOption.AVAILABLE -> (1..totalSeatsCount).filterNot {
                allocatedSeats.contains(
                    it
                ) || (restrictForSelectedSeat != null && restrictForSelectedSeat != it)
            }

            SeatFilterOption.ALLOCATED -> allocatedSeats.toList().sorted()
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        verticalArrangement = Arrangement.spacedBy(seatSpacing),
        horizontalArrangement = Arrangement.spacedBy(seatSpacing),
        userScrollEnabled = false,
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


@Preview(
    heightDp = 1800
)
@Composable
fun SeatGridWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp32)) {
            SeatGridWidget(
                totalSeatsCount = 20
            )

            SeatGridWidget(
                totalSeatsCount = 20,
                availableShifts = DummyDataShift.SHIFTS.subList(0, 1),
                allocations = listOf(DummyDataSeatAllocation.ALLOCATION),
                selectedShiftWithSeats = listOf(Pair(204, 2)),

                )

            SeatGridWidget(
                totalSeatsCount = 20,
                availableShifts = DummyDataShift.SHIFTS,
                allocations = listOf(DummyDataSeatAllocation.ALLOCATION),
                selectedShiftWithSeats = listOf(Pair(204, 2)),
                isUnifiedView = false

            )
            SeatGridWidget(
                totalSeatsCount = 20,
                availableShifts = DummyDataShift.SHIFTS,
                allocations = listOf(DummyDataSeatAllocation.ALLOCATION),
                selectedShiftWithSeats = listOf(Pair(204, 2), Pair(205, 2)),
                isUnifiedView = false

            )

        }
    }
}