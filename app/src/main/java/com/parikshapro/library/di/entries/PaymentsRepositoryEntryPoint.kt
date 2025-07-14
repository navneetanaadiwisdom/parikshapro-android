package com.parikshapro.library.di.entries

import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


/**
 * Created by Niraj on 14/07/2025
 */

@EntryPoint
@InstallIn(SingletonComponent::class)
interface PaymentsRepositoryEntryPoint {

    fun paymentsRepository(): PaymentsRepository


}