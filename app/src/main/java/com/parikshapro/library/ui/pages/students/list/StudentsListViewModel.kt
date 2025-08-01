package com.parikshapro.library.ui.pages.students.list

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.domain.parts.shared.SharedRepository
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
 * Created by Niraj on 9/07/2025
 */


data class StudentsListUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,

//    val search: String = "",
    val isEnabled: Boolean = true,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
)

@HiltViewModel
class StudentsListViewModel @Inject constructor(
    val sharedRepository: SharedRepository,
    val studentsRepository: StudentsRepository,

    @ApplicationContext var context: Context,
) : ViewModel() {

    var uiState by mutableStateOf(StudentsListUiState())
        private set

    private val _pagingDataState: MutableStateFlow<PagingData<StudentRM>> =
        MutableStateFlow(value = PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<StudentRM>> get() = _pagingDataState

    private var recentJob: Job? = null


//    private val refreshTrigger = MutableStateFlow(Unit)

    init {

        Timber.d("init: ..........")

        loadPager()


    }


    fun loadStates() {
        viewModelScope.launch {
            // loadOffice()
            loadPager()
        }
    }




    /* ********************************************************************
     *                              Domain
     */

    private fun loadPager() {
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
//            Timber.d("SearchFriendsViewModel ${uiState.search}")
            var result = studentsRepository.searchAllPager()
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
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