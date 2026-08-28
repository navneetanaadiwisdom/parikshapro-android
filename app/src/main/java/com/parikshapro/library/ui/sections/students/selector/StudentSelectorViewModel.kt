package com.parikshapro.library.ui.sections.students.selector

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.owner.students.OWMockStudentsRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.students.StudentRM
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject


/**
 * Created by Niraj on 22-07-2025
 */

data class StudentSelectorUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,
    val onlyUnallocated: Boolean = false,
    val isEnabled: Boolean = true,
    val selectedStudent: StudentRM? = null,
    val students: List<StudentRM> = listOf<StudentRM>(),
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
    val unallocated: List<StudentRM> = emptyList(),
    val forLocker: Boolean = false,
    val isMock: Boolean = false
)

@HiltViewModel
class StudentSelectorViewModel @Inject constructor(
    val sharedOwnerRepository: SharedOwnerRepository,
    val studentRepository: StudentsRepository,
    val owMockStudentsRepository: OWMockStudentsRepository,

    @ApplicationContext var context: Context,
) : ViewModel() {

    var uiState by mutableStateOf(StudentSelectorUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<StudentRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<StudentRM>> get() = _pagingDataState


    private var recentJob: Job? = null

    init {

        Timber.d("init: ..........")
        viewModelScope.launch {
//            sharedRepository.selectedStudentFlow.collect { result ->
//                uiState = uiState.copy(
//                    selectedStudent = result
//                )
//
//
//                Timber.d("Office 1: .......... $result")
//            }
        }
    }


    fun clearStates() {
        uiState = StudentSelectorUiState()
//        loadGamer()
    }

    fun loadStates(student: StudentRM?, onlyUnallocated: Boolean, forLocker: Boolean, isMock: Boolean = false) {
        uiState = uiState.copy(
            selectedStudent = student,
            onlyUnallocated = onlyUnallocated,
            forLocker = forLocker,
            isMock = isMock
        )
        viewModelScope.launch {
            if (uiState.onlyUnallocated) {
                if (uiState.forLocker) {
                    loadLockerUnallocated()
                } else {
                    loadUnallocated()
                }
            } else {
                loadPager()
            }
        }
    }

    private fun loadPager() {
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
            val result = if (uiState.isMock) {
                owMockStudentsRepository.searchAllPager()
            } else {
                studentRepository.searchAllPager()
            }
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
        }
    }

    private suspend fun loadUnallocated() {
        val studentsResult = if (uiState.isMock) {
            owMockStudentsRepository.getUnallocated()
        } else {
            studentRepository.getUnallocated()
        }
        
        if (studentsResult is DomainResult.Success) {
            uiState = uiState.copy(
                unallocated = studentsResult.value,
            )
        }
    }

    private suspend fun loadLockerUnallocated() {
        val studentsResult = if (uiState.isMock) {
            owMockStudentsRepository.getLockerUnallocated()
        } else {
            studentRepository.getLockerUnallocated()
        }

        if (studentsResult is DomainResult.Success) {
            uiState = uiState.copy(
                unallocated = studentsResult.value,
            )
        }
    }


    fun onSelected(student: StudentRM?) {
        viewModelScope.launch {
            uiState = uiState.copy(selectedStudent = student)
        }
    }

    /*  *********************************************************
     *
     */

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }
}