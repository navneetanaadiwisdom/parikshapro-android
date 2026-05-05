package com.parikshapro.library.data.remote.api.parts.users

import com.parikshapro.library.data.remote.api.parts.auth.dto.ChangePasswordDto
import com.parikshapro.library.data.remote.api.parts.students.StudentsApiPoint
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.data.remote.api.parts.users.dto.UserEditDto
import com.parikshapro.library.data.remote.base.handleApi
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 05-08-2025
 */
class UsersApi @Inject constructor(
    val apiPoint: UsersApiPoint,
    private val moshi: Moshi

) {
    suspend fun getByDetailId(detailId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.byDetailId(detailId) }
    }

    suspend fun update(detailId: Int, editDto: UserEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.update(detailId, editDto) }
    }

    suspend fun changePassword(body: ChangePasswordDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.changePassword(body.oldPassword, body.newPassword) }
    }

    suspend fun sendOtpForPasswordChange(username: String, oldPassword: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.sendOtpForPasswordChange(username, oldPassword) }
    }

    suspend fun resetPassword(username: String, token: String, password: String) =
        withContext(Dispatchers.IO) {
            return@withContext handleApi { apiPoint.resetPassword(username, token, password) }
        }
}