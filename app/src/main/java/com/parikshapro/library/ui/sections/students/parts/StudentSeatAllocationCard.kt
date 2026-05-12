package com.parikshapro.library.ui.sections.students.parts


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.domain.parts.offices.states.rememberOfficeById
import com.parikshapro.library.domain.parts.shifts.states.rememberShiftsByIdStr
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.EditButtonWidget

/**
 * Created by Niraj on 10/07/2025
 */
@Composable
fun StudentSeatAllocationCard(
    modifier: Modifier = Modifier,
    student: StudentRM,
    onSeatAllocation: (() -> Unit )?= null,
) {
    var shifts by rememberShiftsByIdStr(student.seatAllocation?.shiftId, emptyList(), )
    val office by rememberOfficeById(student.seatAllocation?.officeId)
    if (student.seatAllocation != null && student.seatAllocation.isActive ) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(TdResDimens.dp20))
                .background(
                    color = MaterialTheme.colorScheme.secondary
                ) // Round top corners
                .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
                ) {
                    Icon(
                        painterResource(id = R.drawable.ic_if_book_saved),

                        modifier = Modifier.size(18.dp),
                        contentDescription = null,
                        tint = Color.White
                    )
                    Text("Seat Allocation", modifier = Modifier.weight(1f),
                        color = Color.White)

                    if(onSeatAllocation!=null && student.seatAllocation.isActive)
                    EditButtonWidget(
                        color = Color.White,
                        onClick = { onSeatAllocation() }
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    office?.name?:"",
                    color = Color.White,
                    style = TdResTextStyles.h3
                )

                Row(Modifier
                    .height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .background(
                                Color.White.copy(alpha = 0.4f),
                                RoundedCornerShape(topEnd = 6.dp, bottomEnd = 6.dp)
                            )
                            .width(8.dp),
                    ) {
                    }
                    Box(
                        modifier = Modifier
                            .wrapContentHeight()
                            .background(Color.White, RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            "${student.seatAllocation.seatNumber}", color = TdResColors.blendColors(
                                Color.Black.copy(alpha = 0.5f), MaterialTheme.colorScheme.secondary
                            ),
                            style = TdResTextStyles.h3SemiBold
                        )
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .background(
                                Color.White.copy(alpha = 0.4f),
                                RoundedCornerShape(topStart = 6.dp, bottomStart = 6.dp)
                            )
                            .width(8.dp),
                    ) {
                    }
                }

                Spacer(Modifier.height(1.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8),
                    verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
                ) {
                    shifts.forEach { shift ->
                        Text(
                            text = "${shift.shiftName} (${shift.getTimeRange()})",

//                            text = "${shift.startTime} – ${shift.endTime}",
                            modifier = Modifier
                                .background(
                                    Color.Black.copy(alpha = 0.08f),
                                    RoundedCornerShape(TdResDimens.dp12)
                                )
                                .padding(horizontal = TdResDimens.dp12, vertical = 6.dp),
                            style = TdResTextStyles.h6,
                            color = Color.White
                        )
                    }
                }


                /*  Row(verticalAlignment = Alignment.CenterVertically) {
                      Spacer(Modifier.width(12.dp))
                      Text("Morning", color = Color.White)
                      Spacer(Modifier.width(6.dp))
                      Text("Evening", color = Color.White)
                  }*/
            }

        }
    } else if(!student.isDeleted()){
        Column(
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4),
        ) {
            Text(
                "No Library Connected",
                style = TdResTextStyles.h6,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(8.dp))


            Box(
                modifier = Modifier
                    .fillMaxWidth()

                    .clip(RoundedCornerShape(20.dp))
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                    .let {
                        if (onSeatAllocation != null) {
                            it.clickable { onSeatAllocation.invoke() }
                        } else it
                    }
                    .padding(vertical = 16.dp, horizontal = 16.dp)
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
                    if (onSeatAllocation != null) {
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
fun StudentSeatAllocationCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentSeatAllocationCard(
                student = DummyDataStudent.STUDENT,
                onSeatAllocation = {}
            )

            StudentSeatAllocationCard(
                student = DummyDataStudent.STUDENT_NO_ALLOCATION
            )

        }
    }
}