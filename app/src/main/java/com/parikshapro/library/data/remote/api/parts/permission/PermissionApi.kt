package com.parikshapro.library.data.remote.api.parts.permission

import com.parikshapro.library.data.remote.api.parts.permission.dto.ClientOtpDto
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj on 04-03-2025
 */
class PermissionApi @Inject constructor(
    private val apiPoint: PermissionApiPoint
) {
    suspend fun requestPermission(body: ClientOtpDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.requestPermission(body) }
    }

    suspend fun verifyPermission(otp: String, id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.verifyPermission(otp, id) }
    }
}
