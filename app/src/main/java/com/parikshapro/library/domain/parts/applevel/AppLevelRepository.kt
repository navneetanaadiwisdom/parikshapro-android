package com.parikshapro.library.domain.parts.applevel

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.applevel.AppLevelApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import javax.inject.Inject


/**
 * Created by Niraj on 18-02-2026
 */
class AppLevelRepository @Inject constructor(
    private val appLevelApi: AppLevelApi,
){

    suspend fun getForceUpdate(  appVersion:Int, appName:String? = DataConstants.AppLevel.APP_NAME): DomainResult<Boolean> {
        when (val apiResult = appLevelApi.getForceUpdate(appVersion, appName)) {
            is ApiResult.Success -> {
                return DomainResult.Success(apiResult.data)
            }
            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
            }
            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable("${apiResult.message}"))
            }
        }

        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))
    }
}