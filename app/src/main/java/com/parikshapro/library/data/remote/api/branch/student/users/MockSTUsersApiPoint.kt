package com.parikshapro.library.data.remote.api.branch.student.users

import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj on 29-10-2026
 */
class MockSTUsersApiPoint @Inject constructor() : STUsersApiPoint {

    override suspend fun changePassword(oldPassword: String, newPassword: String): Response<Boolean> {
        return Response.success(true)
    }
}
