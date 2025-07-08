package com.parikshapro.library.domain.parts.students

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.parikshapro.library.data.remote.api.parts.students.StudentsApi
import com.parikshapro.library.data.remote.api.parts.students.paging.StudentsPagingSource
import com.parikshapro.library.types.students.StudentRM
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton


/**
 * Created by Niraj on 8/07/2025
 */
@Singleton
class StudentsRepository @Inject constructor(
    private val shiftsApi: StudentsApi,
//    private val mPreferenceStorage: PreferenceStorage,

) {


    fun searchAllPager(): Flow<PagingData<StudentRM>> {
        return Pager(
            config = PagingConfig(
                pageSize = StudentsPagingSource.PAGE_SIZE
            ),
            pagingSourceFactory = { StudentsPagingSource(shiftsApi) }
        ).flow
    }
}