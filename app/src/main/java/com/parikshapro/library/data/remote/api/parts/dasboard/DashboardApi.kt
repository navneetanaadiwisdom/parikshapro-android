package com.parikshapro.library.data.remote.api.parts.dasboard

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.data.remote.api.parts.dasboard.dto.DashboardQueryDto
import com.parikshapro.library.data.remote.base.handleApi
import com.parikshapro.library.data.remote.base.handleApiForHeaders
import com.parikshapro.library.utils.UtilDate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import retrofit2.http.Query
import timber.log.Timber
import java.util.Calendar
import java.util.Date
import javax.inject.Inject


/**
 * Created by Niraj on 24/06/2025
 */
class DashboardApi @Inject constructor(
    val apiPoint: DashboardApiPoint

) {


    suspend fun details( queryDto: DashboardQueryDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi(

        ) { apiPoint.dashboardDetails(queryDto) }
    }

    suspend fun pendingPayments(
        size: Int =  DataConstants.Pagination.PAGE_SIZE_SMALLEST,
        page: Int,
        dueDate: String ,
        officeId: Int? = null,
    )= withContext(Dispatchers.IO) {

        Timber.d("pendingPayments dueDate: $dueDate")

        return@withContext handleApi { apiPoint.pendingPayments(size, page, dueDate, officeId) }
    }

    suspend fun lockerPendingPayments(
        size: Int =  DataConstants.Pagination.PAGE_SIZE_SMALLEST,
        page: Int,
        dueDate: String ,
        officeId: Int? = null,
    )= withContext(Dispatchers.IO) {

        Timber.d("pendingPayments dueDate: $dueDate")

        return@withContext handleApi { apiPoint.lockerPendingPayments(size, page, dueDate, officeId) }
    }



}