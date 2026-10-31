package com.parikshapro.library.ui.student.pages.dashboard.spaces

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.branch.student.STDummyDataTenant
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.student.pages.dashboard.spaces.parts.STStudentSpaceLibraryHeader
import com.parikshapro.library.ui.student.pages.dashboard.spaces.parts.STStudentSpaceLockerCard
import com.parikshapro.library.ui.student.pages.dashboard.spaces.parts.STStudentSpacePendingJoinCard
import com.parikshapro.library.ui.student.pages.dashboard.spaces.parts.STStudentSpacePendingPaymentCard
import com.parikshapro.library.ui.student.pages.dashboard.spaces.parts.STStudentSpaceSeatCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj Agent on 23-08-2026
 */

@Composable
fun StudentSpaceItemV2(
    tenant: STTenantRM,
    modifier: Modifier = Modifier,
    onCancelJoin: () -> Unit = {},
    onChangeSeat: () -> Unit = {},
    onCancelSeatPending: () -> Unit = {},
    onEditSeatPending: () -> Unit = {},
    onCancelSeatRemove: () -> Unit = onCancelSeatPending,
    onChangeLocker: () -> Unit = {},
    onCancelLockerPending: () -> Unit = {},
    onEditLockerPending: () -> Unit = {},
    onCancelLockerRemove: () -> Unit = onCancelLockerPending,
    onAddSeat: () -> Unit = {},
    onAddLocker: () -> Unit = {},
    onPayNow: () -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
    ) {
        STStudentSpaceLibraryHeader(
            name = tenant.organizationName ?: "",
            imageUrl = null // logoPath not in STTenantRM yet, but available in Postman
        )
        
        if (tenant.pendingJoinRequest == true) {
            STStudentSpacePendingJoinCard(onCancel = onCancelJoin)
        }
        /*else if (tenant.isPendingPayment) {

            STStudentSpacePendingPaymentCard(
                amount = tenant.amountDue,
                onPayNow = onPayNow
            )
        }*/
        else {
            // Show Seat Card
            STStudentSpaceSeatCard(
                allocation = tenant.seatAllocation,
                pendingRequest = tenant.pendingSeatRequest,
                onChangeSeat = onChangeSeat,
                onCancelPending = onCancelSeatPending,
                onEditPending = onEditSeatPending,
                onCancelRemove = onCancelSeatRemove,
                onAddSeat = onAddSeat
            )
            
            // Show Locker Card
            STStudentSpaceLockerCard(
                allocation = tenant.lockerAllocation,
                pendingRequest = tenant.pendingLockerRequest,
                onChangeLocker = onChangeLocker,
                onCancelPending = onCancelLockerPending,
                onEditPending = onEditLockerPending,
                onCancelRemove = onCancelLockerRemove,
                onAddLocker = onAddLocker
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceItemV2EmptyPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceItemV2(
            tenant = STDummyDataTenant.BASIC,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceItemV2AllocatedPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceItemV2(
            tenant = STDummyDataTenant.ALLOCATED,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceItemV2PendingJoinPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceItemV2(
            tenant = STDummyDataTenant.PENDING_JOIN,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceItemV2PendingSeatPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceItemV2(
            tenant = STDummyDataTenant.PENDING_SEAT,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentSpaceItemV2FullPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceItemV2(
            tenant = STDummyDataTenant.FULL,
            modifier = Modifier.padding(16.dp)
        )
    }
}
