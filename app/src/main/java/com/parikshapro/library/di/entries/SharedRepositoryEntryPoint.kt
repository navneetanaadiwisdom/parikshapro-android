package com.parikshapro.library.di.entries

import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


/**
 * Created by Niraj on 26/06/2025
 */

@EntryPoint
@InstallIn(SingletonComponent::class)
interface SharedRepositoryEntryPoint {

    fun sharedRepository(): SharedOwnerRepository
}