package com.parikshapro.library.ui.sections.students.inputs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.graphicsLayer
import com.parikshapro.library.data.dummy.DummyDataPayment
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.sections.students.selector.StudentSelectorModal
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 26-07-2025
 */
@Composable
fun StudentInputField(

    forLocker: Boolean = false,
    onlyUnallocated: Boolean =  false,
    value: StudentRM? =  null,
    initialValueId: Int? = null,
    enabled: Boolean = true,

    onValueChange: (StudentRM?) -> Unit = { },
) {
    val showStudentSelector = remember { mutableStateOf(false) }

    if (showStudentSelector.value) {
        StudentSelectorModal(
            initialValueId==null,
            onlyUnallocated=onlyUnallocated,
            forLocker = forLocker,

            student = value,
            onDone = { selectedStudent ->
//                formState.value = formState.value.copy(studentId = selectedStudent?.id)
                onValueChange.invoke(selectedStudent)
                showStudentSelector.value = false
            },
            dismissTouchOutside = {
                showStudentSelector.value = false

            }
        )
    }
    val isInteractionEnabled = enabled && initialValueId == null
    OutlinedCard(
        modifier = Modifier.fillMaxWidth()
            .clickable(enabled = isInteractionEnabled) {  showStudentSelector.value = true }
            .graphicsLayer { alpha = if (enabled) 1f else 0.38f },
        RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            if (value != null) {
                StudentAvatarWidget(
                    size = 40.dp,
                    photoPath = value?.photoPath,
                    name = value?.getFullName()
                )
            }
            Column(Modifier.weight(1f)) {
                Text(
                    text = value?.getFirstAndLastName() ?: "Select Student",
                    style = MaterialTheme.typography.titleMedium
                )
                value?.let {
                    Text(it.getContactInfo(), style = MaterialTheme.typography.bodySmall)
                }
            }
            if(isInteractionEnabled) {
                IconButton(onClick = {
                    showStudentSelector.value = true
                }) {
                    Icon(
                        Icons.Default.KeyboardArrowDown,
                        contentDescription = "Refresh Student"
                    )
                }
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
fun StudentInputFieldPreview() {
    var state = remember {
        mutableStateOf(DummyDataPayment.FORM_EDIT)
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Column(

            modifier = Modifier
                .fillMaxWidth()
                ,
        ) {
            StudentInputField()
        }

    }
}