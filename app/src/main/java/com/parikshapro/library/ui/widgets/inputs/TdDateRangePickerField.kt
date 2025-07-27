package com.parikshapro.library.ui.widgets.inputs

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.pickers.DateRangePickerDialog
import com.parikshapro.library.utils.UtilDate
import com.parikshapro.library.utils.UtilDate.readableDate
import java.util.Calendar
import java.util.Date


/**
 * Created by Niraj on 26-07-2025
 */
@Composable
fun TdDateRangePickerField(
    modifier: Modifier = Modifier,
    label: String = "Allocation Period",
    startDate: Date? = null,
    endDate: Date? = null,
    onDateRangeChange: (start: Date, end: Date) -> Unit = { start, end -> }
) {
    val context = LocalContext.current
    val calendarStart = Calendar.getInstance()
    if (startDate != null) calendarStart.time = startDate

    val calendarEnd = Calendar.getInstance()
    if (endDate != null) calendarEnd.time = endDate

    val formattedRange = if (startDate != null && endDate != null) {
        "${startDate.readableDate()} - ${endDate.readableDate()}"
    } else "--"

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

    TdOutlinedTextField(
        modifier = modifier.clickable { showDialog = true },
        value = formattedRange,
        onValueChange = {},
        label = label,
        readOnly = true,
        trailingIcon = {
            Icon(
                painterResource(id = R.drawable.ic_if_calendar_2),
                contentDescription = null
            )
        },
        enabled = false, // so text is not editable
        colors = OutlinedTextFieldDefaults.colors(
            disabledTextColor = MaterialTheme.colorScheme.onSurface,
            disabledBorderColor = MaterialTheme.colorScheme.onSurface,
            disabledLabelColor = MaterialTheme.colorScheme.onSurface,
            disabledTrailingIconColor = MaterialTheme.colorScheme.onSurface,
        )
    )
}

@Composable
fun TdDateRangePickerFieldOld(
    modifier: Modifier = Modifier,
    label: String = "Allocation Period",
    startDate: Date? = null,
    endDate: Date? = null,
    onDateRangeChange: (start: Date, end: Date) -> Unit = { start, end -> }
) {
    val context = LocalContext.current
    val calendarStart = Calendar.getInstance()
    if (startDate != null) calendarStart.time = startDate

    val calendarEnd = Calendar.getInstance()
    if (endDate != null) calendarEnd.time = endDate

    val formattedRange = if (startDate != null && endDate != null) {
        "${startDate.readableDate()} - ${endDate.readableDate()}"
    } else "--"

    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        DatePickerDialog(
            context,
            { _, startYear, startMonth, startDay ->
                DatePickerDialog(
                    context,
                    { _, endYear, endMonth, endDay ->
                        val from = UtilDate.createDate(startYear, startMonth, startDay)
                        val to = UtilDate.createDate(endYear, endMonth, endDay)
                        onDateRangeChange(from, to)
                    },
                    calendarEnd.get(Calendar.YEAR),
                    calendarEnd.get(Calendar.MONTH),
                    calendarEnd.get(Calendar.DAY_OF_MONTH)
                ).show()
            },
            calendarStart.get(Calendar.YEAR),
            calendarStart.get(Calendar.MONTH),
            calendarStart.get(Calendar.DAY_OF_MONTH)
        ).show()
//        showDialog = false
    }

    TdOutlinedTextField(
        modifier = modifier.clickable { showDialog = true },
        value = formattedRange,
        onValueChange = {},
        label = label,
        readOnly = true,
        trailingIcon = {
            Icon(
                painterResource(id = R.drawable.ic_if_calendar_2),
                contentDescription = null
            )
        },
        enabled = false, // so text is not editable
        colors = OutlinedTextFieldDefaults.colors(
            disabledTextColor = MaterialTheme.colorScheme.onSurface,
            disabledBorderColor = MaterialTheme.colorScheme.onSurface,
            disabledLabelColor = MaterialTheme.colorScheme.onSurface,
            disabledTrailingIconColor = MaterialTheme.colorScheme.onSurface,
        )
    )
}



@Preview()
@Composable
fun TdDateRangePickerFieldPreview() {


    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Column(

            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TdDateRangePickerField()
            TdDateRangePickerField(
                startDate = Date(1717170600000),
                endDate = Date(1722297000000)
            )
        }
    }
}