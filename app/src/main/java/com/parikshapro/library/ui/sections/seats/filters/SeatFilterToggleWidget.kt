package com.parikshapro.library.ui.sections.seats.filters

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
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
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.buttons.CloseButtonWidget


/**
 * Created by Niraj on 19-07-2025
 */
@Composable
fun SeatFilterToggleWidget(
    modifier: Modifier = Modifier,

    showFilter: Boolean =  true,
    selectedFilter: SeatFilterOption,
    onFilterChanged: (SeatFilterOption) -> Unit ={},
    isUnifiedView: Boolean = false,
    onViewToggle: (Boolean) -> Unit = {},
    leadingHeader: @Composable (() -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        leadingHeader?.let{
            it()
        }

        if(showFilter) {
            // Seat Filter Options (All, Available, Filled)
            FlowRow(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterVertically)
            ) {
                FilterChip("All", selectedFilter == SeatFilterOption.ALL) {
                    onFilterChanged(SeatFilterOption.ALL)
                }
                FilterChip("Available", selectedFilter == SeatFilterOption.AVAILABLE) {
                    onFilterChanged(SeatFilterOption.AVAILABLE)
                }
                FilterChip("Filled", selectedFilter == SeatFilterOption.ALLOCATED) {
                    onFilterChanged(SeatFilterOption.ALLOCATED)
                }

            }
        }else {

            Spacer(modifier.width(2.dp))

//            IconButton() {  }

        }

        // Unified / Split View Toggle
        ViewToggle(
            isUnified = isUnifiedView,
            onToggle = onViewToggle
        )
    }
}

@Composable
fun FilterChip(

    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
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
                .background(if (checked) Color(0xFFFF5C83) else Color.Transparent)
                .let { if (!checked) it.border(1.dp, MaterialTheme.colorScheme.onSurface, RoundedCornerShape(4.dp)) else it }
//                .border(1.dp, MaterialTheme.colorScheme.onSurface, RoundedCornerShape(4.dp))
            ,
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = label,
            color = MaterialTheme.colorScheme.onSurface,
            style = TdResTextStyles.h6
        )
    }
}

@Composable
fun ViewToggle(
    isUnified: Boolean,
    onToggle: (Boolean) -> Unit
) {

    val selectedColor = TdResColors.blendColors(MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
        MaterialTheme.colorScheme.secondary)
    val borderColor = MaterialTheme.colorScheme.secondary
    val iconColor = TdResColors.blendColors(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
        MaterialTheme.colorScheme.secondary)

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
//            .height(36.dp)
            .wrapContentWidth()
    ) {
        // Unified View
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp))
                .background(if (isUnified) selectedColor else Color.Transparent)
                .clickable { onToggle(true) }
                .padding(horizontal = 12.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painterResource(R.drawable.ic_if_box), // Replace with your own icon
                contentDescription = "Unified View",
                tint = iconColor,
                modifier = Modifier.size(20.dp)
            )
        }

        // Split View
        Box(
            modifier = Modifier

                .clip(RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp))
                .background(if (!isUnified) selectedColor else Color.Transparent)
                .clickable { onToggle(false) }
                .padding(horizontal = 12.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painterResource(R.drawable.ic_if_row_vertical), // Replace with your own icon
                contentDescription = "Split View",
                tint = iconColor,
                modifier = Modifier.size(20.dp)
            )
        }
    }


}

@Preview()
@Composable
fun SeatFilterToggleWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            SeatFilterToggleWidget(
                selectedFilter = SeatFilterOption.AVAILABLE
            )

            SeatFilterToggleWidget(
                selectedFilter = SeatFilterOption.ALL
            )

            SeatFilterToggleWidget(
                selectedFilter = SeatFilterOption.ALL,
                showFilter = false
            )

        }
    }
}