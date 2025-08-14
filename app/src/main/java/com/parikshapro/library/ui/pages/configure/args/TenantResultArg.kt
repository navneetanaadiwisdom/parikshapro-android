package com.parikshapro.library.ui.pages.configure.args

import android.os.Parcelable
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.tenants.TenantRM
import kotlinx.parcelize.Parcelize

/**
 * Created by Niraj on 14/08/2025
 */
@Parcelize
class TenantResultArg(
    val resultArg: Int,
    val data: TenantRM?
): Parcelable {

    companion object{
        const val  RESULT_KEY = "TenantEditResultArg"
    }
}