package com.parikshapro.library.di.entries

import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


/**
 * Created by Niraj on 03-08-2025
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface SeatAllocationEntryPoint {

    fun seatAllocationsRepository(): SeatAllocationsRepository

}