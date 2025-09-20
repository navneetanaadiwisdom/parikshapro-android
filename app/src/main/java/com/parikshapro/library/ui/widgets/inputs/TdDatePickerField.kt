package com.parikshapro.library.ui.widgets.inputs

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.DummyDataSeatAllocation
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.ui.pages.allocations.seats.edit.forms.SeatAllocationFormWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.utils.UtilDate
import com.parikshapro.library.utils.UtilDate.readableDate
import timber.log.Timber
import java.util.Calendar
import java.util.Date


/**
 * Created by Niraj on 15/07/2025
 */
@Composable
fun TdDatePickerField (
    modifier: Modifier =  Modifier,
    label: String,
    value: Date?,
    onValueChange: (Date?) -> Unit
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()
    if(value!=null){
        calendar.time = value
    }

    val year =  calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH)

    val timeString = value?.readableDate() ?: "--:--"
    TdOutlinedTextField(
        modifier = modifier.clickable
        {
            Timber.d("TimePickerDialog")
            DatePickerDialog(
                context,
                { _,  year,  month, dayOfMonth->
                    onValueChange.invoke(
                        UtilDate.createDate(year,month+1,dayOfMonth)
                    )
                },
                year,
                month,
                dayOfMonth
            ).show()
        },
        colors = OutlinedTextFieldDefaults.colors(
            disabledTextColor = MaterialTheme.colorScheme.onSurface,
            disabledBorderColor = MaterialTheme.colorScheme.onSurface,
            disabledLabelColor = MaterialTheme.colorScheme.onSurface,
            disabledTrailingIconColor = MaterialTheme.colorScheme.onSurface,

            ),
        value = timeString,
        readOnly = true,
        onValueChange = {},
        label = label,

//        prefix = {
//            Text(text = "₹", style = TdResTextStyles.h4)
//        },
        trailingIcon = {
            if (value != null) {
                // show clear button
                IconButton(onClick = { onValueChange(null) }) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Clear Date"
                    )
                }
            } else {
                Icon(painterResource(R.drawable.ic_if_calendar_2), contentDescription = null)
            }
        },
        keyboardOptions = null,
        enabled = false
    )
}


@Preview(showBackground = true)
@Composable
fun TdDatePickerFieldPreview() {
    var state = remember {
        mutableStateOf(DummyDataSeatAllocation.FORM_EDIT)
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface
                ),
        ) {
            TdDatePickerField(label = "Date Picker",
                value = Date(), onValueChange ={})
        }

    }
}