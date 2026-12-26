package com.parikshapro.library.ui.owner.pages.allocations.lockers.edit.forms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.owner.sections.office.inputs.OWOfficeInputField
import com.parikshapro.library.ui.owner.sections.students.inputs.OWStudentInputField
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.lockers.inputs.LockersInputField
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.widgets.buttons.DeleteButtonWidget
import com.parikshapro.library.ui.widgets.buttons.RequestActionButtonsWidget
import com.parikshapro.library.ui.widgets.buttons.SubmitButtonWidget
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField

/**
 * Created by Niraj Agent on 01-09-2026
 */
@Composable
fun OWLockerAllocationFormWidget(
    modifier: Modifier = Modifier,
    formState: MutableState<OWLockerAllocationFormState>,
    office: OfficeRM? = null,
    student: StudentRM? = null,
    allocations: List<LockerAllocationRM> = emptyList(),
    lockerRequests: List<OWLockerRequestRM> = emptyList(),
    isMock: Boolean = false,
    resetLockerSelections: () -> Unit = {},
    onViewRequests: (List<OWLockerRequestRM>) -> Unit = {},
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
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        OWStudentInputField(
            forLocker = true,
            onlyUnallocated = true,
            value = student,
            isMock = isMock,
            initialValueId = formState.value.initialStudentId,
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

        if (office != null && (office.totalLocker ?: 0) > 0) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    "Locker",
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface
                )

                LockersInputField(
                    value = formState.value.getLockerSelections(),
                    totalLockersCount = office.totalLocker ?: 0,
                    allocations = allocations.filter { it.studentId != formState.value.studentId },
                    lockerRequests = lockerRequests,
                    initialValue = formState.value.initialLocker,
                    onValueChange = { formState.value = formState.value.setSelections(it) },
                    resetLockerSelections = resetLockerSelections,
                    onViewRequests = onViewRequests
                )
            }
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
                onValueChange = { formState.value = formState.value.copy(validFrom = it) }
            )
            TdDatePickerField(
                modifier = Modifier.weight(1f),
                label = "Valid Till",
                value = formState.value.validTo,
                onValueChange = { formState.value = formState.value.copy(validTo = it) }
            )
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
                    if (formState.value.canResetLockerToInitial()) {
                        resetLockerSelections()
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
                    if (formState.value.canResetLockerToInitial()) {
                        resetLockerSelections()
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
fun OWLockerAllocationFormWidgetPreview() {
    val state = remember {
        mutableStateOf(OWLockerAllocationFormState())
    }
    ParikshaProLibraryTheme(darkTheme = true) {
        Box(
            modifier = Modifier.fillMaxWidth().background(color = MaterialTheme.colorScheme.surface),
        ) {
            OWLockerAllocationFormWidget(formState = state)
        }
    }
}
