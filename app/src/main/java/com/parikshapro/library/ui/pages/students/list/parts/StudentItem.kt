package com.parikshapro.library.ui.pages.students.list.parts

import android.R.attr.name
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.graphics.Color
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
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.pages.offices.list.parts.OfficeItem
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 9/07/2025
 */
@Composable
fun StudentItem(
    student: StudentRM,
    officeRM: OfficeRM? = null,
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {},
    onAssignLibraryClick: () -> Unit = {},
    onOptionsClick: () -> Unit = {},
    onPaymentClick: () -> Unit = {}
) {

    var office by rememberOfficeById(student.seatAllocation?.officeId, officeRM)
    val name =
        listOfNotNull(student.firstName, student.middleName, student.lastName).joinToString(" ")
    val avatarUrl =
        if (student.photoPath?.isNotBlank() == true) DataConstants.URLS.PHOTO + student.photoPath else null
    val phone = student.contact.orEmpty()
    val email = student.emailId.orEmpty()

//    val libraryName =
//        student.officeId?.let { "Common Library" } // Replace with actual mapping if needed
    val seatNo = student.seatAllocation?.seatNumber
    val shifts = student.seatAllocation?.shiftId
        ?.split(",")
        ?.map { shiftId -> shiftId.trim() } ?: emptyList()
    val lockerNo = student.lockerAllocation?.lockerNumber

    val hasAllocation = student.seatAllocation != null || student.lockerAllocation != null

    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(
                color = MaterialTheme.colorScheme.surface
            ) // Round top corners
            .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Avatar
                if (!avatarUrl.isNullOrBlank()) {
                    AsyncImage(
                        model = avatarUrl,
                        contentDescription = null,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .border(1.dp, Color.Gray.copy(alpha = 0.2f), CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFECECEC)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = name.firstOrNull()?.uppercase() ?: "",
                            style = TdResTextStyles.h5Medium.copy(fontWeight = FontWeight.Bold),
                            color = Color.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        name,
                        style = TdResTextStyles.h5Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        "$phone, $email",
                        style = TdResTextStyles.h6,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                }

                Box {
                    IconButton(
                        modifier = Modifier
                            .size(32.dp)
                            .padding(all = 0.dp),

                        onClick = { expanded = true }) {
                        Icon(
                            painterResource(R.drawable.ic_if_more_circle),
                            contentDescription = "More",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Update") },
                            onClick = {
                                expanded = false
//                                onUpdateClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Delete") },
                            onClick = {
                                expanded = false
//                                onDeleteClick()
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (hasAllocation) {
                Row(
                    Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f))
                        .padding(12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)

                    ) {

                        if(office!=null){
                            Text(
                                office?.name ?: "",
                                style = TdResTextStyles.h5Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        if (student.seatAllocation != null) {


                            Row {
                                Text(
                                    "Seat No  : ",
                                    style = TdResTextStyles.h6,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                                Text(
                                    "$seatNo",
                                    style = TdResTextStyles.h6,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                            }

                            Row {
                                Text(
                                    "Shift     : ",
                                    style = TdResTextStyles.h6,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                                Text(
                                    shifts.joinToString(", "),
                                    style = TdResTextStyles.h6,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                            }
                        }

//                        if (student.lockerAllocation != null) {
//                            Row {
//                                Text(
//                                    "Locker No  : ",
//                                    style = TdResTextStyles.h6,
//                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
//                                )
//                                Text(
//                                    "$lockerNo",
//                                    style = TdResTextStyles.h6,
//                                    color = MaterialTheme.colorScheme.onSurface
//                                )
//
//                            }
//                        }

                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.tertiary)
                            .clickable { onPaymentClick() }
                            .padding(10.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_if_receipt_search),
                            contentDescription = "Payment",
                            tint = Color.Black,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

            } else {
                Text(
                    "No Library Connected",
                    style = TdResTextStyles.h6,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                        .clickable { onAssignLibraryClick() }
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
                officeRM = DummyDataOffice.OFFICE
            )
            StudentItem(
                student = DummyDataStudent.STUDENT_NO_ALLOCATION
            )
        }
    }
}