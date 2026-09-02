package com.parikshapro.library.ui.sections.lockers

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
import com.parikshapro.library.data.dummy.DummyDataLockerAllocation
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.domain.parts.shifts.states.rememberShiftById
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.students.OWLockerRequestRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.lockers.box.LockerBoxWidget
import com.parikshapro.library.ui.sections.lockers.box.LockerVisualState
import com.parikshapro.library.ui.sections.lockers.filters.LockerFilterOption
import com.parikshapro.library.ui.sections.lockers.box.LockerBoxWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber
import kotlin.collections.forEach
import kotlin.math.max


/**
 * Created by Niraj on 27-08-2025
 */
@Composable
fun LockerGridWidget(
    modifier: Modifier = Modifier,
    totalLockersCount: Int,
    allocations: List<LockerAllocationRM> = emptyList(),
    lockerRequests: List<OWLockerRequestRM> = emptyList(),
    onlyClick: Boolean = false,
    selectedLocker: Int? = null,
    alertLockers: Set<Int> = emptySet(),
    onSelectedLocker: (Int?) -> Unit = { },
    filter: LockerFilterOption = LockerFilterOption.ALL,
    lockerSize: Dp = 56.dp,
    lockerSpacing: Dp = 8.dp,
    onLockerAlert: (Int) -> Unit = {}
) {
    Column(modifier) {
        SingleLockerGrid(
            selectedLocker = selectedLocker,
            allocations = allocations,
            lockerRequests = lockerRequests,
            totalLockersCount = totalLockersCount,
            //                onLockerSelected = {
            //                    onSelectedShiftWithLocker(availableShifts.map { shift -> Pair(shift.id, it) })
            //                },
            onLockerToggled = if (onlyClick) null else { it, isSelected ->

                if (isSelected) {
                    onSelectedLocker(it)
                } else {
                    onSelectedLocker(null)
                }

            },
            onLockerClicked = {
                onSelectedLocker(it)
            },
            filter = filter,
            lockerSize = lockerSize,
            lockerSpacing = lockerSpacing,
            alertLockers = alertLockers,
            onLockerAlert = onLockerAlert
        )


    }
}


@Composable
fun SingleLockerGrid(
    allocations: List<LockerAllocationRM>,
    lockerRequests: List<OWLockerRequestRM> = emptyList(),
    totalLockersCount: Int,
    selectedLocker: Int?,
    restrictForSelectedLocker: Int? = null,
    filter: LockerFilterOption,
    lockerSize: Dp = 56.dp,
    lockerSpacing: Dp = 8.dp,
    alertLockers: Set<Int> = emptySet(),
    onLockerClicked: (Int) -> Unit = {},
    onLockerToggled: ((locker: Int, isSelected: Boolean) -> Unit)? = null,
    onLockerAlert: (Int) -> Unit = {}
) {
    val allocatedLockers = remember(allocations) {
        allocations
            .map { it.lockerNumber }
            .toSet()
    }




    val alertLockers = remember(lockerRequests) {
        (
                lockerRequests

                    .mapNotNull { it.requestedLockerNumber } +

                        lockerRequests

                            .mapNotNull { it.currentLockerNumber }
                ).toSet()
    }

    val lockers = remember(filter, allocatedLockers, totalLockersCount, restrictForSelectedLocker) {
        when (filter) {
            LockerFilterOption.ALL -> (1..totalLockersCount).toList()
            LockerFilterOption.AVAILABLE -> (1..totalLockersCount).filterNot {
                allocatedLockers.contains(
                    it
                ) || (restrictForSelectedLocker != null && restrictForSelectedLocker != it)
            }

            LockerFilterOption.ALLOCATED -> allocatedLockers.toList().sorted()
        }
    }
    NonLazyLockerGrid(
        lockers,
        allocatedLockers,
        alertLockers,
        selectedLocker,
        restrictForSelectedLocker,
        lockerSize,
        lockerSpacing,
        alertLockers,
        onLockerClicked = onLockerClicked,
        onLockerToggled = onLockerToggled,
        onLockerAlert = onLockerAlert
    )
}


@Composable
fun NonLazyLockerGrid(
    lockers: List<Int>,
    allocatedLockers: Set<Int>,
    requestedLockers: Set<Int>,
    selectedLocker: Int?,
    restrictForSelectedLocker: Int? = null,

    lockerSize: Dp = 56.dp,
    lockerSpacing: Dp = 8.dp,
    alertLockers: Set<Int> = emptySet(),
    onLockerClicked: (Int) -> Unit = {},
    onLockerToggled: ((locker: Int, isSelected: Boolean) -> Unit)? = null,
    onLockerAlert: (Int) -> Unit = {}
) {
    var containerWidthDp by remember { mutableStateOf(0.dp) }

    val density = LocalDensity.current
    val columns = if (containerWidthDp > 0.dp) {
        max(1, ((containerWidthDp + lockerSpacing).div(lockerSize + lockerSpacing)).toInt())
    } else 0

    val actualLockerSize =
        if (columns > 0) {

            containerWidthDp.minus(lockerSpacing.times(columns - 1)).div(columns)


        } else lockerSize;


    val rows = if (columns > 0) lockers.chunked(columns) else emptyList()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .onGloballyPositioned { coordinates ->
                val widthPx = coordinates.size.width
                containerWidthDp = with(density) { widthPx.toDp() }
            },
        verticalArrangement = Arrangement.spacedBy(lockerSpacing),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        rows.forEach { rowLockers ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(lockerSpacing)
            ) {
                rowLockers.forEach { lockerNumber ->
                    val state = when {
                        selectedLocker == lockerNumber -> LockerVisualState.SELECTED
                        allocatedLockers.contains(lockerNumber) -> LockerVisualState.ALLOCATED
                        restrictForSelectedLocker != null && lockerNumber != restrictForSelectedLocker -> LockerVisualState.DiSABLED
                        else -> LockerVisualState.AVAILABLE
                    }

                    LockerBoxWidget(
                        lockerNumber = lockerNumber,
                        lockerState = state,
                        enabled = state != LockerVisualState.ALLOCATED || onLockerToggled == null,
                        lockerSize = actualLockerSize,
                        hasAlert = alertLockers.contains(lockerNumber),
                        onClick = {

                            Timber.d("LockerBoxWidget onClick: ${lockerNumber}")
                            if (onLockerToggled != null) {
                                Timber.d("LockerBoxWidget onClick 1: ")

                                if (state != LockerVisualState.ALLOCATED && state != LockerVisualState.DiSABLED) {
                                    onLockerToggled.invoke(
                                        lockerNumber,
                                        selectedLocker != lockerNumber
                                    )
                                }
                            } else {
                                Timber.d("LockerBoxWidget onClick 2: ")
                                onLockerClicked.invoke(lockerNumber)
                            }
                        },
                        onAlert = {
                            onLockerAlert.invoke(lockerNumber)
                        }
                    )
                }
            }
        }

    }
}


@Preview(
    heightDp = 1200
)
@Composable
fun LockerGridWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp32)) {
            LockerGridWidget(
                totalLockersCount = 20
            )

            LockerGridWidget(
                totalLockersCount = 20,
                allocations = listOf(DummyDataLockerAllocation.ALLOCATION),
                selectedLocker = 2,

                )

            LockerGridWidget(
                totalLockersCount = 20,

                allocations = listOf(DummyDataLockerAllocation.ALLOCATION),
                selectedLocker = 2,


                )
            LockerGridWidget(
                totalLockersCount = 20,

                allocations = DummyDataLockerAllocation.ALLOCATIONS,
                selectedLocker = 6,

                )

        }
    }
}