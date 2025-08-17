package com.parikshapro.library.ui.sections.students.selector.item

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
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
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.FilterIconBadgeWidget


/**
 * Created by Niraj on 07-08-2025
 */
@Composable
fun StudentSelectorItem(entity: StudentRM? = null,
                        selectedStudent: StudentRM?= null,
                        onSelected:(StudentRM?)-> Unit = {}) {
    val isSelected = entity == selectedStudent
    val bgColor =
        if (isSelected) TdResColors.ParikshaProGreen.copy(alpha = 0.1f) else MaterialTheme.colorScheme.onSurface.copy(
            alpha = 0.04f
        )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable { onSelected(entity) }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StudentAvatarWidget(
                size = 40.dp,
                photoPath = entity?.photoPath,
                name = entity?.getFullName()
            )
            Column(Modifier.weight(1f)) {
                Text(entity?.getFirstAndLastName() ?: "",
                style = TdResTextStyles.h5,
                    color = MaterialTheme.colorScheme.onSurface)

                Text(
                    entity?.getContactInfo() ?: "",
                    style = TdResTextStyles.h6,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f)
                )
            }
            if (isSelected) {
                Icon(Icons.Default.Check, contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface)
            }
        }
    }

}


@Preview()
@Composable
fun StudentSelectorItemPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(
            modifier = Modifier.defaultMinSize(64.dp),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12),
            horizontalAlignment = Alignment.Start
        ) {
            StudentSelectorItem(
                entity = DummyDataStudent.STUDENT

            )
            StudentSelectorItem(
                entity = DummyDataStudent.STUDENT,
                selectedStudent = DummyDataStudent.STUDENT

            )


        }
    }
}