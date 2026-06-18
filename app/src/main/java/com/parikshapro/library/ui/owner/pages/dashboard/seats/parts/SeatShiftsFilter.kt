package com.parikshapro.library.ui.owner.pages.dashboard.seats.parts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.chips.InputChipSelectableWidget


/**
 * Created by Niraj on 01-08-2025
 */
@Composable
fun SeatShiftsFilter(
    modifier: Modifier = Modifier,
    shifts: List<ShiftRM> = emptyList(),
//    initialValue: List<ShiftRM> = emptyList(),
    value: List<ShiftRM> = emptyList(),
    onValueChange: (List<ShiftRM>) -> Unit = { },
    colorPrimary: Color =MaterialTheme.colorScheme.secondary
) {

    Column(
        modifier,
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
    ) {

        if (shifts.isNotEmpty()) {


            Text(
                "Shift",
                style = TdResTextStyles.h6,
                color = MaterialTheme.colorScheme.onSurface
            )

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                shifts.forEach { shift ->
                    val selected = value.any({ it.id == shift.id })
//                val disabled = allocations.any({ it.getShiftIds().contains(shift.id) &&  value.any { it1->it.seatNumber == it1.second }})
//                val selected = formState.value.selectedShiftIds.contains(shift.id)
                    InputChipSelectableWidget(
                        selected = selected,
//                    enabled = !disabled,
                        colorPrimary = colorPrimary,

                        disableLabel = " Booked",
//                    leadingIcon = if(selected),
                        onClick = {


                            if (selected) {
                                onValueChange(
                                    value
                                        .filter { it1 -> it1.id != shift.id })
//                            Timber.d("onSeatToggled: ${it} ${isSelected} ${shift.id}")
                            } else {

                                onValueChange(
                                    value + shift
                                )


                            }


//                        val updated = formState.value.selectedShiftIds.toMutableList()
//                        if (selected) updated.remove(shift.id) else updated.add(shift.id)
//                        formState.value = formState.value.copy(selectedShiftIds = updated)
                        },
                        label = shift.getTimeRange()
                    )
                }
            }
        }
    }
}

@Preview()
@Composable
fun SeatShiftsFilterPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            SeatShiftsFilter()
            SeatShiftsFilter(
                shifts = DummyDataShift.SHIFTS,

                value = DummyDataShift.SHIFTS
            )
            SeatShiftsFilter(
                shifts = DummyDataShift.SHIFTS,

                value = DummyDataShift.SHIFTS.filter { it.id == 204 }
            )

        }
    }
}