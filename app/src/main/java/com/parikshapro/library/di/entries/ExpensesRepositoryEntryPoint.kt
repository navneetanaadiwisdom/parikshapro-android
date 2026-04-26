package com.parikshapro.library.di.entries

import com.parikshapro.library.domain.parts.expenses.ExpensesRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Created by Niraj on 20/04/2026
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface ExpensesRepositoryEntryPoint {
    fun expensesRepository(): ExpensesRepository
}
