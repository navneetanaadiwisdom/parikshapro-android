package com.parikshapro.library.types.datetime

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


/**
 * Created by Niraj on 7/07/2025
 */
data class DateTimeEntity(val hour: Int, val minute: Int, val second: Int = 0) {


    fun timeToMinutes(): Int = hour * 60 + minute

    fun toFormattedTime(): String {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
        }
        val fmt = SimpleDateFormat("h:mm a", Locale.getDefault())
        return fmt.format(cal.time)
    }
}