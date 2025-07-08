package com.parikshapro.library.types.datetime

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


/**
 * Created by Niraj on 7/07/2025
 */
data class DateTimeEntity(val hour: Int, val minute: Int, val second: Int = 0) {

    companion object{
        fun fromDto(formattedText: String?) :DateTimeEntity? {
            if(formattedText==null){
                return null;
            }

            // return DateTimeEntity
            return try {
                val parts = formattedText.split(":")
                if (parts.size < 2) return null

                val hour = parts[0].toIntOrNull() ?: return null
                val minute = parts[1].toIntOrNull() ?: return null

                DateTimeEntity(hour = hour, minute = minute)
            } catch (e: Exception) {
                null
            }

        }
    }



    fun timeToMinutes(): Int = hour * 60 + minute

    fun toFormattedTime(): String {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
        }
        val fmt = SimpleDateFormat("h:mm a", Locale.getDefault())
        return fmt.format(cal.time)
    }

    fun toFormattedDtoTime(): String {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
        }
        val fmt = SimpleDateFormat("hh:mm", Locale.getDefault())
        return fmt.format(cal.time)
    }
}