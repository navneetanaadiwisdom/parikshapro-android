package com.parikshapro.library.ui.owner.pages.students.joining_requests

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj Agent on 26-08-2026
 */
@Parcelize
data class OWStudentJoiningRequestsResultArg(
    val resultArg: Int
) : Parcelable {
    companion object {
        const val RESULT_KEY = "OWStudentJoiningRequestsResultArg"
    }
}
