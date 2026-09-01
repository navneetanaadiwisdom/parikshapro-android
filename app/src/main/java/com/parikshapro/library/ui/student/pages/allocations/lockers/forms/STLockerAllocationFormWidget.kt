package com.parikshapro.library.ui.student.pages.allocations.lockers.forms

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.sections.office.inputs.STOfficeInputField
import com.parikshapro.library.ui.sections.lockers.inputs.LockersInputField
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField
import timber.log.Timber

/**
 * Created by Niraj Agent on 01-09-2026
 */
@Composable
fun STLockerAllocationFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<STLockerAllocationFormState>,
    allocations: List<LockerAllocationRM> = emptyList(),
    offices: List<OfficeRM> = emptyList(),
    onOfficeChanged: (OfficeRM?) -> Unit = {},
    resetLockerSelections: () -> Unit = {},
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
        
        Text(
            "Locker",
            style = TdResTextStyles.h6,
            color = MaterialTheme.colorScheme.onSurface
        )

        val currentValue = formState.value.lockerNumber
        val totalLockers = selectedOffice?.totalLocker ?: 0
        val filteredAllocations = allocations.filter { it.studentId != formState.value.studentId }
        val initialVal = formState.value.initialLockerNumber

        Timber.d("STLockerAllocationFormWidget: LockersInputField inputs:")
        Timber.d("  value: $currentValue")
        Timber.d("  totalLockersCount: $totalLockers")
        Timber.d("  allocations count: ${filteredAllocations.size}")
        Timber.d("  initialValue: $initialVal")

        LockersInputField(
            value = currentValue,
            totalLockersCount = totalLockers,
            allocations = filteredAllocations,
            initialValue = initialVal,
            onValueChange = {
                formState.value = formState.value.setLockerSelection(it)
            },
            resetLockerSelections = resetLockerSelections
        )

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

        SubmitButtonWidget(
            submitLabel = "Save",
            isSubmitEnabled = formState.value.isEnabled,
            onSubmit = onSubmit,
            onCancel = onCancel
        )
    }
}
