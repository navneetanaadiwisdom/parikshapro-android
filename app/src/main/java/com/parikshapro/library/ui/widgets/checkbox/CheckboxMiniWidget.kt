package com.parikshapro.library.ui.widgets.checkbox

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.seats.filters.SeatFilterOption
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme


/**
 * Created by Niraj on 30-07-2025
 */
@Composable
fun CheckboxMiniWidget(
    label: String,
    checked: Boolean = false,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
    checkedBoxColor: Color  = MaterialTheme.colorScheme.secondary,
    checkedColor: Color  = MaterialTheme.colorScheme.surface,
    onCheckedChange: (Boolean) -> Unit = {}
) {
    Row(
    modifier = Modifier
    .clip(RoundedCornerShape(6.dp))
    .clickable { onCheckedChange(!checked) }
    .padding(horizontal = 8.dp, vertical = 4.dp),
    verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(16.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(if (checked) checkedBoxColor else Color.Transparent)
                .let { if (!checked) it.border(1.dp, textColor, RoundedCornerShape(4.dp)) else it }
//                .border(1.dp, MaterialTheme.colorScheme.onSurface, RoundedCornerShape(4.dp))
            ,
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = checkedColor,
                    modifier = Modifier.size(12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = label,
            color = textColor,
            style = TdResTextStyles.p2
        )
    }
}


@Preview()
@Composable
fun CheckboxMiniPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            CheckboxMiniWidget(
                label = "default"
            )

            CheckboxMiniWidget(label = "checked",
                checked = true
            )

        }
    }
}