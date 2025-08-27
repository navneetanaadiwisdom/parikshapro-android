package com.parikshapro.library.ui.sections.lockers.inputs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.chips.InputChipSelectableWidget
import kotlin.collections.forEach


/**
 * Created by Niraj on 27-08-2025
 */
@Composable
fun LockersInputField(
    shifts: List<ShiftRM> = emptyList(),
    allocations: List<LockerAllocationRM> = emptyList(),
    initialValue: List<Pair<Int, Int>> = emptyList(),
    value: List<Pair<Int, Int>> = emptyList(),
    onValueChange: (List<Pair<Int, Int>>) -> Unit = { },
) {

    Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp8)) {
        Text(
            "Shift",
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface
        )

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            shifts.forEach { shift ->
                val selected = value.any({ it.first == shift.id })
                val disabled = false// allocations.any({ it.getShiftIds().contains(shift.id) &&  value.any { it1->it.seatNumber == it1.second }})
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

@Preview()
@Composable
fun LockersInputFieldPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            LockersInputField()
            LockersInputField(
                shifts = DummyDataShift.SHIFTS,

                value = listOf(Pair(204, 12))
            )
            LockersInputField(
                shifts = DummyDataShift.SHIFTS,

                initialValue = listOf(Pair(204, 12))
            )
            LockersInputField(

                shifts = DummyDataShift.SHIFTS,
                value = listOf(Pair(204, 12)),

                initialValue = listOf(Pair(204, 12))
            )
        }
    }
}