package com.parikshapro.library.ui.owner.pages.seats.requests.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.branch.owner.OWSeatRequestRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.MiniButtonWidget
import com.parikshapro.library.ui.widgets.notifications.isDecidedRequestStatus
import com.parikshapro.library.ui.widgets.notifications.notificationStatusColor
import com.parikshapro.library.ui.widgets.notifications.requestStatusLabel

/**
 * Created by Niraj Agent on 28-08-2026
 */
@Composable
fun OWSeatRequestItem(
    request: OWSeatRequestRM,
    modifier: Modifier = Modifier,
    offices: Map<Int, OfficeRM> = emptyMap(),
    onApprove: () -> Unit = {},
    onReject: () -> Unit = {},
    onChangeSeat: () -> Unit = {},
) {
    val student = request.student
    val isRemove = request.requestType == DataConstants.SeatAllocationRequest.TYPE_REMOVE
    val currentOffice = request.currentOfficeId?.let { offices[it] }
    val requestedOffice = request.requestedOfficeId?.let { offices[it] }
    val currentOfficeName = currentOffice?.name
    val requestedOfficeName = requestedOffice?.name
    val currentShiftNames = resolveShiftNames(request.getCurrentShiftIds(), currentOffice, offices)
    val requestedShiftNames = resolveShiftNames(request.getRequestedShiftIds(), requestedOffice, offices)
    val hasCurrentSeatInfo = request.currentSeatNumber != null ||
        !currentOfficeName.isNullOrBlank() ||
        currentShiftNames.isNotEmpty()
    val isDecided = isDecidedRequestStatus(request.status)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(color = MaterialTheme.colorScheme.surface)

            .border(width = 1.dp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), shape = RoundedCornerShape(TdResDimens.dp20))
    ) {
        // Student Info Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(TdResDimens.dp12)
                .background(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f), shape = RoundedCornerShape(TdResDimens.dp16))
                .padding(TdResDimens.dp12),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
        ) {
            StudentAvatarWidget(
                photoPath = student?.photoPath,
                size = 40.dp,
                name = student?.getFullName(),
                isCircular = true
            )
            Column {
                Text(
                    text = student?.getFirstAndLastName() ?: "Student",
                    style = TdResTextStyles.p1.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = student?.getContactInfo() ?: "",
                    style = TdResTextStyles.caption,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }

        // Current Seat Info (if applicable)
        if (hasCurrentSeatInfo) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp8)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_seats),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        modifier = Modifier.size(TdResDimens.dp18)
                    )
                    Spacer(modifier = Modifier.width(TdResDimens.dp8))
                    Text(
                        text = "Seat",
                        style = TdResTextStyles.p2,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }

                if (!currentOfficeName.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(TdResDimens.dp8))
                    Text(
                        text = currentOfficeName,
                        style = TdResTextStyles.h6Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                if (request.currentSeatNumber != null) {
                    Spacer(modifier = Modifier.height(TdResDimens.dp8))
                    Box(
                        modifier = Modifier
                            .size(TdResDimens.dp28)
                            .background(color = TdResColors.ParikshaProPink, shape = CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${request.currentSeatNumber}",
                            style = TdResTextStyles.buttonSmall,
                            color = Color.White
                        )
                    }
                }

                if (currentShiftNames.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(TdResDimens.dp12))
                    Row(horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)) {
                        currentShiftNames.forEach { shift ->
                            Box(
                                modifier = Modifier
                                    .background(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), shape = RoundedCornerShape(8.dp))
                                    .padding(horizontal = TdResDimens.dp8, vertical = TdResDimens.dp4)
                            ) {
                                Text(text = shift, style = TdResTextStyles.caption, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), modifier = Modifier.padding(vertical = TdResDimens.dp8))
        }

        // Waiting For Approval Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(TdResDimens.dp12)
                .background(
                    color = (if (isRemove) TdResColors.StateErrorRed else TdResColors.ParikshaProPurple).copy(alpha = 0.03f),
                    shape = RoundedCornerShape(TdResDimens.dp16)
                )
                .border(
                    width = 1.dp,
                    color = (if (isRemove) TdResColors.StateErrorRed else TdResColors.ParikshaProPurple).copy(alpha = 0.1f),
                    shape = RoundedCornerShape(TdResDimens.dp16)
                )
                .padding(TdResDimens.dp12)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isDecided) requestStatusLabel(request.status) else "Waiting For Approval",
                    style = TdResTextStyles.p2,
                    color = if (isDecided) {
                        notificationStatusColor(request.status)
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    }
                )

                if (!isDecided) {
                    Row(horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)) {
                        TextButton(
                            onClick = onReject,
                            modifier = Modifier.height(TdResDimens.dp24),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(text = "Reject", style = TdResTextStyles.buttonSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
                        }

                        MiniButtonWidget(
                            label = if (isRemove) "Remove" else "Confirm",
                            color = if (isRemove) TdResColors.StateErrorRed else TdResColors.ParikshaProPurple,
                            onClick = onApprove
                        )
                    }
                }
            }

            if (isRemove) {
                Spacer(modifier = Modifier.height(TdResDimens.dp12))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_trash_outlined),
                        contentDescription = null,
                        tint = TdResColors.StateErrorRed,
                        modifier = Modifier.size(TdResDimens.dp20)
                    )
                    Spacer(modifier = Modifier.width(TdResDimens.dp8))
                    Text(
                        text = "Requested to remove the seat.",
                        style = TdResTextStyles.p2,
                        color = TdResColors.StateErrorRed
                    )
                }
            } else {
                Spacer(modifier = Modifier.height(TdResDimens.dp12))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(12.dp))
                        .border(width = 1.dp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f), shape = RoundedCornerShape(12.dp))
                        .then(if (isDecided) Modifier else Modifier.clickable { onChangeSeat() })
                        .padding(TdResDimens.dp12),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        if (!requestedOfficeName.isNullOrBlank()) {
                            Text(
                                text = requestedOfficeName,
                                style = TdResTextStyles.p2.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(TdResDimens.dp4))
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .height(24.dp)
                                    .width(32.dp)
                                    .border(1.dp, Color.Black.copy(0.4f), RoundedCornerShape(6.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${request.requestedSeatNumber ?: ""}",
                                    style = TdResTextStyles.buttonSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            if (requestedShiftNames.isNotEmpty()) {
                                Spacer(modifier = Modifier.width(TdResDimens.dp8))
                                Text(
                                    text = requestedShiftNames.joinToString(", "),
                                    style = TdResTextStyles.caption,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                    if (!isDecided) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_if_edit_2),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }
    }
}

internal fun resolveShiftNames(
    shiftIds: List<Int>,
    primaryOffice: OfficeRM?,
    offices: Map<Int, OfficeRM>
): List<String> {
    if (shiftIds.isEmpty()) return emptyList()
    val primaryShifts = primaryOffice?.shifts.orEmpty().associateBy { it.id }
    val allShifts = offices.values.flatMap { it.shifts.orEmpty() }.associateBy { it.id }
    return shiftIds.mapNotNull { id ->
        (primaryShifts[id] ?: allShifts[id])?.shiftName?.takeIf { it.isNotBlank() }
    }
}

@Preview(showBackground = true)
@Composable
fun OWSeatRequestItemRemovePreview() {
    ParikshaProLibraryTheme {
        OWSeatRequestItem(
            request = OWSeatRequestRM(
                id = 1,
                requestType = "REMOVE",
                currentSeatNumber = 7,
                student = DummyDataStudent.STUDENT
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun OWSeatRequestItemChangePreview() {
    ParikshaProLibraryTheme {
        OWSeatRequestItem(
            request = OWSeatRequestRM(
                id = 2,
                requestType = "CHANGE",
                requestedSeatNumber = 21,
                student = DummyDataStudent.STUDENT
            )
        )
    }
}
