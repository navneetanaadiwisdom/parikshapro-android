package com.parikshapro.library.ui.pages.shifts.list.parts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine


/**
 * Created by Niraj on 26/06/2025
 */
@Composable
fun ShiftItem(
    shift: ShiftRM,
    office: OfficeRM? = null,
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {}
) {

    val controller = rememberShiftItemController(
        shift = shift,
        office = office,
        onDelete = { onDelete() }
    )

// --- Alert Dialogs ---
    ShiftItemAlerts(
        shift = shift,
        forDelete = controller.forDeleteDialog.value,
        cantDelete = controller.cantDeleteDialog.value,
        onClickDelete = controller.confirmDelete,
        onClickCancel = controller.cancel
    )

    var expandedMenu by remember { mutableStateOf(false) }
    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(
                color = MaterialTheme.colorScheme.surface
            )
            .clickable {
                onEdit.invoke()
            }
            .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
    ) {
        Column(
//            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    shift.shiftName.toString(),
                    style = TdResTextStyles.h5Medium.copy(color = MaterialTheme.colorScheme.onSurface)
                )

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
                            },
                            onClick = {
                                expandedMenu = false
                                onEdit.invoke()
//                                onUpdateClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Delete") },
                            leadingIcon = {
                                Icon(
                                    painterResource(R.drawable.ic_if_trash_outlined),
                                    contentDescription = "Delete",
                                    modifier = Modifier.size(20.dp),

                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                            }, onClick = {
                                expandedMenu = false
                                controller.tryCheckDelete()
//                                onDeleteClick()
                            }
                        )
                    }
                }

                /*
                IconButton(
                    modifier = Modifier
                        .size(32.dp) // adjust size as needed
                        .clip(
                            RoundedCornerShape(
                                8.dp
                            )
                        )
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                        .padding(all = 0.dp),

                    onClick = onEdit,


                    ) {
                    Icon(
                        painterResource(id = R.drawable.ic_if_edit),

                        modifier = Modifier.size(20.dp),
                        contentDescription = null, tint = Color(0xFFB084F7)
                    )
                }
                */
            }
//            HorizontalDivider(
//
//            )


            DottedLine(
                Modifier
                    .fillMaxWidth()

                    .padding(vertical = TdResDimens.dp6),
                dash = 8f,
                lineColor = MaterialTheme.colorScheme.onSurface.copy(0.4f)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
            ) {
                Text(
                    shift.startTime.toString(),
                    style = TdResTextStyles.h5.copy(color = MaterialTheme.colorScheme.onSurface)
                )

                Image(
                    painter = painterResource(id = R.drawable.illustration_time_steps),
                    contentDescription = "Logo tipo Splash Screen",
                    modifier = Modifier.width(TdResDimens.dp96),

                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSurface)
//                    .scale(scale = scaleAnimation.value),
                )
                Text(
                    shift.endTime.toString(),
                    style = TdResTextStyles.h5.copy(color = MaterialTheme.colorScheme.onSurface)
                )
            }

            Column {
                Text(
                    "Amount",
                    style = TdResTextStyles.h6.copy(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.56f)
                    )
                )

                Text(
                    "₹${shift.amountPerMonth}", style = TdResTextStyles.h5.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
            }

        }
    }
}

@Preview()
@Composable
fun ShiftsScreenPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {
        ShiftItem(
            shift = DummyDataShift.SHIFTS.first()
        )
    }
}