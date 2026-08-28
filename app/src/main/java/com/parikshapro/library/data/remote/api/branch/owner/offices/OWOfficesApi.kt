package com.parikshapro.library.data.remote.api.branch.owner.offices

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj Agent on 28-08-2026
 */
class OWOfficesApi @Inject constructor(
    private val apiPoint: OWOfficesApiPoint
) {

    suspend fun getAll(size: Int = DataConstants.Pagination.PAGE_SIZE, page: Int = 0) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getAll(size, page) }
    }
}
