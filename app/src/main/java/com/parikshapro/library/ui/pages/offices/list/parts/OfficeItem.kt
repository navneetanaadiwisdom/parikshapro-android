package com.parikshapro.library.ui.pages.offices.list.parts

import androidx.compose.foundation.background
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.pages.shifts.list.parts.ShiftItemAlerts
import com.parikshapro.library.ui.pages.shifts.list.parts.rememberShiftItemController
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine


/**
 * Created by Niraj on 27/06/2025
 */
@Composable
fun OfficeItem(
    office: OfficeRM,
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {}
) {

//    var expanded by remember { mutableStateOf(false) }

    val controller = rememberOfficeItemController(
        office = office,
        onDelete = { onDelete() }
    )

// --- Alert Dialogs ---
    OfficeItemAlerts(
        office = office,
        forDelete = controller.forDeleteDialog.value,
        cantDelete = controller.cantDeleteDialog.value,
        onClickDelete = controller.confirmDelete,
        onClickCancel = controller.cancel
    )

    var expandedMenu by remember { mutableStateOf(false) }


    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(
                color = MaterialTheme.colorScheme.surface
            ).clickable {
                onEdit.invoke()
            }
            .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
//        shape = RoundedCornerShape(16.dp),
//        colors = MaterialTheme.colorScheme.background,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)) {

            // Title and menu
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,

                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column(Modifier.weight(1f)) {
                    Text(
                        office.name.orEmpty(),
                        style = TdResTextStyles.h5Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    // Address
                    office.address?.let {
                        Text(
                            it, style = TdResTextStyles.h6,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,

                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                    }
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
                            },
                            onClick = {
                                expandedMenu = false
                                controller.tryCheckDelete()
//                                onDeleteClick()
                            }
                        )
                    }

                }
            }


            val lineColor = MaterialTheme.colorScheme.onSurface

            DottedLine(
                Modifier
                    .fillMaxWidth()

                    .padding(vertical = TdResDimens.dp6),
                dash = 8f,
                lineColor = MaterialTheme.colorScheme.onSurface.copy(0.4f)
            )

            // Shifts
            if (office.shifts?.isNotEmpty() == true) {
                Text(
                    "Shift",
                    style = TdResTextStyles.h6,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(TdResDimens.dp4))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8),
                    verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
                ) {
                    office.shifts.forEach { shift ->
                        Text(
                            text = "${shift.startTime} – ${shift.endTime}",
                            modifier = Modifier
                                .background(
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f),
                                    RoundedCornerShape(TdResDimens.dp12)
                                )
                                .padding(horizontal = TdResDimens.dp12, vertical = 6.dp),
                            style = TdResTextStyles.h6,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(TdResDimens.dp8))
            }

            // Seats, Manager, Paid On
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        "Seats",
                        style = TdResTextStyles.h6,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                    Text(
                        office.totalSeat.toString(),
                        style = TdResTextStyles.h5,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Column(Modifier.weight(1f)) {
                    Text(
                        "Manager",
                        style = TdResTextStyles.h6,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                    Text(
                        office.officeManager.orEmpty(),
                        style = TdResTextStyles.h5,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Column(Modifier.weight(1f)) {
                    Text(
                        "Total Locker",
                        style = TdResTextStyles.h6,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                    Text(
                        "${office.totalLocker?:0}",
                        style = TdResTextStyles.h5,

                        color = MaterialTheme.colorScheme.onSurface
                    ) // TODO: make dynamic if needed
                }
            }
        }
    }
}

@Preview()
@Composable
fun OfficeItemPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val office = DummyDataOffice.OFFICE

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {
        OfficeItem(
            office = office
        )
    }
}