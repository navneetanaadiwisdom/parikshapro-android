package com.parikshapro.library.domain.student.users

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.student.users.STUsersApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj on 29-10-2026
 */
@Singleton
class STUsersRepository @Inject constructor(
    private val usersApi: STUsersApi,
    private val mPreferenceStorage: PreferenceStorage
) {

    suspend fun changePassword(oldPassword: String, newPassword: String): DomainResult<Boolean> {
        val apiResult = usersApi.changePassword(oldPassword, newPassword)
        when (apiResult) {
            is ApiResult.Success -> {
                Timber.d("apiResult.data: ${apiResult.data}")
                mPreferenceStorage.studentSetPassword(newPassword)
                return DomainResult.Success(apiResult.data)
            }

            is ApiResult.Exception -> {
                apiResult.throwable.printStackTrace()
                return DomainResult.Failure(apiResult.throwable)
            }

            is ApiResult.Message -> {
                return DomainResult.Failure(Throwable(apiResult.message))
            }
        }
        return DomainResult.Failure(Throwable("Something went wrong. Please Try After Sometime!"))
    }

    suspend fun changePasswordStudent(oldPassword: String, newPassword: String): DomainResult<Boolean> =
        changePassword(oldPassword, newPassword)
}
