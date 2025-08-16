package com.parikshapro.library.ui.sections.shifts.selector

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 16-08-2025
 */
@Composable
fun ShiftSelectorItemWidget(
    entity: ShiftRM?,
    isSelected: Boolean = false,
    onSelected: (Boolean) -> Unit = {}
) {



    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(
                MaterialTheme.colorScheme.onSurface.copy(
                    alpha = 0.04f
                )
            )
            .clickable { onSelected(!isSelected) }
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Checkbox(
            checked = isSelected,
            onCheckedChange = { onSelected(!isSelected) },
            colors = CheckboxDefaults.colors(checkedColor = TdResColors.ParikshaProGreen.copy(alpha = 0.5f))
        )
        Spacer(Modifier.width(8.dp))
        if(entity!=null)
        Text(
            "${entity.startTime} – ${entity.endTime}",
            style = TdResTextStyles.h5,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}


@Preview()
@Composable
fun ShiftSelectorItemWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            ShiftSelectorItemWidget(
                entity = DummyDataShift.SHIFTS.first()
            )

            ShiftSelectorItemWidget(
                entity = DummyDataShift.SHIFTS.first(),
                isSelected = true
            )
        }
    }
}