package com.parikshapro.library.ui.student.pages.dashboard.spaces.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.pages.dashboard.spaces.StudentSpaceLockerAllocationRM
import com.parikshapro.library.ui.student.pages.dashboard.spaces.StudentSpacePendingLockerChangeRM
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.MiniButtonWidget

/**
 * Created by Niraj on 20-06-2026
 */

@Composable
fun StudentSpaceLockerCard(
    allocation: StudentSpaceLockerAllocationRM,
    modifier: Modifier = Modifier,
    onMoreClick: () -> Unit = {},
    onCancelPending: () -> Unit = {},
    onEditPending: () -> Unit = {}
) {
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
            
            IconButton(onClick = onMoreClick, modifier = Modifier.size(TdResDimens.dp24)) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_more_circle),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }
        }
        
        // Body
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp12)
        ) {
            Text(
                text = allocation.officeName,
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
                        text = allocation.lockerNumber,
                        style = TdResTextStyles.buttonSmall,
                        color = Color.White
                    )
                }
                
                // Other locker circles (visual representation)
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
        
        // Pending Change Section
        allocation.pendingChange?.let { pending ->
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
                    Box(
                        modifier = Modifier
                            .height(TdResDimens.dp28)
                            .width(36.dp)
                            .border(1.dp, Color.Black.copy(0.4f), RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = pending.lockerNumber,
                            style = TdResTextStyles.h6SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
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
    }
}

@Preview(showBackground = false)
@Composable
fun StudentSpaceLockerCardPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceLockerCard(
            allocation = StudentSpaceLockerAllocationRM(
                officeName = "Ext2 Library",
                lockerNumber = "13"
            ),
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = false)
@Composable
fun StudentSpaceLockerCardPendingPreview() {
    ParikshaProLibraryTheme {
        StudentSpaceLockerCard(
            allocation = StudentSpaceLockerAllocationRM(
                officeName = "Andh Library",
                lockerNumber = "17",
                pendingChange = StudentSpacePendingLockerChangeRM(
                    lockerNumber = "53"
                )
            ),
            modifier = Modifier.padding(16.dp)
        )
    }
}
