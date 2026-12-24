package com.parikshapro.library.utils

import android.annotation.SuppressLint
import timber.log.Timber
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.TimeUnit

/**
 *Created by Niraj on 11-07-2025
 */
object UtilDate {

    /*fun getLocalizedPattern(template: String, locale: Locale): String {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR2) {
            DateFormat.getBestDateTimePattern(locale, template)
        } else {
            SimpleDateFormat(template, locale).toLocalizedPattern()
        }
    }*/
    private const val serverFormat = "yyyy-MM-dd'T'HH:mm:ss.SSSZ"
    const val FORMAT_MMM_D_YYYY = "MMM d, yyyy"

    @SuppressLint("ConstantLocale")
    val readableFormat = SimpleDateFormat(FORMAT_MMM_D_YYYY, Locale.getDefault())

    fun String?.fromIsoToDateOrNull(): Date? {
        if (this == null) return null
        return parseIsoDate(this)
    }

    fun Date?.toIsoStringOrNull(): String? {
        if (this == null) return null

        var sdf = SimpleDateFormat(serverFormat, Locale.getDefault())

        return try {
            val result = sdf.format(this)

//            format.parse(isoDateString)
            println("time : isoDate: ${this.toString()} date: ${result} ")
            return result
        } catch (e: Exception) {
            null
        }

    }

    fun Date?.readableDate(format: DateFormat = readableFormat): String? {

        this?.let {
            return format.format(it)
        }
        return null
    }

    fun parseIsoDate(isoDateString: String): Date? {
        val formats = listOf(
            "yyyy-MM-dd'T'HH:mm:ss.SSSXXX",
            "yyyy-MM-dd'T'HH:mm:ss.SSSZ"
        )
        for (format in formats) {
            try {
                val sdf = SimpleDateFormat(format, Locale.getDefault())
                sdf.timeZone = TimeZone.getTimeZone("IST")
                return sdf.parse(isoDateString)
            } catch (e: Exception) {
                // Continue to next format
            }
        }
        return null
    }

    fun formatUtc(date: Date): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        return sdf.format(date)
    }

    fun formatJsDate(date: Date): String {
        val sdf = SimpleDateFormat("EEE MMM dd yyyy HH:mm:ss 'GMT'Z (zzzz)", Locale.ENGLISH)
        sdf.timeZone = TimeZone.getDefault() // will print with your local TZ, e.g. +0530
        return sdf.format(date)
    }

    fun formatQueryDate(date: Date): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(date)
    }


    fun time(date: Date): String {


        // Format the date
//        val  result = sdf.format(date)
//        Timber.d("timeHindi: ${date.toString()} $result")
//        return  result

        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())

//        val format = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.getDefault())
        return try {
            val result = sdf.format(date)

//            format.parse(isoDateString)
            println("time : isoDate: ${date.toString()} date: ${result} ")
            return result
        } catch (e: Exception) {
            ""
        }

    }

    @SuppressLint("DefaultLocale")
    fun timeFormatted(millis: Long): String {
        return String.format(
            "%02d:%02d:%02d",
            TimeUnit.MILLISECONDS.toHours(millis),
            TimeUnit.MILLISECONDS.toMinutes(millis) -
                    TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(millis)),  // The change is in this line
            TimeUnit.MILLISECONDS.toSeconds(millis) -
                    TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millis))
        )
    }


    fun createDate(year: Int, month: Int, dayOfMonth: Int): Date {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.YEAR, year)
        calendar.set(Calendar.MONTH, month - 1) // Note: MONTH is 0-based
        calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.time
    }

    fun getUpcomingDueDate(days: Int = 5): Date {
        return Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, days)
        }.time
    }

    fun nextPaymentPeriod(previousValidTo: String?): Pair<Date, Date> {
        val india = TimeZone.getTimeZone("Asia/Kolkata")
        val previousEnd = Calendar.getInstance(india)
        val parsedPrevious = previousValidTo.fromIsoToDateOrNull()
        if (parsedPrevious != null) {
            previousEnd.time = parsedPrevious
        } else {
            previousEnd.add(Calendar.DAY_OF_MONTH, -1)
        }
        previousEnd.set(Calendar.HOUR_OF_DAY, 0)
        previousEnd.set(Calendar.MINUTE, 0)
        previousEnd.set(Calendar.SECOND, 0)
        previousEnd.set(Calendar.MILLISECOND, 0)

        val validFrom = (previousEnd.clone() as Calendar).apply {
            add(Calendar.DAY_OF_MONTH, 1)
        }.time
        val validTo = (previousEnd.clone() as Calendar).apply {
            add(Calendar.DAY_OF_MONTH, 30)
        }.time
        return validFrom to validTo
    }

    fun Date.toIndiaIsoString(): String {
        val sdf = SimpleDateFormat(serverFormat, Locale.US)
        sdf.timeZone = TimeZone.getTimeZone("Asia/Kolkata")
        return sdf.format(this)
    }

}
