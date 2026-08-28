package com.parikshapro.library.domain.owner.offices

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.owner.offices.OWOfficesApi
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.types.offices.OfficeRM
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 28-08-2026
 */
@Singleton
class OWOfficesRepository @Inject constructor(
    private val officesApi: OWOfficesApi,
    private val officesRepository: OfficesRepository,
    private val preferenceStorage: PreferenceStorage
) {

    suspend fun getOffices(): DomainResult<List<OfficeRM>> {
        val isMock = preferenceStorage.isMockMode.first() ?: true
        return if (isMock) {
            val apiResult = officesApi.getAll()
            when (apiResult) {
                is ApiResult.Success -> DomainResult.Success(apiResult.data.data)
                is ApiResult.Exception -> {
                    apiResult.throwable.printStackTrace()
                    DomainResult.Failure(apiResult.throwable)
                }
                is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            }
        } else {
            // Synced with OfficesRepository in real mode
            officesRepository.getPreloadedList(true)
        }
    }
}
