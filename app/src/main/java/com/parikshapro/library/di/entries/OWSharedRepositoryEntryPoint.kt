package com.parikshapro.library.di.entries

import com.parikshapro.library.domain.owner.shared.OWMockSharedOwnerRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Created by Niraj Agent on 28-08-2026
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface OWSharedRepositoryEntryPoint {
    fun owMockSharedRepository(): OWMockSharedOwnerRepository
}
