package com.parikshapro.library.di.entries

import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.tenants.TenantsRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


/**
 * Created by Niraj on 30-08-2025
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface TenantsRepositoryEntryPoint {
    fun tenantRepository(): TenantsRepository
}