package com.parikshapro.library.ui.pages.students.args

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 15/07/2025
 */
@Parcelize
class StudentResultArg(
    val resultArg: Int,
    val data: StudentRM?
): Parcelable {

    companion object{
        const val  RESULT_KEY = "StudentEditResultArg"
    }
}