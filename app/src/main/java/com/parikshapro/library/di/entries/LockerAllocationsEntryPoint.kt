package com.parikshapro.library.di.entries

import com.parikshapro.library.domain.parts.lockers.LockerAllocationsRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


/**
 * Created by Niraj on 27-08-2025
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface LockerAllocationsEntryPoint {

    fun lockerAllocationsRepository(): LockerAllocationsRepository

}