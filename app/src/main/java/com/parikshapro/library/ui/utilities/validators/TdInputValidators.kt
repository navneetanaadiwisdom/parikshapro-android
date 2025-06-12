package com.parikshapro.library.ui.utilities.validators

import android.util.Patterns


/**
 * Created by Niraj on 12/06/2025
 */
object TdInputValidators {

     fun isValidEmail(email: String): Boolean {
        return  Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}