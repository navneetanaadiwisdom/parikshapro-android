package com.parikshapro.library.ui.pages.students.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.EditButtonWidget
import com.parikshapro.library.ui.widgets.info.InfoRow
import com.parikshapro.library.utils.orDash


/**
 * Created by Niraj on 10/07/2025
 */
@Composable
fun StudentAddressCard(  modifier: Modifier = Modifier
    .fillMaxWidth(), student: StudentRM?,
                       isForEdit: Boolean = false,
                       onEdit: () -> Unit = {}) {

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(TdResDimens.dp20))
            .background(
                color = MaterialTheme.colorScheme.surface
            ) // Round top corners
            .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp20),
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Address",
                modifier = Modifier.weight(1f),
                style = TdResTextStyles.h5Medium, color = MaterialTheme.colorScheme.onSurface
            )
            if (isForEdit)
                EditButtonWidget(
                    onClick = onEdit
                )
        }


        Spacer(modifier = Modifier.height(2.dp))

        InfoRow(label = "Line", value = student?.address.orDash())
        InfoRow(
            label = "City",
            value = listOfNotNull(
                student?.city?.takeIf { it.isNotBlank() },
                student?.zipcode?.takeIf { it.isNotBlank() }
            ).joinToString(", ").ifBlank { "-" }
        )
        InfoRow(
            label = "State",
            value = listOfNotNull(
                student?.state?.takeIf { it.isNotBlank() },
                (student?.country?: DataConstants.Common.INDIA_LABEL).takeIf { it.isNotBlank() }
            ).joinToString(", ").ifBlank { "-" }
        )


    }

}

@Preview()
@Composable
fun StudentAddressCardPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            StudentAddressCard(
                student = DummyDataStudent.STUDENT
            )

            StudentAddressCard(
                student = DummyDataStudent.STUDENT,
                isForEdit = true
            )

        }
    }
}