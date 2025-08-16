package com.parikshapro.library.ui.sections.office.selector

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataOffice
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.shifts.selector.ShiftSelectorItemWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 16-08-2025
 */
@Composable
fun OfficeSelectorItemWidget (
    entity: OfficeRM?,
    isSelected: Boolean = false,
    onSelected: (OfficeRM?) -> Unit = {}
) {

    val bgColor =
        if (isSelected) TdResColors.ParikshaProGreen.copy(alpha = 0.1f) else MaterialTheme.colorScheme.onSurface.copy(
            alpha = 0.04f
        )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable { onSelected(if(isSelected) null else entity) }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(entity?.name ?: "", style = TdResTextStyles.h5, color = MaterialTheme.colorScheme.onSurface)
            if (isSelected) {
                Icon(Icons.Default.Check, contentDescription = null)
            }
        }
    }

    /*Row(
    verticalAlignment = Alignment.CenterVertically,
    modifier = Modifier
    .clip(RoundedCornerShape(12.dp))
    .background(Color(0xFFF8F8F8))
    .clickable { onClick() }
    .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Checkbox(
            checked = isSelected,
            onCheckedChange = { onClick() },
            colors = CheckboxDefaults.colors(checkedColor = Color(0xFF8AE48D))
        )
        Spacer(Modifier.width(8.dp))
        Text(
            "${shift.startTime} – ${shift.endTime}",
            style = MaterialTheme.typography.bodyMedium
        )
    }*/
}


@Preview()
@Composable
fun OfficeSelectorItemWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            OfficeSelectorItemWidget(
                entity = DummyDataOffice.OFFICE
            )
            OfficeSelectorItemWidget(
                entity = DummyDataOffice.OFFICE,
                isSelected = true
            )

        }
    }
}