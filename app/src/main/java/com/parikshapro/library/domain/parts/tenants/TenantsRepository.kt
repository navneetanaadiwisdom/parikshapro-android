package com.parikshapro.library.domain.parts.tenants

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.remote.api.parts.students.StudentsApi
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.data.remote.api.parts.students.paging.StudentsPagingSource
import com.parikshapro.library.data.remote.api.parts.tenants.TenantsApi
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.tenants.TenantRM
import kotlinx.coroutines.flow.Flow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 14-08-2025
 */

@Singleton
class TenantsRepository  @Inject constructor(
    private val tenantsApi: TenantsApi,
//    private val mPreferenceStorage: PreferenceStorage,
) {


    private val tenantCache = mutableMapOf<String, TenantRM>()


    suspend fun update(id: String, updateDto: TenantEditDto): DomainResult<TenantRM> {
        val apiResult = tenantsApi.update(id, updateDto)

        when (apiResult) {
            is ApiResult.Success -> {
                return byId(id)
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



    suspend fun byId(id: String, isLocalFirst: Boolean = false): DomainResult<TenantRM> {
        Timber.d("byId")

        if(isLocalFirst){
            tenantCache[id]?.let {
                return DomainResult.Success(it)
            }
        }

        val apiResult = tenantsApi.getById(id)
        when (apiResult) {
            is ApiResult.Success -> {
                val office = apiResult.data;
                tenantCache[id] = office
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



}