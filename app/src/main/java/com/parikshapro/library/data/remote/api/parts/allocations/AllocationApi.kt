package com.parikshapro.library.data.remote.api.parts.allocations

import com.parikshapro.library.data.remote.base.handleApi
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 24-08-2025
 */
class AllocationApi @Inject constructor(
    val apiPoint: AllocationApiPoint,
    private val moshi: Moshi

) {

    suspend fun getHistory(studentId: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getHistory(studentId) }
    }


}