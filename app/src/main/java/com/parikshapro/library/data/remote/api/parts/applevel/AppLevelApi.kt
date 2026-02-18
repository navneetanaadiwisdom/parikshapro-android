package com.parikshapro.library.data.remote.api.parts.applevel

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 18/02/2026
 */
class AppLevelApi @Inject constructor(
    val apiPoint: AppLevelApiPoint

) {


    suspend fun getForceUpdate(
        appVersion: Int,
        appName: String? = DataConstants.AppLevel.APP_NAME
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getForceUpdate(appVersion = appVersion, appName) }
    }


}