package com.parikshapro.library.ui.pages.students.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.EditButtonWidget
import com.parikshapro.library.ui.widgets.info.InfoRow
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import com.parikshapro.library.utils.orDash


/**
 * Created by Niraj on 16/07/2025
 */
@Composable
fun StudentInfoCard(
    modifier: Modifier = Modifier, student: StudentRM?, isForEdit: Boolean = false, onEdit: () -> Unit = {}
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
    ) {

        if (isForEdit) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Basic Info",
                    modifier = Modifier.weight(1f),
                    style = TdResTextStyles.h4Medium, color = MaterialTheme.colorScheme.onSurface
                )
                EditButtonWidget(
                    onClick = onEdit
                )
            }
        }
        if(student!=null) {

            StudentDetailsHeaderCard(
                student = student, modifier = Modifier
                    .fillMaxWidth()
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(TdResDimens.dp20))
                .background(
                    color = MaterialTheme.colorScheme.surface
                ) // Round top corners
                .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
        ) {


            Spacer(modifier = Modifier.height(2.dp))

            InfoRow(label = "Email", value = student?.emailId.orDash())
            InfoRow(
                label = "Phone",
                value = student?.contact.orDash()
            )
            if (student?.sameAsContact()==true && student.whatsAppContact?.isNotBlank() == true) {
                InfoRow(
                    label = "Whatsapp",
                    value = student.whatsAppContact.orDash()
                )
            }
            InfoRow(
                label = "Exam",
                value = student?.exam.orDash()
            )

            InfoRow(
                label = "Gender",
                value = student?.gender.orDash()
            )

            InfoRow(
                label = "Blood",
                value = student?.bloodGroup.orDash()
            )

            InfoRow(
                label = "Joined",
                value = student?.registrationDate.fromIsoToDateOrNull()?.readableDate().orDash()
            )


        }
    }

}

@Preview()
@Composable
fun StudentInfoCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentInfoCard(
                student = DummyDataStudent.STUDENT
            )

            StudentInfoCard(
                student = DummyDataStudent.STUDENT,
                isForEdit = true
            )

        }
    }
}