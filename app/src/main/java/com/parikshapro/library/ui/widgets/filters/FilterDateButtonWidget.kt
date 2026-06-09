package com.parikshapro.library.ui.widgets.filters

import android.widget.DatePicker
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberDateRangePickerState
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
 * Created by Niraj on 25-08-2025
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterDateButtonWidget(
    modifier: Modifier = Modifier,
    defaultLabel: String = "Select Date",
    isCompact: Boolean = false,
    color: Color = MaterialTheme.colorScheme.onSurface,
    date: Date? = null,
    onDateChange: (date: Date) -> Unit = { }
) {

    val formattedDate = if (date != null) {
        "${date.readableDate()}"
    } else null


    val datePickerState = rememberDatePickerState(


    )

    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        DatePickerDialog(
            onDismissRequest = {
                showDialog = false
            },
            confirmButton = {
                TextButton(onClick = {

                    if (datePickerState.selectedDateMillis != null) {
                        onDateChange(Date(datePickerState.selectedDateMillis!!))
                    }


                    showDialog = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showDialog = false
                }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    FiltersButtonWidget(
        modifier =
            modifier,

        isClearable = true,
        isCompact = isCompact,
        defaultLabel = defaultLabel,
        selectedLabel = formattedDate,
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
fun FilterDateButtonWidgetPreview() {


    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Column(

            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FilterDateButtonWidget(
                modifier = Modifier.fillMaxWidth()
            )
            FilterDateButtonWidget(
                date = Date(1717170600000),
//                endDate = Date(1722297000000)
            )
        }
    }
}