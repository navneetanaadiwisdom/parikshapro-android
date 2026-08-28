package com.parikshapro.library.di.entries

import com.parikshapro.library.data.local.datastore.PreferenceStorage
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Created by Niraj Agent on 28-08-2026
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface PreferenceStorageEntryPoint {
    fun preferenceStorage(): PreferenceStorage
}
