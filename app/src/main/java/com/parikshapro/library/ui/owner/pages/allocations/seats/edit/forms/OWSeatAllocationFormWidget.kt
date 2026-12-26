package com.parikshapro.library.ui.owner.pages.allocations.seats.edit.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.owner.sections.office.inputs.OWOfficeInputField
import com.parikshapro.library.ui.sections.seats.inputs.ShiftWithSeatInputField
import com.parikshapro.library.ui.sections.seats.inputs.ShiftsInputField
import com.parikshapro.library.ui.owner.sections.students.inputs.OWStudentInputField
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.widgets.buttons.DeleteButtonWidget
import com.parikshapro.library.ui.widgets.buttons.RequestActionButtonsWidget
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField

/**
 * Created by Niraj Agent on 28-08-2026
 */
@Composable
fun OWSeatAllocationFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<OWSeatAllocationFormState>,
    office: OfficeRM? = null,
    student: StudentRM? = null,
    shifts: List<ShiftRM> = emptyList(),
    allocations: List<SeatAllocationRM> = emptyList(),
    resetSeatSelections: () -> Unit = {},
    isMock: Boolean = false,
    seatRequests: List<OWSeatRequestRM> = emptyList(),
    onViewRequests: (List<OWSeatRequestRM>) -> Unit = {},
    onAddShift: () -> Unit = {},
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {},
    onDelete: () -> Unit = {},
    showRequestActions: Boolean = false,
    hideFooterActions: Boolean = false,
    requestConfirmLabel: String = "Confirm",
    isRemoveRequest: Boolean = false,
    requestActionsEnabled: Boolean = true,
    onRejectRequest: () -> Unit = {},
    onConfirmRequest: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        OWStudentInputField(
            onlyUnallocated = true,
            value = student,
            initialValueId = formState.value.initialStudentId,
            isMock = isMock,
            onValueChange = {
                formState.value = formState.value.copy(studentId = it?.id)
            }
        )

        OWOfficeInputField(
            modifier = Modifier.fillMaxWidth(),
            value = office,
            isMock = isMock,
            onValueChange = {
                formState.value = formState.value.bindOffice(it)
            },
            restrictSelectorIfInitial = formState.value.initialAllocationId != null
        )

        if (office != null) {
            ShiftsInputField(
                shifts = shifts,
                allocations = allocations.filter { it.studentId != formState.value.studentId },
                initialValue = formState.value.initialShiftToSeat,
                onAddShift = onAddShift,
                value = formState.value.getShiftsWithSeatSelections(),
                onValueChange = {
                    formState.value = formState.value.setSelections(it)
                },
            )
        }

        if (shifts.isNotEmpty()) {
            Text(
                "Seat",
                style = TdResTextStyles.h6,
                color = MaterialTheme.colorScheme.onSurface
            )

            ShiftWithSeatInputField(
                value = formState.value.getShiftsWithSeatSelections(),
                totalSeatsCount = office?.totalSeat ?: 0,
                shifts = shifts,
                allocations = allocations.filter { it.studentId != formState.value.studentId },
                initialValue = formState.value.initialShiftToSeat,
                seatRequests = seatRequests,
                onViewRequests = onViewRequests,
                onValueChange = {
                    formState.value = formState.value.setSelections(it)
                },
                resetSeatSelections = {
                    resetSeatSelections()
                }
            )
        }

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
                    formState.value = formState.value.copy(validFrom = it)
                }
            )
            TdDatePickerField(
                modifier = Modifier.weight(1f),
                label = "Valid Till",
                value = formState.value.validTo,
                onValueChange = {
                    formState.value = formState.value.setValidTo(validTo = it)
                }
            )
        }

        if (formState.value.validTo != null) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = formState.value.autoDeallocation ?: false,
                    onCheckedChange = {
                        formState.value = formState.value.toggleAutoDeallocation(it)
                    }
                )
                Text(
                    "Auto Deallocation",
                    style = TdResTextStyles.h5,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        if (!hideFooterActions && showRequestActions) {
            RequestActionButtonsWidget(
                confirmLabel = requestConfirmLabel,
                confirmColor = if (isRemoveRequest) {
                    TdResColors.StateErrorRed
                } else {
                    TdResColors.ParikshaProPurple
                },
                enabled = requestActionsEnabled,
                onReject = onRejectRequest,
                onConfirm = onConfirmRequest,
            )
        } else if (!hideFooterActions && formState.value.isDeleteEnabled) {
            DeleteButtonWidget(
                submitLabel = "Delete",
                isDeleteEnabled = formState.value.isDeleteEnabled,
                onDelete = onDelete,
                onCancel = {
                    if (formState.value.canResetShiftSeatToInitial()) {
                        resetSeatSelections()
                    } else {
                        onCancel()
                    }
                }
            )
        } else if (!hideFooterActions) {
            SubmitButtonWidget(
                submitLabel = "Save",
                isSubmitEnabled = formState.value.isEnabled,
                onSubmit = onSubmit,
                onCancel = {
                    if (formState.value.canResetShiftSeatToInitial()) {
                        resetSeatSelections()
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
fun OWSeatAllocationFormWidgetPreview() {
    val state = remember {
        mutableStateOf(OWSeatAllocationFormState())
    }
    ParikshaProLibraryTheme(darkTheme = true) {
        Box(modifier = Modifier.fillMaxWidth().background(color = MaterialTheme.colorScheme.surface)) {
            OWSeatAllocationFormWidget(
                formState = state,
                shifts = DummyDataShift.SHIFTS,
                office = null,
                student = null
            )
        }
    }
}
