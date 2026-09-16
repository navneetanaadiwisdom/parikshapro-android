package com.parikshapro.library.data.remote.api.branch.student.profile

import com.parikshapro.library.data.remote.base.handleApi
import com.parikshapro.library.types.branch.student.STProfileRM
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 16-09-2026
 */
class STProfileApi @Inject constructor(
    private val apiPoint: STProfileApiPoint
) {

    suspend fun getProfile() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getProfile() }
    }

    suspend fun updateProfile(profile: STProfileRM) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.updateProfile(profile) }
    }
}
