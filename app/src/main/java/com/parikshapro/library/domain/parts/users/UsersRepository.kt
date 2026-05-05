package com.parikshapro.library.domain.parts.users

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.auth.dto.ChangePasswordDto
import com.parikshapro.library.data.remote.api.parts.offices.OfficesApi
import com.parikshapro.library.data.remote.api.parts.users.UsersApi
import com.parikshapro.library.data.remote.api.parts.users.dto.UserEditDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.users.AuthUserRM
import com.parikshapro.library.types.users.UserDetailRM
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.collections.set


/**
 * Created by Niraj on 05-08-2025
 */
@Singleton
class UsersRepository @Inject constructor(
    private val usersApi: UsersApi,
    private val mPreferenceStorage: PreferenceStorage,

    ) {

    private val userDetailCache = mutableMapOf<Int, UserDetailRM>()

     fun clearAll() {

     userDetailCache.clear()

    }

    suspend fun detailsById(detailId: Int, isLocalFirst: Boolean = false): DomainResult<UserDetailRM> {
        Timber.d("detailsById")

        if (isLocalFirst) {
            userDetailCache[detailId]?.let {
                return DomainResult.Success(it)
            }
        }

        val apiResult = usersApi.getByDetailId(detailId)
        when (apiResult) {
            is ApiResult.Success -> {
                val office = apiResult.data;
                userDetailCache[detailId] = office
                return DomainResult.Success(office)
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


//    val userDetailId = sharedRepository.getUserDetailId()

    suspend fun update(detailId: Int,  updateDto: UserEditDto, ): DomainResult<UserDetailRM> {
        val apiResult = usersApi.update(detailId, updateDto)

        when (apiResult) {
            is ApiResult.Success -> {
                return detailsById(detailId)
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

    suspend fun changePassword(reqDto: ChangePasswordDto): DomainResult<Boolean> {

        val apiResult = usersApi.changePassword(
            reqDto
        )
        when (apiResult) {
            is ApiResult.Success -> {
                Timber.d("apiResult.data: ${apiResult.data} ${apiResult.headers}")

                //            mPreferenceStorage.setTenantId(apiResult.data.tenantId)
//                mSignupDto = reqDto
                mPreferenceStorage.setPassword(reqDto.newPassword)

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

    suspend fun sendOtpForPasswordChange(username: String, oldPassword: String): DomainResult<Boolean> {
        val apiResult = usersApi.sendOtpForPasswordChange(username, oldPassword)
        when (apiResult) {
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

    suspend fun resetPassword(
        username: String,
        token: String,
        password: String
    ): DomainResult<Boolean> {
        val apiResult = usersApi.resetPassword(username, token, password)
        when (apiResult) {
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