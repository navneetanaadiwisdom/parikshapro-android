package com.parikshapro.library.utils
import android.os.Build
import android.os.Bundle
import android.os.Parcelable


/**
 * Created by Niraj on 8/07/2025
 */

fun Float.isEqualTo(other: Float, epsilon: Float = 0.0001f): Boolean {
    return kotlin.math.abs(this - other) < epsilon
}
fun Double.isEqualTo(other: Double?, epsilon: Double = 0.0001): Boolean {
    if(other ==null){
        return false;
    }
    return kotlin.math.abs(this - other) < epsilon
}

fun String?.orDash(): String = this ?: "-"
fun String?.orDashIfBlank(): String = this.takeIf { !it.isNullOrBlank() } ?: "-"
fun String?.orDefaultIfBlank(defaultT: String ): String = this.takeIf { !it.isNullOrBlank() } ?: defaultT


@Suppress("DEPRECATION")
inline fun <reified T : Parcelable> Bundle.getParcelableSafe(key: String): T? {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        getParcelable(key, T::class.java)
    } else {
        getParcelable(key) as? T
    }
}