package com.parikshapro.library.ui.owner.pages.lockers.requests.parts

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
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.branch.owner.OWLockerRequestRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.MiniButtonWidget

/**
 * Created by Niraj Agent on 18-09-2026
 */
@Composable
fun OWLockerRequestItem(
    request: OWLockerRequestRM,
    modifier: Modifier = Modifier,
    onApprove: () -> Unit = {},
    onReject: () -> Unit = {},
    onChangeLocker: () -> Unit = {},
) {
    val student = request.student
    val isRemove = request.requestType == "REMOVE"

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(color = MaterialTheme.colorScheme.surface)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                shape = RoundedCornerShape(TdResDimens.dp20)
            )
    ) {
        // Student Info Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(TdResDimens.dp12)
                .background(
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f),
                    shape = RoundedCornerShape(TdResDimens.dp16)
                )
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

        // Current Locker Info (if applicable)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp8)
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

            Spacer(modifier = Modifier.height(TdResDimens.dp8))

            Text(
                text = "Andh Library",
                style = TdResTextStyles.h6Medium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(TdResDimens.dp8))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(TdResDimens.dp28)
                        .background(color = TdResColors.CameraBlue, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${if (isRemove) request.currentLockerNumber ?: "" else request.requestedLockerNumber ?: ""}",
                        style = TdResTextStyles.buttonSmall,
                        color = Color.White
                    )
                }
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

        HorizontalDivider(
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
            modifier = Modifier.padding(vertical = TdResDimens.dp8)
        )

        // Waiting For Approval Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(TdResDimens.dp12)
                .background(
                    color = (if (isRemove) TdResColors.StateErrorRed else TdResColors.ParikshaProPurple).copy(
                        alpha = 0.03f
                    ),
                    shape = RoundedCornerShape(TdResDimens.dp16)
                )
                .border(
                    width = 1.dp,
                    color = (if (isRemove) TdResColors.StateErrorRed else TdResColors.ParikshaProPurple).copy(
                        alpha = 0.1f
                    ),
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

                Row(horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp8)) {
                    TextButton(
                        onClick = onReject,
                        modifier = Modifier.height(TdResDimens.dp24),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(
                            text = "Reject",
                            style = TdResTextStyles.buttonSmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                        )
                    }

                    MiniButtonWidget(
                        label = if (isRemove) "Remove" else "Confirm",
                        color = if (isRemove) TdResColors.StateErrorRed else TdResColors.ParikshaProPurple,
                        onClick = onApprove
                    )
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
                        text = "Requested to remove the locker.",
                        style = TdResTextStyles.p2,
                        color = TdResColors.StateErrorRed
                    )
                }
            } else {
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
                        .clickable { onChangeLocker() }
                        .padding(TdResDimens.dp12),

                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Common Library",
                            style = TdResTextStyles.p2.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(TdResDimens.dp4))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .height(24.dp)
                                    .width(32.dp)
                                    .border(1.dp, Color.Black.copy(0.4f), RoundedCornerShape(6.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${request.requestedLockerNumber ?: ""}",
                                    style = TdResTextStyles.buttonSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                    IconButton(onClick = onChangeLocker, modifier = Modifier.size(TdResDimens.dp24)) {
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

@Preview(showBackground = true)
@Composable
fun OWLockerRequestItemChangePreview() {
    ParikshaProLibraryTheme {
        OWLockerRequestItem(
            request = OWLockerRequestRM(
                id = 1,
                requestType = "CHANGE",
                requestedLockerNumber = 19,
                student = DummyDataStudent.STUDENT
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun OWLockerRequestItemRemovePreview() {
    ParikshaProLibraryTheme {
        OWLockerRequestItem(
            request = OWLockerRequestRM(
                id = 2,
                requestType = "REMOVE",
                currentLockerNumber = 18,
                student = DummyDataStudent.STUDENT
            )
        )
    }
}

