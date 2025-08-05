package com.parikshapro.library.di.entries

import com.parikshapro.library.domain.parts.users.UsersRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


/**
 * Created by Niraj on 05-08-2025
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface UsersRepositoryEntryPoint {
    fun usersRepository(): UsersRepository
}