package com.parikshapro.library.ui.pages.students.list

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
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
import javax.inject.Named


/**
 * Created by Niraj on 9/07/2025
 */


data class StudentsListUiState(
    val state: Int = 0,
    val isInProgress: Boolean = false,

    val searchQuery: String = "",
//    val search: String = "",
    val isEnabled: Boolean = true,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
)

@HiltViewModel
class StudentsListViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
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

    fun navigateBack() {
        appNavigator.tryNavigateBack<Any>()
    }

    fun navigateToEdit(entity: StudentRM?) {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.StudentEdits.route}${entity?.id ?: ""}",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToDetail(entity: StudentRM) {
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsApp.StudentDetails.route}${entity.id}",
            popUpToRoute = null,
            inclusive = false
        )
    }


    fun delete(entity: StudentRM) {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            val result = removeStudent(entity)
//            uiState = uiState.copy(  isUpdated = result!=null)
            /*if(result){
                sharedRepository.reloadOffice()
            }*/
            uiState = uiState.copy(isInProgress = false)
            if(result){
//                sharedRepository.reloadOffice()
                loadStates()
            }
        }
    }


    /* ********************************************************************
     *                              Domain
     */

    private fun loadPager() {
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
//            Timber.d("SearchFriendsViewModel ${uiState.search}")
            var result = studentsRepository.searchAllPager(searchTerm = uiState.searchQuery)
            result.cachedIn(viewModelScope).collect {
                _pagingDataState.value = it
            }
        }
    }

    private suspend fun removeStudent(entity: StudentRM):  Boolean{

        var result = studentsRepository.delete(entity.id )
        if(result is DomainResult.Success && result.value){
            return true;
        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return false

//        shiftsRepository.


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