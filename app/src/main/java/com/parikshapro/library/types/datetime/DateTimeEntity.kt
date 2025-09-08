package com.parikshapro.library.types.datetime

import timber.log.Timber
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


/**
 * Created by Niraj on 7/07/2025
 */
data class DateTimeEntity(val hour: Int, val minute: Int, val second: Int = 0) :
    Comparable<DateTimeEntity> {

    companion object {
        fun fromDto(formattedText: String?): DateTimeEntity? {
            if (formattedText == null) {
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
        val fmt = SimpleDateFormat("hh:mm a", Locale.getDefault())
        return fmt.format(cal.time)
    }

    fun toFormattedDtoTime(): String {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
        }

        Timber.d("toFormattedDtoTime: ${hour} ${minute}")
        val fmt = SimpleDateFormat("HH:mm", Locale.getDefault())
        return fmt.format(cal.time)
    }

    override fun compareTo(other: DateTimeEntity): Int {
        return toSeconds().compareTo(other.toSeconds())
    }

    fun toSeconds(): Int {
        return hour * 3600 + minute * 60 + second
    }

    fun toMinutes(): Int {
        return hour * 3600 + minute * 60
    }
}