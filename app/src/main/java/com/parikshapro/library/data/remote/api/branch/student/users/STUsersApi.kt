package com.parikshapro.library.data.remote.api.branch.student.users

import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj on 29-10-2026
 */
class STUsersApi @Inject constructor(
    private val apiPoint: STUsersApiPoint
) {

    suspend fun changePassword(oldPassword: String, newPassword: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.changePassword(oldPassword, newPassword) }
    }

    suspend fun changePasswordStudent(oldPassword: String, newPassword: String) =
        changePassword(oldPassword, newPassword)
}
