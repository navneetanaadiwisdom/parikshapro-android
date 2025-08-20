package com.parikshapro.library.ui.widgets.filters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.pickers.DateRangePickerDialog
import com.parikshapro.library.utils.UtilDate.readableDate
import java.util.Calendar
import java.util.Date


/**
 * Created by Niraj on 19-08-2025
 */
@Composable
fun FilterDateRangeButtonWidget(
    modifier: Modifier = Modifier,
    defaultLabel: String = "Select Date Range",
    color: Color = MaterialTheme.colorScheme.onSurface,
    startDate: Date? = null,
    endDate: Date? = null,
    onDateRangeChange: (start: Date, end: Date) -> Unit = { start, end -> }
) {
    val calendarStart = Calendar.getInstance()
    if (startDate != null) calendarStart.time = startDate

    val calendarEnd = Calendar.getInstance()
    if (endDate != null) calendarEnd.time = endDate

    val formattedRange = if (startDate != null && endDate != null) {
        "${startDate.readableDate()} - ${endDate.readableDate()}"
    } else null

    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        DateRangePickerDialog(
            startDate = startDate?.time,
            endDate = endDate?.time,
            onDismiss = { showDialog = false },
            onConfirm = { startMillis, endMillis ->
                if (startMillis != null && endMillis != null) {
                    val start = Date(startMillis)
                    val end = Date(endMillis)
                    onDateRangeChange(start, end)
                }
                showDialog = false
            }
        )
    }

    FiltersButtonWidget(
        modifier =
            modifier,

        isClearable = true,
        defaultLabel = defaultLabel,
        selectedLabel = formattedRange,
        color = color,
        trailingIcon = {
            Icon(
                painterResource(id = R.drawable.ic_if_calendar_2),
                modifier = Modifier.size(20.dp),
                contentDescription = null,
                tint = color

            )
        },
        onClickRemove = {
//                            onRemoveShift.invoke(shift)
        }
    ) {
        showDialog = true
    }

}


@Preview()
@Composable
fun FilterDateRangePickerPreview() {


    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Column(

            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FilterDateRangeButtonWidget(
                modifier = Modifier.fillMaxWidth()
            )
            FilterDateRangeButtonWidget(
                startDate = Date(1717170600000),
                endDate = Date(1722297000000)
            )
        }
    }
}