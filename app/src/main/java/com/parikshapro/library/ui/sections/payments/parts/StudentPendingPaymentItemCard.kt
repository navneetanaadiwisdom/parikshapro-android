package com.parikshapro.library.ui.sections.payments.parts

import androidx.compose.foundation.background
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.domain.parts.shifts.states.rememberShiftsByIdStr
import com.parikshapro.library.domain.parts.students.states.rememberStudentById
import com.parikshapro.library.types.dashboard.StudentPendingPaymentRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.info.InfoRow
import com.parikshapro.library.ui.widgets.line.DottedLine
import com.parikshapro.library.utils.UtilDate
import com.parikshapro.library.utils.orDash


/**
 * Created by Niraj on 25-08-2025
 */
@Composable
fun StudentPendingPaymentItemCard(

    modifier: Modifier = Modifier,
    studentId: Int?,
    entity: StudentPendingPaymentRM,
    onClickDetail: (StudentRM) -> Unit = {},
    onclickShare: ((StudentPendingPaymentRM, StudentRM) -> Unit)? = null,
    onPaymentClick: () -> Unit = {},


    ) {
    val student by rememberStudentById(studentId)

    var shifts by rememberShiftsByIdStr(entity.shiftIds, emptyList(), isLocalFirst = true)
    var expandedMenu by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(
                color = MaterialTheme.colorScheme.surface
            )
            .clickable { onPaymentClick() } // Round top corners
            .padding(horizontal = TdResDimens.dp12, vertical = TdResDimens.dp12),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Avatar

                StudentAvatarWidget(
                    photoPath = student?.photoPath,
                    size = TdResDimens.dp48,
                    name = entity.getFirstAndLastName(),
                    isCircular = true
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        entity.getFirstAndLastName(),
                        style = TdResTextStyles.h5Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        entity.getContactInfo(),
                        style = TdResTextStyles.h6,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                }

                if (student != null) {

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
                                text = { Text("Details") },
                                leadingIcon = {
                                    Icon(
                                        painterResource(R.drawable.ic_if_info_circle),
                                        contentDescription = "Details",
                                        modifier = Modifier.size(20.dp),
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                },
                                onClick = {
                                    expandedMenu = false

                                    onClickDetail.invoke(student!!)
//                                onEdit.invoke()
//                                onUpdateClick()
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Share") },
                                leadingIcon = {
                                    Icon(
                                        painterResource(R.drawable.ic_if_whatsapp),
                                        contentDescription = "Whatsapp",
                                        modifier = Modifier.size(20.dp),
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                },
                                onClick = {
                                    expandedMenu = false

                                    onclickShare?.invoke(entity, student!!)
//                                onDeleteClick()
                                }
                            )
                        }
                    }
                }


            }


            /*DottedLine(
                Modifier
                    .fillMaxWidth()

                    .padding(vertical = TdResDimens.dp12),
                dash = 6f,
                lineColor = MaterialTheme.colorScheme.onSurface.copy(0.4f)
            )*/

            Spacer(Modifier.height(4.dp))


            Row(
                Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f))
                    .padding(12.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)

                ) {

                    Text(
                        entity.officeName ?: "",
                        style = TdResTextStyles.h5Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    if (entity.seatNumber != null) {


                        InfoRow(
                            labelMinWidth = 64.dp,
                            label = "Seat No",
                            value = "${entity.seatNumber}"
                        )

                        InfoRow(
                            labelMinWidth = 64.dp,
                            label = "Shift",
                            value = shifts.joinToString(", ") { shift -> "${shift.shiftName} (${shift.getTimeRange()})" }
                        )
                        InfoRow(
                            labelMinWidth = 64.dp,
                            label = "Due Date",
                            value = entity.dueDateDisplay ?: ""
                        )

                    }


                }

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.tertiary)

                        .padding(6.dp)
                ) {
                    Text(
                        entity.amountDueFormatted,
                        style = TdResTextStyles.h4Medium,
                        color = Color.Black
                    )

                    /*Icon(
                        painter = painterResource(R.drawable.ic_if_receipt_search),
                        contentDescription = "Payment",
                        tint = Color.Black,
                        modifier = Modifier.size(24.dp)
                    )*/
                }
            }


//            Spacer(Modifier.height(12.dp))

            /* Column {
                 Text(
                     "Transaction Id",
                     style = TdResTextStyles.h6,
                     color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                 )
                 Text(
                     payment?.transactionId.orDash(),
                     style = TdResTextStyles.h6,
                     color = MaterialTheme.colorScheme.onSurface
                 )
             }*/


        }
    }


}


@Preview()
@Composable
fun StudentPendingPaymentCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentPendingPaymentItemCard(
                studentId = DummyDataStudent.STUDENT.id,
                entity = DummyDataPayment.PENDING_PAYMENT

            )

        }
    }
}