package com.parikshapro.library.ui.pages.students.parts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate


/**
 * Created by Niraj on 11/07/2025
 */
@Composable
fun StudentDetailsHeaderCard(student: StudentRM, modifier: Modifier = Modifier) {
    Row(
        modifier ,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            TdResDimens.dp12
        )
    ) {
        val fullName = student.getFirstAndLastName().trim()
        val avatarName = fullName.ifBlank { student.emailId.orEmpty() }
        StudentAvatarWidget(
            photoPath = student.photoPath,
            size = TdResDimens.dp96,
            name = avatarName
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
        ) {
            if (fullName.isNotBlank()) {
                Text(
                    fullName,
                    style = TdResTextStyles.h4Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            val contactInfo = listOfNotNull(
                student.contact?.takeIf { it.isNotBlank() },
                student.emailId?.takeIf { it.isNotBlank() }
            ).joinToString(", ")
            if (contactInfo.isNotBlank()) {
                Text(
                    contactInfo,
                    style = TdResTextStyles.h5,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
            val joinedDate = student.registrationDate.fromIsoToDateOrNull()?.readableDate()
            if (joinedDate != null) {
                Text(
                    "Joined: $joinedDate",
                    style = TdResTextStyles.h6Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }

}

@Preview()
@Composable
fun StudentDetailsHeaderCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentDetailsHeaderCard(
                student = DummyDataStudent.STUDENT
            )

        }
    }
}