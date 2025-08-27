package com.parikshapro.library.ui.sections.lockers.filters

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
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
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.checkbox.CheckboxMiniWidget


/**
 * Created by Niraj on 27-08-2025
 */
@Composable
fun LockerFilterToggleWidget (
    modifier: Modifier = Modifier,

    showFilter: Boolean =  true,
    selectedFilter: LockerFilterOption,
    onFilterChanged: (LockerFilterOption) -> Unit ={},
//    isUnifiedView: Boolean = false,
//    onViewToggle: (Boolean) -> Unit = {},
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
                CheckboxMiniWidget("All", selectedFilter == LockerFilterOption.ALL) {
                    onFilterChanged(LockerFilterOption.ALL)
                }
                CheckboxMiniWidget("Available", selectedFilter == LockerFilterOption.AVAILABLE) {
                    onFilterChanged(LockerFilterOption.AVAILABLE)
                }
                CheckboxMiniWidget("Filled", selectedFilter == LockerFilterOption.ALLOCATED) {
                    onFilterChanged(LockerFilterOption.ALLOCATED)
                }

            }
        }else {

            Spacer(modifier.width(2.dp))

//            IconButton() {  }

        }

        // Unified / Split View Toggle
       /* ViewToggle(
            isUnified = isUnifiedView,
            onToggle = onViewToggle
        )*/
    }
}

@Preview()
@Composable
fun LockerFilterToggleWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }

    val student = DummyDataStudent.STUDENT
    ParikshaProLibraryTheme(
        darkTheme = true,

        dynamicColor = false,
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
            LockerFilterToggleWidget(
                selectedFilter = LockerFilterOption.AVAILABLE
            )

            LockerFilterToggleWidget(
                selectedFilter = LockerFilterOption.ALL
            )

            LockerFilterToggleWidget(
                selectedFilter = LockerFilterOption.ALL,
                showFilter = false
            )

        }
    }
}