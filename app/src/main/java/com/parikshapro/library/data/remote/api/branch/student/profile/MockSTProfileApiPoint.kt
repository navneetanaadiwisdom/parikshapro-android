package com.parikshapro.library.data.remote.api.branch.student.profile

import com.parikshapro.library.types.branch.student.STProfileRM
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 16-09-2026
 */
class MockSTProfileApiPoint @Inject constructor() : STProfileApiPoint {

    private var mockProfile = STProfileRM(
        id = 1,
        userId = 1459,
        firstName = "Sonu",
        lastName = "Nigam",
        emailId = "nigam@gmail.com",
        contact = "8581-816-866",
        whatsAppContact = "8581-816-866",
        gender = "MALE",
        address = "Shop No.3, Ali Sermik Nagar, Kurla,",
        city = "Mumbai",
        state = "Maharashtra",
        country = "India",
        zipcode = "400070",
        exam = "CAT",
        registrationDate = "2024-11-06T10:00:00.000+0000"
    )

    override suspend fun getProfile(): Response<STProfileRM> {
        return Response.success(mockProfile)
    }

    override suspend fun updateProfile(profile: STProfileRM): Response<STProfileRM> {
        mockProfile = profile
        return Response.success(mockProfile)
    }
}
