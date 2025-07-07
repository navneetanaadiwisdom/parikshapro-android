package com.parikshapro.library.ui.widgets.inputs

import android.app.TimePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import com.parikshapro.library.R
import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import timber.log.Timber
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


/**
 * Created by Niraj on 7/07/2025
 */
@Composable
fun TdTimePickerField(
    modifier: Modifier,
    label: String,
    value: DateTimeEntity?,
    onValueChange: (DateTimeEntity) -> Unit
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    val hour = value?.hour ?: calendar.get(Calendar.HOUR_OF_DAY)
    val minute = value?.minute ?: calendar.get(Calendar.MINUTE)

    val timeString = value?.toFormattedTime() ?: "--:--"
    TdOutlinedTextField(
        modifier = modifier.clickable
        {
            Timber.d("TimePickerDialog")
            TimePickerDialog(
                context,
                { _, selectedHour, selectedMinute ->
                    onValueChange(DateTimeEntity(selectedHour, selectedMinute))
                },
                hour,
                minute,
                false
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
            Icon(painterResource(R.drawable.ic_if_clock), contentDescription = null)
        },
        keyboardOptions = null,
        enabled = false
    )

    /* OutlinedTextField(
     value = timeString,
     onValueChange =
     {},
     readOnly = true,
     label =
     { Text(label) },
     trailingIcon =
     {
         Icon(Icons.Default.AccessTime, contentDescription = null)
     },
     modifier = Modifier
     .weight(1f)
     .clickable
     {
         TimePickerDialog(
             context,
             { _, selectedHour, selectedMinute ->
                 onTimeSelected(DateTimeEntity(selectedHour, selectedMinute))
             },
             hour,
             minute,
             false
         ).show()
     }
     )*/
}
