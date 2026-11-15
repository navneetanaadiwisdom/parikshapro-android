package com.parikshapro.library.ui.owner.pages.students.joining_requests.parts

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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.branch.owner.OWJoinLibraryRequestRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.AlertNoButton
import com.parikshapro.library.ui.widgets.buttons.AlertOkButton
import com.parikshapro.library.ui.widgets.chips.SuggestionChipWidget
import com.parikshapro.library.ui.widgets.v2.buttons.SolidButtonV2Widget
import com.parikshapro.library.ui.widgets.v2.buttons.SolidMiniButtonV2Widget

/**
 * Created by Niraj Agent on 26-08-2026
 */

@Composable
fun OWStudentJoiningRequestAlerts(
    successRequest: OWJoinLibraryRequestRM? = null,
    rejectRequest: OWJoinLibraryRequestRM? = null,
    onConfirmReject: () -> Unit = {},
    onOpenStudent: (Int) -> Unit = {},
    onDismiss: () -> Unit = {}
) {
    if (successRequest != null) {
        OWStudentJoiningRequestSuccessDialog(
            request = successRequest,
            onOpenStudent = onOpenStudent,
            onDismiss = onDismiss
        )
    }

    if (rejectRequest != null) {
        AlertDialog(
            onDismissRequest = onDismiss,
            confirmButton = {
                AlertOkButton(
                    label = "Reject",
                    onClick = onConfirmReject
                )
            },
            dismissButton = {
                AlertNoButton(
                    label = "Cancel",
                    onClick = onDismiss
                )
            },
            title = { Text("Reject Joining Request") },
            text = {
                Column {
                    SuggestionChipWidget(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        label = rejectRequest.displayStudent?.getFirstAndLastName() ?: "",
                        primaryColor = MaterialTheme.colorScheme.primary,
                        onClick = {}
                    )
                    Text(
                        "Are you sure you want to reject this joining request?",
                        style = TdResTextStyles.p1
                    )
                }
            }
        )
    }
}

@Composable
private fun OWStudentJoiningRequestSuccessDialog(
    request: OWJoinLibraryRequestRM,
    onOpenStudent: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        OWStudentJoiningRequestSuccessContent(
            request = request,
            onOpenStudent = onOpenStudent,
            onGoBack = onDismiss
        )
    }
}

@Composable
private fun OWStudentJoiningRequestSuccessContent(
    request: OWJoinLibraryRequestRM,
    onOpenStudent: (Int) -> Unit,
    onGoBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val student = request.displayStudent

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = TdResColors.blendColors(
            MaterialTheme.colorScheme.onSurface.copy(0.02f),
            MaterialTheme.colorScheme.background
        )
    ) {
        Column(
            modifier = Modifier.padding(TdResDimens.dp12),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp20)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
            ) {
                // Top Icon
                Box(
                    modifier = Modifier
                        .size(TdResDimens.dp48)
                        .background(TdResColors.StateGreen, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_tick_square), // Use tick square as per design
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(TdResDimens.dp24)
                    )
                }

                Text(
                    text = "The student has been accepted.",
                    style = TdResTextStyles.h5Medium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Student Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        MaterialTheme.colorScheme.surface.copy(alpha = 0.74f),
                        RoundedCornerShape(TdResDimens.dp24)
                    )
                    .border(
                        width = TdResDimens.dp1,
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(TdResDimens.dp24)
                    )
                    .padding(TdResDimens.dp16),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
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

                    val approvedStudentId = request.student?.id
                    SolidMiniButtonV2Widget(
                        label = "Open",
                        colorPrimary = TdResColors.ParikshaProPurple.copy(alpha = 0.1f),
                        colorText = TdResColors.ParikshaProPurple,
                        enabled = approvedStudentId != null,
                        onClick = { approvedStudentId?.let { onOpenStudent(it) } }
                    )
                }

                Spacer(modifier = Modifier.height(TdResDimens.dp24))

                SolidButtonV2Widget(
                    label = "Go back",
                    onClick = onGoBack,
                    modifier = Modifier.padding(horizontal = TdResDimens.dp24),
                    colorPrimary = TdResColors.ParikshaProPurple,
                    enabled = true
                )
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
fun OWStudentJoiningRequestSuccessDialogPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        Box(Modifier.padding(TdResDimens.dp24)) {
            OWStudentJoiningRequestSuccessContent(
                request = OWJoinLibraryRequestRM(
                    id = 1,
                    student = DummyDataStudent.STUDENT.copy(
                        firstName = "Sonu",
                        lastName = "Nigam",
                        emailId = "nigam@gmail.com",
                        contact = "8581816866"
                    )
                ),
                onOpenStudent = {},
                onGoBack = {}
            )
        }
    }
}
