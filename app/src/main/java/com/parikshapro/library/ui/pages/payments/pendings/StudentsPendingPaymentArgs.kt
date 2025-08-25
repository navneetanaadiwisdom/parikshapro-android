package com.parikshapro.library.ui.pages.payments.pendings

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
import kotlinx.parcelize.Parcelize


/**
 * Created by Niraj on 25-08-2025
 */
@Parcelize
class StudentsPendingPaymentArgs(
    val resultArg: Int,
): Parcelable {

    companion object{
        const val  RESULT_KEY = "StudentsPendingPaymentArgs"
    }


}