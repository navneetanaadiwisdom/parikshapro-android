package com.parikshapro.library.data.remote.api.branch.owner.offices

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeGetAllDto
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 28-08-2026
 */
class OWOfficesApiPointDispatcher(
    private val real: OWOfficesApiPoint,
    private val mock: OWOfficesApiPoint,
    private val preferenceStorage: PreferenceStorage
) : OWOfficesApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getAll(size: Int, page: Int): Response<OfficeGetAllDto> {
        return if (isMock()) mock.getAll(size, page) else real.getAll(size, page)
    }
}
