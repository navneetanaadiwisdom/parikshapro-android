package com.parikshapro.library.ui.student.pages.dashboard.spaces.parts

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
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STStudentLockerAllocationRM
import com.parikshapro.library.types.branch.student.STPendingLockerRequestRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.MiniButtonWidget

/**
 * Created by Niraj Agent on 23-08-2026
 */

@Composable
fun STStudentSpaceLockerCard(
    allocation: STStudentLockerAllocationRM?,
    pendingRequest: STPendingLockerRequestRM?,
    modifier: Modifier = Modifier,
    onCancelPending: () -> Unit = {},
    onEditPending: () -> Unit = {},
    onCancelRemove: () -> Unit = {},
    onChangeLocker: () -> Unit = {},
    onAddLocker: () -> Unit = {}
) {
    var expandedMenu by remember { mutableStateOf(false) }

    if (allocation == null && pendingRequest == null) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(TdResDimens.dp20)
                )
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                    shape = RoundedCornerShape(TdResDimens.dp20)
                )
                .padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp12),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_lock),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.size(TdResDimens.dp20)
                )
                Spacer(modifier = Modifier.width(TdResDimens.dp8))
                Text(
                    text = "No Locker Assigned",
                    style = TdResTextStyles.p2.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(TdResDimens.dp12))
                    .background(TdResColors.ParikshaProPurple.copy(alpha = 0.15f))
                    .clickable { onAddLocker() }
                    .padding(horizontal = TdResDimens.dp12, vertical = TdResDimens.dp6),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Add New",
                        style = TdResTextStyles.buttonSmall,
                        color = TdResColors.ParikshaProPurple
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_add),
                        contentDescription = null,
                        tint = TdResColors.ParikshaProPurple,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
        return
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(TdResDimens.dp20)
            )
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                shape = RoundedCornerShape(TdResDimens.dp20)
            )
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp8),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_lock),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.size(TdResDimens.dp18)
                )
                Spacer(modifier = Modifier.width(TdResDimens.dp8))
                Text(
                    text = "Locker",
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
            
            Box {
                IconButton(
                    onClick = { expandedMenu = true },
                    modifier = Modifier
                        .size(TdResDimens.dp28).clip(
                            RoundedCornerShape(
                                8.dp
                            )
                        )
                        .background(
                            shape = RoundedCornerShape(TdResDimens.dp8),
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f)
                        )
                        .border(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(TdResDimens.dp8),
                            width = 1.dp
                        ).padding(0.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent,
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_more),
                        contentDescription = "More",
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                        modifier = Modifier.size(TdResDimens.dp18)
                    )
                }

                DropdownMenu(
                    expanded = expandedMenu,
                    onDismissRequest = { expandedMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Change Locker") },
                        leadingIcon = {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_repeat),
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        onClick = {
                            expandedMenu = false
                            onChangeLocker()
                        }
                    )
                }
            }
        }
        
        // Body (Current Allocation)
        allocation?.let { current ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp12)
            ) {
                Text(
                    text = current.office?.name ?: "",
                    style = TdResTextStyles.h6Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                
                Spacer(modifier = Modifier.height(TdResDimens.dp8))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Locker Number Badge
                    Box(
                        modifier = Modifier
                            .size(TdResDimens.dp28)
                            .background(color = TdResColors.CameraBlue, shape = CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${current.lockerNumber ?: ""}",
                            style = TdResTextStyles.buttonSmall,
                            color = Color.White
                        )
                    }
                    
                    // Other locker circles
                    repeat(2) {
                        Spacer(modifier = Modifier.width(TdResDimens.dp4))
                        Box(
                            modifier = Modifier
                                .size(TdResDimens.dp28)
                                .background(
                                    color = TdResColors.CameraBlue.copy(alpha = 0.15f),
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }
        }
        
        // Pending Request Section (BOOKING or CHANGE)
        if (pendingRequest != null && (pendingRequest.requestType == "BOOKING" || pendingRequest.requestType == "CHANGE")) {
            HorizontalDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(TdResDimens.dp12)
                    .background(
                        color = TdResColors.ParikshaProPurple.copy(alpha = 0.03f),
                        shape = RoundedCornerShape(TdResDimens.dp16)
                    )
                    .border(
                        width = 1.dp,
                        color = TdResColors.ParikshaProPurple.copy(alpha = 0.1f),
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
                        text = "Waiting For Approval",
                        style = TdResTextStyles.p2,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    
                    MiniButtonWidget(
                        label = "Cancel",
                        color = TdResColors.ParikshaProPurple,
                        onClick = onCancelPending
                    )
                }
                
                Spacer(modifier = Modifier.height(TdResDimens.dp12))
                
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(TdResDimens.dp12),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = pendingRequest.office?.name ?: "",
                            style = TdResTextStyles.p2.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        
                        Spacer(modifier = Modifier.height(TdResDimens.dp4))
                        
                        Box(
                            modifier = Modifier
                                .height(24.dp)
                                .width(32.dp)
                                .border(1.dp, Color.Black.copy(0.4f), RoundedCornerShape(6.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${pendingRequest.requestedLockerNumber ?: ""}",
                                style = TdResTextStyles.buttonSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    
                    IconButton(onClick = onEditPending, modifier = Modifier.size(TdResDimens.dp24)) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_if_edit_2),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }

        // Pending Remove Section (REMOVE)
        if (pendingRequest?.requestType == "REMOVE") {
            HorizontalDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(TdResDimens.dp12)
                    .background(
                        color = TdResColors.StateErrorRed.copy(alpha = 0.05f),
                        shape = RoundedCornerShape(TdResDimens.dp16)
                    )
                    .border(
                        width = 1.dp,
                        color = TdResColors.StateErrorRed.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(TdResDimens.dp16)
                    )
                    .padding(TdResDimens.dp12)
            ) {
                Text(
                    text = "Waiting For Approval",
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                
                Spacer(modifier = Modifier.height(TdResDimens.dp12))
                
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = TdResColors.StateErrorRed.copy(alpha = 0.05f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .border(
                            width = 1.dp,
                            color = TdResColors.StateErrorRed.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(TdResDimens.dp12),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_if_trash_outlined),
                            contentDescription = null,
                            tint = TdResColors.StateErrorRed,
                            modifier = Modifier.size(TdResDimens.dp20)
                        )
                        Spacer(modifier = Modifier.width(TdResDimens.dp8))
                        Text(
                            text = "Requested to remove the locker.",
                            style = TdResTextStyles.p2,
                            color = TdResColors.StateErrorRed
                        )
                    }
                    
                    MiniButtonWidget(
                        label = "Cancel",
                        color = TdResColors.StateErrorRed,
                        onClick = onCancelRemove
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STStudentSpaceLockerCardEmptyPreview() {
    ParikshaProLibraryTheme {
        STStudentSpaceLockerCard(
            allocation = null,
            pendingRequest = null,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun STStudentSpaceLockerCardAllocatedPreview() {
    ParikshaProLibraryTheme {
        STStudentSpaceLockerCard(
            allocation = com.parikshapro.library.data.dummy.branch.student.STDummyDataAllocation.ST_LOCKER_184,
            pendingRequest = null,
            modifier = Modifier.padding(16.dp)
        )
    }
}
