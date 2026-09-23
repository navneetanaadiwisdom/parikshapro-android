package com.parikshapro.library.ui.sections.seats.inputs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedCard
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
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.ui.owner.sections.seats.inputs.OWSeatRequestConflictAlert
import com.parikshapro.library.ui.owner.sections.seats.inputs.rememberShiftWithSeatAlertController
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.seats.SeatsSelectorWidget
import com.parikshapro.library.ui.sections.seats.box.SeatBoxWidget
import com.parikshapro.library.ui.sections.seats.box.SeatVisualState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.CloseButtonWidget

/**
 * Created by Niraj Agent on 23-07-2025
 */
@Composable
fun ShiftWithSeatInputField(
    shifts: List<ShiftRM> = emptyList(),
    allocations: List<SeatAllocationRM> = emptyList(),
    value: List<Pair<Int, Int>> = emptyList(),
    initialValue: List<Pair<Int, Int>> = emptyList(),
    totalSeatsCount: Int = 0,
    onValueChange: (List<Pair<Int, Int>>) -> Unit = { },
    resetSeatSelections: () -> Unit = {},
    seatRequests: List<OWSeatRequestRM> = emptyList(),
    onViewRequests: (List<OWSeatRequestRM>) -> Unit = {}
) {
    // Derived initial state (expanded if both lists are empty)
    val shouldStartExpanded = remember(initialValue, value) {
        initialValue.isEmpty() && value.isEmpty()
    }

    var expandedState by remember(shouldStartExpanded) { mutableStateOf(false) }

    val alertController = rememberShiftWithSeatAlertController()

    if (alertController.showConflictAlert) {
        OWSeatRequestConflictAlert(
            conflictCount = alertController.conflictCount,
            onView = {
                alertController.onView(onViewRequests)
            },
            onIgnore = {
                alertController.onIgnore()
            },
            onDismiss = { alertController.dismiss() }
        )
    }

    val onSelectedShiftWithSeatIntercept: (List<Pair<Int, Int>>) -> Unit = { selected ->
        alertController.checkConflicts(
            selected = selected,
            seatRequests = seatRequests,
            onNoConflict = onValueChange,
            onIgnore = onValueChange
        )
    }

    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expandedState = !expandedState },
        shape = RoundedCornerShape(16.dp)
    ) {
        if (expandedState && totalSeatsCount > 0) {
            SeatsSelectorWidget(
                modifier = Modifier.fillMaxWidth(),
                totalSeatsCount = totalSeatsCount, 
                selectedShiftWithSeats = value,
                onSelectedShiftWithSeat = onSelectedShiftWithSeatIntercept,
                availableShifts = shifts,
                allocations = allocations,
                seatRequests = seatRequests,
                showFilter = false,
                leadingHeader = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CloseButtonWidget(
                            onClick = {
                                expandedState = !expandedState
                            }
                        )
                        Text("Select Seat")
                    }
                }
            )
        } else {
            Row(
                modifier = Modifier
                    .padding(12.dp)
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (value.isNotEmpty()) {
                        SeatBoxWidget(
                            seatState = SeatVisualState.SELECTED,
                            seatNumber = value.firstOrNull()?.second ?: 0,
                        )
                    } else {
                        Text("Click to select seat")
                    }
                }

                if (value.toSet() != initialValue.toSet()) {
                    IconButton(onClick = {
                        resetSeatSelections()
                    }) {
                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = "Refresh Seat"
                        )
                    }
                }
            }
        }
    }
}

@Preview()
@Composable
fun ShiftWithSeatInputFieldPreview() {
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,
        dynamicColor = false,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            ShiftWithSeatInputField(totalSeatsCount = 20)
            ShiftWithSeatInputField(
                totalSeatsCount = 20,
                value = listOf(Pair(204, 12))
            )
            ShiftWithSeatInputField(
                totalSeatsCount = 20,
                initialValue = listOf(Pair(204, 12))
            )
            ShiftWithSeatInputField(
                totalSeatsCount = 20,
                value = listOf(Pair(204, 12)),
                initialValue = listOf(Pair(204, 12))
            )
        }
    }
}
