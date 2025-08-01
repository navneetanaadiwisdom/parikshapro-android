package com.parikshapro.library.ui.widgets.pickers

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.office.OfficeSelectorScreen
import com.parikshapro.library.ui.sections.office.OfficeSelectorUiState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import java.time.LocalDate
import java.util.Calendar


/**
 * Created by Niraj on 31-07-2025
 */
@Composable
fun YearPickerWidget(
    modifier: Modifier = Modifier,
    latestYear: Int? = null,
    oldestYear: Int? = null,
    selectedYear: Int? = null,
    onYearSelected: (Int) -> Unit = {}
) {
    val latestYearCalc = latestYear ?: Calendar.getInstance().get(Calendar.YEAR)
    val oldestYearCalc = oldestYear ?: (latestYearCalc - 30)
    val years = (latestYearCalc downTo oldestYearCalc).toList()
    val listState = rememberLazyListState()

    var selectedYearCalc by remember(selectedYear) {
        mutableIntStateOf(selectedYear ?: Calendar.getInstance().get(Calendar.YEAR))
    }

    LaunchedEffect(Unit) {
        val index = years.indexOf(selectedYear).coerceAtLeast(0)
        listState.scrollToItem(index)
    }

    Column(
        modifier = modifier
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Select Year",
                style = TdResTextStyles.h5Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            TextButton(onClick = {
                onYearSelected(selectedYearCalc)
//                scope.launch { sheetState.hide(); onDone() }
            }) {
                Text(
                    "Done",
                    color = TdResColors.blendColors(
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                        MaterialTheme.colorScheme.primary
                    ),
                    style = TdResTextStyles.button
                )
            }
        }


        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
//            .padding(horizontal = 12.dp)
                .padding(horizontal = 12.dp),

            verticalArrangement = Arrangement.spacedBy(6.dp),
            state = listState,
            contentPadding = PaddingValues(vertical = 32.dp),
        ) {
            items(years) { year ->
                val isSelected = year == selectedYearCalc
                Text(
                    text = year.toString(),
                    fontSize = if (isSelected) 24.sp else 18.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedYearCalc = year }
                        .padding(vertical = 8.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}


@Preview()
@Composable
fun YearPickerWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        YearPickerWidget(
            modifier = Modifier.height(300.dp),
            selectedYear = 2023
        )
    }
}
