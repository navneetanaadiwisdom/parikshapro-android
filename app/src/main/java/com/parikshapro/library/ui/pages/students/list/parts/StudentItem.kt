package com.parikshapro.library.ui.pages.students.list.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.domain.parts.offices.states.rememberOfficeById
import com.parikshapro.library.domain.parts.shifts.states.rememberShiftsByIdStr
import com.parikshapro.library.types.locker.LockerAllocationRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.seats.SeatAllocationRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.pages.offices.list.parts.OfficeItemAlerts
import com.parikshapro.library.ui.pages.offices.list.parts.rememberOfficeItemController
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.info.InfoRow
import com.parikshapro.library.ui.widgets.line.DottedLine
import com.parikshapro.library.utils.orDash


/**
 * Created by Niraj on 9/07/2025
 */
@Composable
fun StudentItem(
    student: StudentRM,
    officeRM: OfficeRM? = null,
    onDetail: (StudentRM) -> Unit = {},
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {},
    onSeatAllocation: () -> Unit = {},
    onLockerAllocation: () -> Unit = {},
    onPaymentEdit: () -> Unit = {},
    rejoin: (StudentRM) -> Unit = {},
    onOptionsClick: () -> Unit = {}
) {

    val controller = rememberStudentItemController(
        student = student,
        onDelete = { onDelete() }
    )

// --- Alert Dialogs ---
    StudentItemAlerts(
        student = student,
        forDelete = controller.forDeleteDialog.value,
        warnForAllocationDelete = controller.warnForAllocationDeleteDialog.value,
        onClickDelete = controller.confirmDelete,

        onClickWarningConfirm = controller.confirmDelete,
        onClickCancel = controller.cancel
    )

    var expandedMenu by remember { mutableStateOf(false) }


    val hasActiveAllocation = (student.seatAllocation != null && student.seatAllocation.isActive ) || (student.lockerAllocation != null && student.lockerAllocation.isActive)

    val showAllocation = (student.seatAllocation != null && (student.seatAllocation.isActive || student.isDeleted()) ) || (student.lockerAllocation != null && (student.lockerAllocation.isActive || student.isDeleted()))


    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(
                color = MaterialTheme.colorScheme.surface
            ) // Round top corners
            .clickable {
                onDetail.invoke(student)
            }
            .padding(horizontal = TdResDimens.dp12, vertical = TdResDimens.dp12),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Avatar

                StudentAvatarWidget(
                    photoPath = student.photoPath,
                    size = TdResDimens.dp48,
                    name = student.getFirstAndLastName(),
                    isCircular = true
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        student.getFirstAndLastName(),
                        style = TdResTextStyles.h5Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        student.getContactInfo(),
                        style = TdResTextStyles.h6,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                }

                Box {
                    IconButton(
                        modifier = Modifier
                            .size(32.dp)
                            .padding(all = 0.dp),

                        onClick = { expandedMenu = true }) {
                        Icon(
                            painterResource(R.drawable.ic_if_more_circle),
                            contentDescription = "More",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    DropdownMenu(
                        expanded = expandedMenu,
                        onDismissRequest = { expandedMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Update") },
                            leadingIcon = {
                                Icon(
                                    painterResource(R.drawable.ic_if_edit_2_outlined),
                                    contentDescription = "Update",
                                    modifier = Modifier.size(20.dp),
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                            },onClick = {
                                expandedMenu = false
                                onEdit.invoke()
//                                onUpdateClick()
                            }
                        )

                        if(student.status == DataConstants.Student.STATUS_DELETED){
                            DropdownMenuItem(
                                text = { Text("Rejoin") },
                                leadingIcon = {
                                    Icon(
                                        painterResource(R.drawable.ic_if_trash_outlined),
                                        contentDescription = "Rejoin",
                                        modifier = Modifier.size(20.dp),
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                },
                                onClick = {
                                    expandedMenu = false
                                    // TODO rejoin
                                    rejoin(student)
//                                onDeleteClick()
                                }
                            )
                        }else {
                            DropdownMenuItem(
                                text = { Text("Delete") },
                                leadingIcon = {
                                    Icon(
                                        painterResource(R.drawable.ic_if_trash_outlined),
                                        contentDescription = "Delete",
                                        modifier = Modifier.size(20.dp),
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                },
                                onClick = {
                                    expandedMenu = false
                                    controller.tryCheckDelete()
//                                onDeleteClick()
                                }
                            )

                            DropdownMenuItem(
                                text = { Text("Allocate Locker") },
                                leadingIcon = {
                                    Icon(
                                        painterResource(R.drawable.ic_if_lock),
                                        contentDescription = "Allocate Locker",
                                        modifier = Modifier.size(20.dp),
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                },
                                onClick = {
                                    expandedMenu = false
                                    onLockerAllocation()
//                                onDeleteClick()
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (showAllocation) {
                Row(
                    Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f))
                        .padding(12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)

                    ) {

                        if (student.seatAllocation != null && ( student.seatAllocation.isActive || student.isDeleted())) {
                            StudentItemSeatAllocation(
                                modifier = Modifier.fillMaxWidth(),
                                seatAllocation = student.seatAllocation
                            )
                        }
                        if (student.seatAllocation != null  && student.lockerAllocation != null && ((student.seatAllocation.isActive   && student.lockerAllocation.isActive) || student.isDeleted())) {
                            DottedLine(
                                Modifier.fillMaxWidth(0.5f),
                                lineColor = MaterialTheme.colorScheme.onSurface.copy(0.3f)
                            )
                        }

                        if (student.lockerAllocation != null && (student.lockerAllocation.isActive || student.isDeleted())) {
                            StudentItemLockerAllocation(
                                modifier = Modifier.fillMaxWidth(),
                                lockerAllocation = student.lockerAllocation
                            )
                        }


                    }
//                    if (hasActiveAllocation) {
                        Spacer(modifier = Modifier.height(8.dp))

                        Box(
                            modifier = Modifier
                                .shadow(1.dp,shape = CircleShape )
                                .border(1.dp, MaterialTheme.colorScheme.onSurface.copy(0.25f),
                                shape = CircleShape)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.tertiary)
                                .clickable { onPaymentEdit() }
                                .padding(10.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_if_receipt_search),
                                contentDescription = "Payment",
                                tint = Color.Black.copy(alpha = 0.87f),
                                modifier = Modifier.size(24.dp)
                            )
                        }
//                    }
                }

            } else {

                Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(12.dp)) {

                    if(student.status == DataConstants.Student.STATUS_DELETED) {


                        Column(Modifier.weight(1f)) {

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                                    .clickable { /*rejoin*/

                                        rejoin(student) }
                                    .padding(vertical = 12.dp, horizontal = 16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "Rejoin",
                                        modifier = Modifier.weight(1f),
                                        style = TdResTextStyles.button,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Icon(
                                        painterResource(R.drawable.ic_rounded_person_add_24),
                                        contentDescription = "Add Person",
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                        }
                    }else {
                        Column(Modifier.weight(1f)) {
                            Text(
                                "No Library Connected",
                                style = TdResTextStyles.h6,
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                                    .clickable { onSeatAllocation() }
                                    .padding(vertical = 12.dp, horizontal = 16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "Allocate Seat",
                                        modifier = Modifier.weight(1f),
                                        style = TdResTextStyles.button,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Icon(
                                        Icons.Default.Add,
                                        contentDescription = "Add",
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                        }
                    }
                    Box(
                        modifier = Modifier.shadow(1.dp,shape = CircleShape )
                            .border(1.dp, MaterialTheme.colorScheme.onSurface.copy(0.25f),
                                shape = CircleShape)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.tertiary)

                            .clickable { onPaymentEdit() }
                            .padding(10.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_if_receipt_search),
                            contentDescription = "Payment",
                            tint = Color.Black.copy(alpha = 0.87f),
                            modifier = Modifier.size(24.dp)
                        )
                    }

                }

            }
        }
    }
}


@Composable
fun StudentItemSeatAllocation(
    modifier: Modifier = Modifier,
    seatAllocation: SeatAllocationRM?,
) {
    var office by rememberOfficeById(seatAllocation?.officeId, null)
    var shifts by rememberShiftsByIdStr(seatAllocation?.shiftId, emptyList())

    Column(
        modifier = modifier

    ) {

        if (office != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
            ) {
                Icon(
                    painterResource(id = R.drawable.ic_if_book_saved),

                    modifier = Modifier.size(16.dp),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    office?.name ?: "",
                    style = TdResTextStyles.h6Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(2.dp))

        if (seatAllocation != null) {

//            StudentItemSeatAllocation(
//                modifier = Modifier.fillMaxWidth(),
//                seatAllocation = seatAllocation
//            )

            InfoRow(
                label = "Seat No",
                value = "${seatAllocation.seatNumber}"
            )

            InfoRow(
                label = "Shift",
                value = shifts.joinToString(", ") { shift -> shift.getTimeRange() }
            )
        }

    }


}


@Composable
fun StudentItemLockerAllocation(
    modifier: Modifier = Modifier,
    lockerAllocation: LockerAllocationRM?,
) {
    var office by rememberOfficeById(lockerAllocation?.officeId, null)

    Column(
        modifier = modifier

    ) {

        if (office != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
            ) {
                Icon(
                    painterResource(id = R.drawable.ic_if_lock),

                    modifier = Modifier.size(16.dp),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    office?.name ?: "",
                    style = TdResTextStyles.h6Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(2.dp))

        if (lockerAllocation != null) {

//            StudentItemSeatAllocation(
//                modifier = Modifier.fillMaxWidth(),
//                seatAllocation = seatAllocation
//            )

            InfoRow(
                label = "Locker No",
                value = "${lockerAllocation.lockerNumber}"
            )


        }

    }


}

@Preview()
@Composable
fun StudentItemPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentItem(
                student = student,
            )
            StudentItem(
                student = DummyDataStudent.STUDENT_LOCKER_ALLOCATION,
            )
            StudentItem(
                student = DummyDataStudent.STUDENT_NO_ALLOCATION
            )
        }
    }
}