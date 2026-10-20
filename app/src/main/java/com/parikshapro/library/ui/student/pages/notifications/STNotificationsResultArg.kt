package com.parikshapro.library.ui.student.pages.notifications

import android.os.Parcelable
import com.parikshapro.library.ui.UiConstants
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 20-10-2026
 */
@Parcelize
data class STNotificationsResultArg(
    val resultArg: Int = UiConstants.NavigationResultArgs.resultSuccess,
    val unreadCount: Int? = null
) : Parcelable {
    companion object {
        const val RESULT_KEY = "STNotificationsResultArg"
    }
}
