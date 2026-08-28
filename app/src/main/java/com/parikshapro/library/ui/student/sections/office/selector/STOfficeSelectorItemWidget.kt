package com.parikshapro.library.ui.student.sections.office.selector

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.branch.student.STDummyDataOffice
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme

/**
 * Created by Niraj Agent on 27-08-2026
 */
@Composable
fun STOfficeSelectorItemWidget(
    entity: OfficeRM?,
    isSelected: Boolean = false,
    onSelected: (OfficeRM?) -> Unit = {}
) {
    val bgColor = if (isSelected) TdResColors.ParikshaProGreen.copy(alpha = 0.1f) 
                  else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable { onSelected(if (isSelected) null else entity) }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = entity?.name ?: "",
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (isSelected) {
                Icon(Icons.Default.Check, contentDescription = null, tint = TdResColors.StateGreen)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STOfficeSelectorItemWidgetPreview() {
    ParikshaProLibraryTheme(darkTheme = true) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            STOfficeSelectorItemWidget(entity = STDummyDataOffice.OFFICE_96)
            STOfficeSelectorItemWidget(entity = STDummyDataOffice.OFFICE_96, isSelected = true)
        }
    }
}
