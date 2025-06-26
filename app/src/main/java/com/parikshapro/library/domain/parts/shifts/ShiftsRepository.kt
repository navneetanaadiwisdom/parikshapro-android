package com.parikshapro.library.domain.parts.shifts

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.remote.api.parts.shifts.ShiftsApi
import com.parikshapro.library.data.remote.api.parts.shifts.paging.ShiftPagingSource
import com.parikshapro.library.types.shifts.ShiftRM
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 25/06/2025
 */
@Singleton
class ShiftsRepository @Inject constructor(
    private val shiftsApi: ShiftsApi,
//    private val mPreferenceStorage: PreferenceStorage,

) {



    fun findAllPager(officeId: String): Flow<PagingData<ShiftRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = ShiftPagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = { ShiftPagingSource(shiftsApi, officeId) }
        ).flow
    }
}