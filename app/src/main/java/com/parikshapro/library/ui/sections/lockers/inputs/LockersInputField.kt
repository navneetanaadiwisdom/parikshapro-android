package com.parikshapro.library.ui.sections.lockers.inputs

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
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.ui.owner.sections.lockers.inputs.OWLockerRequestConflictAlert
import com.parikshapro.library.ui.owner.sections.lockers.inputs.rememberLockerAlertController
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.sections.lockers.box.LockerBoxWidget
import com.parikshapro.library.ui.sections.lockers.box.LockerVisualState
import com.parikshapro.library.ui.sections.lockers.selector.LockersSelectorWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.CloseButtonWidget


/**
 * Created by Niraj on 27-08-2025
 */
@Composable
fun LockersInputField(
    modifier: Modifier = Modifier,
    allocations: List<LockerAllocationRM> = emptyList(),
    lockerRequests: List<OWLockerRequestRM> = emptyList(),
    value: Int? = null,
    initialValue: Int? = null,
    totalLockersCount: Int = 0,
    onValueChange: (Int?) -> Unit = { },
    resetLockerSelections: () -> Unit = {},
    onViewRequests: (List<OWLockerRequestRM>) -> Unit = {}
) {
    // Derived initial state (expanded if both lists are empty)
    val shouldStartExpanded = remember(initialValue, value) {
        initialValue == null && value == null
    }

    var expandedState by remember(shouldStartExpanded) { mutableStateOf(false) }

    val alertController = rememberLockerAlertController()

    if (alertController.showConflictAlert) {
        OWLockerRequestConflictAlert(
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

    val onSelectedLockerIntercept: (Int?) -> Unit = { selected ->
        alertController.checkConflicts(
            selected = selected,
            lockerRequests = lockerRequests,
            onNoConflict = onValueChange,
            onIgnore = onValueChange
        )
    }

    OutlinedCard(
        modifier = modifier
            .fillMaxWidth()
            .clickable { expandedState = !expandedState },
        shape = RoundedCornerShape(16.dp)
    ) {
        if (expandedState && totalLockersCount > 0) {
            LockersSelectorWidget(
                modifier = Modifier.fillMaxWidth(),
                totalLockersCount = totalLockersCount,
                selectedLocker = value,
                onSelectedLocker = onSelectedLockerIntercept,
                allocations = allocations,
                lockerRequests = lockerRequests,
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
                        Text("Select Locker")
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

                    if (value != null) {


                        LockerBoxWidget(
                            lockerState = LockerVisualState.SELECTED,
                            lockerNumber = value
                        )
                    } else {
                        Text("Click to select seat")
                    }
                }

                if (value != initialValue) {
                    IconButton(onClick = {

                        resetLockerSelections()
//                        onValueChange.invoke(initialValue)

                    }) {
//                Box(Modifier.size(40.dp)) {
                        Icon(
                            Icons.Default.Refresh,
//                        modifier = Modifier.align(alignment = Alignment.Center),
                            contentDescription = "Refresh Locker"
                        )
                    }
                }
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
            LockersInputField(totalLockersCount = 20)
            LockersInputField(
                totalLockersCount = 20,
                value = 12
            )
            LockersInputField(
                totalLockersCount = 20,

                initialValue = 12
            )
            LockersInputField(
                totalLockersCount = 20,
                value = 12,

                initialValue = 12
            )
        }
    }
}