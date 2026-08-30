package com.parikshapro.library.ui.sections.seats.inputs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import com.parikshapro.library.ui.widgets.chips.InputChipSelectableWidget
import timber.log.Timber
import kotlin.collections.plus


/**
 * Created by Niraj on 26-07-2025
 */
@Composable
fun ShiftsInputField(
    shifts: List<ShiftRM> = emptyList(),
    allocations: List<SeatAllocationRM> = emptyList(),

    initialValue: List<Pair<Int, Int>> = emptyList(),
    onAddShift: () -> Unit = {},

    value: List<Pair<Int, Int>> = emptyList(),
    onValueChange: (List<Pair<Int, Int>>) -> Unit = { },
) {

    Timber.d("#allocation ShiftsInputField shifts ${shifts}")
    Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp8)) {
        Text(
            "Shift",
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface
        )


        if(shifts.isEmpty()) {

            AddButtonWidget(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp, bottom = 2.dp),
                label = "Add Shift",
                color = MaterialTheme.colorScheme.primary,
                onClick = onAddShift
            )
        }else {

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                shifts.forEach { shift ->

                    val selected = value.any({ it.first == shift.id })


                    val disabled = allocations.any({allocation ->
                        allocation.getShiftIds()
                            .contains(shift.id) && value.any { it1 -> allocation.seatNumber == it1.second }
                    })
//                val selected = formState.value.selectedShiftIds.contains(shift.id)
                    InputChipSelectableWidget(
                        selected = selected,
                        enabled = !disabled,

                        disableLabel = " Booked",
//                    leadingIcon = if(selected),
                        onClick = {


                            if (selected) {
                                onValueChange(
                                    value
                                        .filter { it1 -> it1.first != shift.id })
//                            Timber.d("onSeatToggled: ${it} ${isSelected} ${shift.id}")
                            } else {

                                val foundAny = value.firstOrNull()

                                if (foundAny != null) {
                                    onValueChange(
                                        value
                                            .filter { it1 -> (it1.first != shift.id && it1.second == foundAny.second) } + (shift.id to foundAny.second))

                                }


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
fun ShiftsInputFieldPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            ShiftsInputField()
            ShiftsInputField(
                shifts = DummyDataShift.SHIFTS,

                value = listOf(Pair(204, 12))
            )
            ShiftsInputField(
                shifts = DummyDataShift.SHIFTS,

                initialValue = listOf(Pair(204, 12))
            )
            ShiftsInputField(

                shifts = DummyDataShift.SHIFTS,
                value = listOf(Pair(204, 12)),

                initialValue = listOf(Pair(204, 12))
            )
        }
    }
}