package com.parikshapro.library.ui.pages.allocations.seats.edit.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataSeatAllocation
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.domain.parts.offices.states.rememberOfficeById
import com.parikshapro.library.domain.parts.students.states.rememberStudentById
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.office.inputs.OfficeInputField
import com.parikshapro.library.ui.sections.seats.inputs.ShiftWithSeatInputField
import com.parikshapro.library.ui.sections.seats.inputs.ShiftsInputField
import com.parikshapro.library.ui.sections.students.inputs.StudentInputField
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AddButtonWidget
import com.parikshapro.library.ui.widgets.buttons.DeleteButtonWidget
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField


/**
 * Created by Niraj on 22-07-2025
 */
@Composable
fun SeatAllocationFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<SeatAllocationFormState>,
    shifts: List<ShiftRM> = emptyList(),
    allocations: List<SeatAllocationRM> = emptyList(),
    resetSeatSelections: () -> Unit = {},
//    seats: List<Int> =  emptyList(),
    onStudentRefresh: () -> Unit = {},
    onSeatRefresh: () -> Unit = {},

    onOfficeChanged: (OfficeRM?) -> Unit = { },
    onAddShift: () -> Unit = {},
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {},
    onDelete: () -> Unit = {}
) {
//    val showStudentSelector = remember { mutableStateOf(false) }

    val student by rememberStudentById(formState.value.studentId)
    val office by rememberOfficeById(formState.value.officeId, allowNullable = true)
//    if (showStudentSelector.value) {
//        StudentSelectorModal(
//            student = student,
//            onDone = { selectedStudent ->
//                formState.value = formState.value.copy(studentId = selectedStudent?.id)
//                showStudentSelector.value = false
//            }
//        )
//    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Student Info

        StudentInputField(
            onlyUnallocated = true,
            value = student,
            initialValueId = formState.value.initialStudentId,

            onValueChange = {
                formState.value = formState.value.copy(studentId = it?.id)
            }


        )
//        OutlinedCard(
//            modifier = Modifier.fillMaxWidth(),
//            RoundedCornerShape(16.dp)
//        ) {
//            Row(
//                modifier = Modifier
//                    .padding(12.dp)
//                    .fillMaxWidth(),
//                horizontalArrangement = Arrangement.spacedBy(12.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//
//                if (student != null) {
//                    StudentAvatarWidget(
//                        size = 40.dp,
//                        photoPath = student?.photoPath,
//                        name = student?.getFullName()
//                    )
//                }
//                Column(Modifier.weight(1f)) {
//                    Text(
//                        text = student?.getFirstAndLastName() ?: "Select Student",
//                        style = MaterialTheme.typography.titleMedium
//                    )
//                    student?.let {
//                        Text(it.getContactInfo(), style = MaterialTheme.typography.bodySmall)
//                    }
//                }
//                if (formState.value.initialStudentId == null) {
//                    IconButton(onClick = {
//                        showStudentSelector.value = true
//                    }) {
//                        Icon(
//                            Icons.Default.KeyboardArrowDown,
//                            contentDescription = "Refresh Student"
//                        )
//                    }
//                }
//            }
//        }

        // Office
        OfficeInputField(
            modifier = Modifier.fillMaxWidth(),
            value = office,
            onValueChange = {
                onOfficeChanged(it)

            },

            restrictSelectorIfInitial = formState.value.initialAllocationId != null

        )
        /*        TdOutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = office?.name ?: "",
                    onValueChange = {},
                    enabled = false,
                    label = "Office",
                    readOnly = true
                )*/

        // Shifts Selection



        if(office!=null) {
            ShiftsInputField(
                shifts = shifts,
                allocations = allocations.filter { it -> it.studentId != formState.value.studentId },
                initialValue = formState.value.initialShiftToSeat,
                onAddShift = onAddShift,
                value = formState.value.getShiftsWithSeatSelections(),
                onValueChange = {
                    formState.value = formState.value.setSelections(it)
                },
            )
        }

//        Text(
//            "Shift",
//            style = TdResTextStyles.h6,
//            color = MaterialTheme.colorScheme.onSurface
//        )
//
//        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
//            shifts.forEach { shift ->
//                val selected = formState.value.selectedShiftIds.contains(shift.id)
//                InputChipSelectableWidget(
//                    selected = selected,
////                    leadingIcon = if(selected),
//                    onClick = {
//                        val updated = formState.value.selectedShiftIds.toMutableList()
//                        if (selected) updated.remove(shift.id) else updated.add(shift.id)
//                        formState.value = formState.value.copy(selectedShiftIds = updated)
//                    },
//                    label = shift.getTimeRange()
//                )
//            }
//        }

        if(!shifts.isEmpty()) {

            // Seat
            Text(
                "Seat",
                style = TdResTextStyles.h6,
                color = MaterialTheme.colorScheme.onSurface
            )

            ShiftWithSeatInputField(
                value = formState.value.getShiftsWithSeatSelections(),
                totalSeatsCount = office?.totalSeat ?: 0,
                shifts = shifts,
                allocations = allocations.filter { it -> it.studentId != formState.value.studentId },
                initialValue = formState.value.initialShiftToSeat,
                onValueChange = {
                    formState.value = formState.value.setSelections(it)
                },
                resetSeatSelections = {
                    resetSeatSelections()
                }
            )
        }
//        OutlinedCard(
//            modifier = Modifier.fillMaxWidth(),
//            RoundedCornerShape(16.dp)
//        ) {
//            Row(
//                modifier = Modifier
//                    .padding(12.dp)
//                    .fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween,
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                Row(verticalAlignment = Alignment.CenterVertically) {
//                    formState.value.seatNumber?.let {
//                        SeatBoxWidget(
//                            seatState = SeatVisualState.SELECTED
//                        )
//                    } ?: Text("No seat selected")
//                }
//                IconButton(onClick = onSeatRefresh) {
//                    Icon(Icons.Default.Refresh, contentDescription = "Refresh Seat")
//                }
//            }
//        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            TdDatePickerField(
                modifier = Modifier.weight(1f),
                label = "Valid From",

                value = formState.value.validFrom,
                onValueChange = {
                    formState.value =
                        formState.value.copy(validFrom = it)
                }
            )
            TdDatePickerField(
                modifier = Modifier.weight(1f),
                label = "Valid Till",

                value = formState.value.validTo,
                onValueChange = {
                    formState.value =
                        formState.value.setValidTo(validTo = it)
                }
            )
        }

        if (formState.value.validTo != null) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = formState.value.autoDeallocation ?: false,
                    onCheckedChange = {
                        formState.value =
                            formState.value.toggleAutoDeallocation(it)

                    }
                )
                Text(
                    "Auto Deallocation",
                    style = TdResTextStyles.h5,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        if (formState.value.isDeleteEnabled) {
            DeleteButtonWidget(
                submitLabel = "Delete",
                isDeleteEnabled = formState.value.isDeleteEnabled,
                onDelete = onDelete,
                onCancel = {
                    if (formState.value.canResetShiftSeatToInitial()) {
                        /*formState.value =
                            formState.value.resetSeatSelections()*/
                        resetSeatSelections()
//                        formState.value =
//                            formState.value.setSelections(formState.value.initialShiftToSeat)
                    } else {
                        onCancel()
                    }
                }

            )
        } else {

            SubmitButtonWidget(
                submitLabel = "Save",
                isSubmitEnabled = formState.value.isEnabled,
                onSubmit = onSubmit,
                onCancel = {
                    if (formState.value.canResetShiftSeatToInitial()) {
                        resetSeatSelections()
//                        formState.value =
//                            formState.value.resetSeatSelections()
//                        formState.value =
//                            formState.value.setSelections(formState.value.initialShiftToSeat)
                    } else {
                        onCancel()
                    }
                }

            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SeatAllocationFormWidgetPreview() {
    var state = remember {
        mutableStateOf(DummyDataSeatAllocation.FORM_EDIT)
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface
                ),
        ) {
            SeatAllocationFormWidget(formState = state, shifts = DummyDataShift.SHIFTS)
        }

    }
}