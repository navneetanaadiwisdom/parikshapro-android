package com.parikshapro.library.ui.student.pages.allocations.seats.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.sections.office.inputs.STOfficeInputField
import com.parikshapro.library.ui.sections.seats.inputs.ShiftWithSeatInputField
import com.parikshapro.library.ui.sections.seats.inputs.ShiftsInputField
import com.parikshapro.library.ui.student.pages.allocations.seats.forms.STSeatAllocationFormState
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField
import timber.log.Timber

/**
 * Created by Niraj Agent on 27-08-2026
 */
@Composable
fun STSeatAllocationFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<STSeatAllocationFormState>,
    shifts: List<ShiftRM> = emptyList(),
    allocations: List<SeatAllocationRM> = emptyList(),
    offices: List<OfficeRM> = emptyList(),
    onOfficeChanged: (OfficeRM?) -> Unit = {},
    resetSeatSelections: () -> Unit = {},
    onCancel: () -> Unit = {},
    onSubmit: () -> Unit = {}
) {
    val selectedOffice = offices.find { it.id == formState.value.officeId }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Office Selection
        STOfficeInputField(
            tenantId = formState.value.tenantId,
            modifier = Modifier.fillMaxWidth(),
            value = selectedOffice,
            onValueChange = onOfficeChanged
        )
        
        // Shifts Selection
        if (shifts.isNotEmpty()) {
            val currentValue = formState.value.getShiftsWithSeatSelections()
            val initialVal = formState.value.initialShiftToSeat
            val filteredAllocations = allocations.filter { it.studentId != formState.value.studentId }

            Timber.d("STSeatAllocationFormWidget: ShiftsInputField inputs:")
            Timber.d("  value: $currentValue")
            Timber.d("  initialValue: $initialVal")

            ShiftsInputField(
                shifts = shifts,
                allocations = filteredAllocations,
                initialValue = initialVal,
                value = currentValue,
                onValueChange = {
                    formState.value = formState.value.setSelections(it)
                }
            )
        }

        if (shifts.isNotEmpty()) {
            Text(
                "Seat",
                style = TdResTextStyles.h6,
                color = MaterialTheme.colorScheme.onSurface
            )

            val currentValue = formState.value.getShiftsWithSeatSelections()
            val totalSeats = selectedOffice?.totalSeat ?: 0
            val filteredAllocations = allocations.filter { it.studentId != formState.value.studentId }
            val initialVal = formState.value.initialShiftToSeat

            Timber.d("STSeatAllocationFormWidget: ShiftWithSeatInputField inputs:")
            Timber.d("  value: $currentValue")
            Timber.d("  totalSeatsCount: $totalSeats")
            Timber.d("  shifts: ${shifts.map { it.id }}")
            Timber.d("  allocations count: ${filteredAllocations.size}")
            Timber.d("  initialValue: $initialVal")

            ShiftWithSeatInputField(
                value = currentValue,
                totalSeatsCount = totalSeats,
                shifts = shifts,
                allocations = filteredAllocations,
                initialValue = initialVal,
                onValueChange = {
                    formState.value = formState.value.setSelections(it)
                },
                resetSeatSelections = resetSeatSelections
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
                    formState.value = formState.value.copy(validTo = it)
                }
            )
        }

        if (formState.value.validTo != null) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = formState.value.autoDeallocation ?: false,
                    onCheckedChange = {
                        formState.value = formState.value.copy(autoDeallocation = it)
                    }
                )
                Text(
                    "Auto Deallocation",
                    style = TdResTextStyles.h5,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        SubmitButtonWidget(
            submitLabel = "Save",
            isSubmitEnabled = formState.value.isEnabled,
            onSubmit = onSubmit,
            onCancel = onCancel
        )
    }
}
