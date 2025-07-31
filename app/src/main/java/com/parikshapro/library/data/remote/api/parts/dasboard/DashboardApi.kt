package com.parikshapro.library.data.remote.api.parts.dasboard

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.auth.dto.UserSignupDto
import com.parikshapro.library.data.remote.api.parts.dasboard.dto.DashboardQueryDto
import com.parikshapro.library.data.remote.base.handleApi
import com.parikshapro.library.data.remote.base.handleApiForHeaders
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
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


}