package com.parikshapro.library.ui.owner.pages.students.joining_requests.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.v2.buttons.SolidMiniButtonV2Widget

/**
 * Created by Niraj Agent on 26-08-2026
 */
@Composable
fun OWJoiningRequestItem(
    request: OWJoinLibraryRequestRM,
    onAccept: () -> Unit,
    onReject: (OWJoinLibraryRequestRM) -> Unit
) {
    val student = request.displayStudent
    var expandedMenu by remember { mutableStateOf(false) }

    val controller = rememberOWJoiningRequestItemController(
        request = request,
        onReject = onReject
    )

    OWStudentJoiningRequestAlerts(
        rejectRequest = if (controller.forRejectDialog.value) request else null,
        onConfirmReject = controller.confirmReject,
        onDismiss = controller.cancel
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(MaterialTheme.colorScheme.surface)
            .padding(TdResDimens.dp12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        StudentAvatarWidget(
            photoPath = student?.photoPath,
            size = TdResDimens.dp48,
            name = student?.getFirstAndLastName(),
            isCircular = true
        )

        Spacer(modifier = Modifier.width(TdResDimens.dp12))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = student?.getFirstAndLastName()?:"",
                style = TdResTextStyles.h6Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = student?.getContactInfo()?:"",
                style = TdResTextStyles.p2,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }

        SolidMiniButtonV2Widget(
            label = "Accept",
            colorPrimary = TdResColors.ParikshaProPurple.copy(alpha = 0.1f),
            colorText = TdResColors.ParikshaProPurple,
            enabled = true,
            onClick = onAccept
        )

        Spacer(modifier = Modifier.width(TdResDimens.dp8))

        Box {
            IconButton(
                modifier = Modifier.size(32.dp),
                onClick = { expandedMenu = true }
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_more_circle),
                    contentDescription = "More",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }

            DropdownMenu(
                expanded = expandedMenu,
                onDismissRequest = { expandedMenu = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Reject") },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_if_trash_outlined),
                            contentDescription = "Reject",
                            modifier = Modifier.size(20.dp),
                            tint = MaterialTheme.colorScheme.error
                        )
                    },
                    onClick = {
                        expandedMenu = false
                        controller.tryReject()
                    }
                )
            }
        }
    }
}

@Preview()
@Composable
fun OWJoiningRequestItemPreview() {
    ParikshaProLibraryTheme(
        darkTheme = true,
        dynamicColor = false,
    ) {
        Box(modifier = Modifier.padding(TdResDimens.dp16)) {
            OWJoiningRequestItem(
                request = OWJoinLibraryRequestRM(
                    id = 1,
                    student = DummyDataStudent.STUDENT.copy(
                        firstName = "Sonu",
                        lastName = "Nigam",
                        emailId = "nigam@gmail.com",
                        contact = "8581816866"
                    )
                ),
                onAccept = {},
                onReject = {}
            )
        }
    }
}
