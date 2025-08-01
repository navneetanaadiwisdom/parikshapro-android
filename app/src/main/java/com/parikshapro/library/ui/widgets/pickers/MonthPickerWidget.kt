package com.parikshapro.library.ui.widgets.pickers

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.parikshapro.library.data.DataConstants.Common.MONTHS_LABELS
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.seats.box.SeatBoxWidget
import com.parikshapro.library.ui.sections.seats.box.SeatVisualState
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import timber.log.Timber
import java.util.Calendar
import kotlin.ranges.downTo


/**
 * Created by Niraj on 31-07-2025
 */
@Composable
fun MonthPickerWidget(
    modifier: Modifier = Modifier,
    selectedMonth: Int? = null,
    onMonthSelected: (Int?) -> Unit = {}
) {

    val months = (1..12).toList()
    val listState = rememberLazyListState()

    var selectedMonthCalc by remember(selectedMonth) {
        mutableStateOf(selectedMonth)
    }

    LaunchedEffect(Unit) {
        val index = months.indexOf(selectedMonth).coerceAtLeast(0)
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
                "Select Month",
                style = TdResTextStyles.h5Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            TextButton(onClick = {
                onMonthSelected(selectedMonthCalc)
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

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.SpaceAround,
            horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp20),
//            userScrollEnabled = false,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            months.forEach { month ->
                item {
                    /* val state = when {
                         selectedSeat == seatNumber -> SeatVisualState.SELECTED
                         allocatedSeats.contains(seatNumber) -> SeatVisualState.ALLOCATED
                         restrictForSelectedSeat != null && seatNumber != restrictForSelectedSeat -> SeatVisualState.DiSABLED
                         else -> SeatVisualState.AVAILABLE
                     }*/

                    val isSelected = month == selectedMonthCalc

                    Box(
                        modifier = Modifier
                            .padding(vertical = 10.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(
                                if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.3f) else Color.Transparent,
                                shape = RoundedCornerShape(24.dp)
                            )
                            .border(
                                width = 1.dp,
                                color = if (isSelected) Color.Transparent else MaterialTheme.colorScheme.onSurface.copy(
                                    alpha = 0.2f
                                ),
                                shape = RoundedCornerShape(24.dp)
                            )
                            .clickable(onClick = {
                                Timber.d("MonthPickerWidget: ${month} ${selectedMonthCalc}")
                                selectedMonthCalc = if (month == selectedMonthCalc) {
                                    null
                                } else {
                                    month
                                }
                            })
                            .padding(horizontal = 12.dp, vertical = 16.dp)

                    ) {

                        Text(
                            modifier = Modifier.align(Alignment.Center),
                            text = MONTHS_LABELS[month - 1],
                            style = TdResTextStyles.h6,
//                            fontSize = if (isSelected) 24.sp else 18.sp,
//                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) TdResColors.blendColors(
                                MaterialTheme.colorScheme.onSurface.copy(
                                    0.5f
                                ), MaterialTheme.colorScheme.primary
                            ) else MaterialTheme.colorScheme.onSurface,
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .clickable { onYearSelected(month) }
//                                .padding(vertical = 8.dp),
                            textAlign = TextAlign.Center
                        )
                    }


                }
            }
        }


        /* LazyColumn(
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
                 val isSelected = year == selectedMonth
                 Text(
                     text = year.toString(),
                     fontSize = if (isSelected) 24.sp else 18.sp,
                     fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                     color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                     modifier = Modifier
                         .fillMaxWidth()
                         .clickable { onYearSelected(year) }
                         .padding(vertical = 8.dp),
                     textAlign = TextAlign.Center
                 )
             }
         }*/
    }
}


@Preview()
@Composable
fun MonthPickerWidgetPreview() {


    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        MonthPickerWidget(
            modifier = Modifier.height(300.dp),
            selectedMonth = 3
        )
    }
}
