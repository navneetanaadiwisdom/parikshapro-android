package com.parikshapro.library.ui.pages.students.edit

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditUiState
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 15/07/2025
 */

data class StudentEditUiState(
    val state: Int = 0,
    val studentId: Int? = null,

    val student: StudentRM? = null,
    val isRestrictedInfo: Boolean = false,
    val isRestrictedAddress: Boolean = false,
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class StudentEditViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val studentsRepository: StudentsRepository,
    ) : ViewModel() {

    var uiState by mutableStateOf(
        StudentEditUiState(
            studentId = savedStateHandle.getNonBlankOrNullString(
                "id"
            )?.toIntOrNull()
        )
    )
        private set


    init {
        observeFormChanges()

    }

    private fun observeFormChanges() {
//        viewModelScope.launch {
//            snapshotFlow { officeInfoFormState.value }
//                .map { state ->
//
//                    formValidateInfo(state, uiState.office)
//
//
//                }
//                .distinctUntilChanged()
//                .collect { newState ->
//                    officeInfoFormState.value = newState
//                }
//        }
//
//        viewModelScope.launch {
//            snapshotFlow { officeAddressFormState.value }
//                .map { state ->
//
//                    formValidateAddress(state, uiState.office)
//
//
//                }
//                .distinctUntilChanged()
//                .collect { newState ->
//                    officeAddressFormState.value = newState
//                }
//        }
    }
}