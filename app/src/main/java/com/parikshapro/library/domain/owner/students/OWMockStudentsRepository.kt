package com.parikshapro.library.domain.owner.students

import androidx.paging.PagingData
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.students.StudentRM
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj Agent on 28-08-2026
 */
@Singleton
class OWMockStudentsRepository @Inject constructor() {

    fun searchAllPager(): Flow<PagingData<StudentRM>> {
        return flowOf(PagingData.from(DummyDataStudent.STUDENTS))
    }

    suspend fun getUnallocated(): DomainResult<List<StudentRM>> {
        return DomainResult.Success(DummyDataStudent.STUDENTS.filter { it.seatAllocation == null })
    }

    suspend fun getLockerUnallocated(): DomainResult<List<StudentRM>> {
        return DomainResult.Success(DummyDataStudent.STUDENTS.filter { it.lockerAllocation == null })
    }
    
    suspend fun getAll(): DomainResult<List<StudentRM>> {
        return DomainResult.Success(DummyDataStudent.STUDENTS)
    }
}
