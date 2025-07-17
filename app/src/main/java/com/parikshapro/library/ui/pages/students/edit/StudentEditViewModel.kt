package com.parikshapro.library.ui.pages.students.edit

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.domain.parts.upload.UploadImageRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditResultArg
import com.parikshapro.library.ui.pages.offices.edit.OfficeEditUiState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeAddressFormState
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentInfoFormState
import com.parikshapro.library.utils.getNonBlankOrNullString
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named
import kotlin.printStackTrace


/**
 * Created by Niraj on 15/07/2025
 */

data class StudentEditUiState(
    val state: Int = 0,
    val studentId: Int? = null,

    val student: StudentRM? = null,
    val isRestrictedInfo: Boolean = false,
    val isRestrictedAddress: Boolean = false,
    val isEditingInfo: Boolean = false,
    val isEditingAddress: Boolean = false,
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
    val uploadImageRepository: UploadImageRepository,
) : ViewModel() {

    var uiState by mutableStateOf(
        StudentEditUiState(
            studentId = savedStateHandle.getNonBlankOrNullString(
                "id"
            )?.toIntOrNull()
        )
    )
        private set


    var studentInfoFormState = mutableStateOf(StudentInfoFormState())

    var studentAddressFormState = mutableStateOf(StudentAddressFormState())

    init {
        observeFormChanges()

    }

    fun loadStates() {

//        Timber.d("loadStates: ${uiState.officeId}")
        viewModelScope.launch {
            // loadStudent()
            loadStudent()

        }
    }


    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = StudentEditResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): StudentEditResultArg {
        return if (uiState.isUpdated) {

            StudentEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.student,
            )
        } else {
            StudentEditResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.student,
            )
        }
    }


    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { studentInfoFormState.value }
                .map { state ->

                    formValidateInfo(state, uiState.student)


                }
                .distinctUntilChanged()
                .collect { newState ->
                    studentInfoFormState.value = newState
                }
        }
//
        viewModelScope.launch {
            snapshotFlow { studentAddressFormState.value }
                .map { state ->

                    formValidateAddress(state, uiState.student)


                }
                .distinctUntilChanged()
                .collect { newState ->
                    studentAddressFormState.value = newState
                }
        }
    }

    fun onUpdateUiState(state: StudentEditUiState) {
        uiState = state
    }

    fun formCancelInfo() {

        if (uiState.student != null) {
            bindForm(student = uiState.student!!)
        } else {
            studentInfoFormState.value = StudentInfoFormState()
        }
        uiState = uiState.copy(isEditingInfo = false, isRestrictedAddress =  false)
    }

    fun formCancelAddress() {

        if (uiState.student != null) {
            bindForm(student = uiState.student!!)
        } else {
            studentAddressFormState.value = StudentAddressFormState()
        }
        uiState = uiState.copy(isEditingAddress = false, isRestrictedInfo = false)
    }


    fun formValidateInfo(state: StudentInfoFormState, student: StudentRM?): StudentInfoFormState {

        val isValid = state.isValid()

        val isModified = state.isModified(student) // If creating new, it's considered modified

        Timber.d("formValidateInfo: isValid:  ${isValid}, isModified: ${isModified}")

//        uiState = uiState.copy(
//            isRestrictedAddress = isModified
//        )
        return state.copy(
            isEnabled = isValid && isModified,
//                        usernameError = usernameError
        )
    }


    fun formValidateAddress(
        state: StudentAddressFormState,
        student: StudentRM?
    ): StudentAddressFormState {

        val isValid =
            state.isValid()

        val isModified = state.isModified(student) // If creating new, it's considered modified

        Timber.d("formValidateAddress: isValid:  ${isValid}, isModified: ${isModified}")
//        uiState = uiState.copy(
//            isRestrictedInfo = isModified
//        )

        return state.copy(
            isEnabled = isValid && isModified,
//                        usernameError = usernameError
        )
    }


    private fun bindForm(student: StudentRM) {

        studentInfoFormState.value = studentInfoFormState.value.bind(student)
        studentAddressFormState.value = studentAddressFormState.value.bind(student)
    }

    fun bFormSubmitInfo() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            if (studentInfoFormState.value.avatarUri != null && !studentInfoFormState.value.avatarSynced) {
                val isUploaded = uploadImage()
                if (!isUploaded) {
                    uiState = uiState.copy(isInProgress = false)
                    return@launch
                }
            }

            var dto = studentInfoFormState.value.toModifiedDto(uiState.student)

            var result: StudentRM? = null


            if (uiState.studentId != null) {
                result = updateStudent(uiState.studentId!!, dto)
            }else {
                // TODO create
            }
            uiState = uiState.copy(isInProgress = false, student = result ?: uiState.student)
            result?.let {
                studentInfoFormState.value = formValidateInfo(studentInfoFormState.value, it)
            }


        }
    }

    fun bFormSubmitAddress() {
        viewModelScope.launch {
            var dto = studentAddressFormState.value.toDto()
            uiState = uiState.copy(isInProgress = true)

            var result: StudentRM? = null
            if (uiState.studentId != null) {
                result = updateStudent(uiState.studentId!!, dto)
            }
            uiState = uiState.copy(isInProgress = false, student = result ?: uiState.student)
            result?.let {
                studentAddressFormState.value =
                    formValidateAddress(studentAddressFormState.value, it)
            }


        }
    }


    /* ********************************************************************
    *                              Domain
    */

    private suspend fun loadStudent() {
        if (uiState.studentId == null) return;
        var result = studentsRepository.byId(uiState.studentId!!)

        if (result is DomainResult.Success) {
            Timber.d("loadStudent: ${result.value}")
            uiState = uiState.copy(
                student = result.value
            )
            bindForm(student = result.value)


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }


    private suspend fun updateStudent(id: Int, dto: StudentEditDto): StudentRM? {

        var result = studentsRepository.update(id, dto)

        if (result is DomainResult.Success) {
            Timber.d("loadStudent: ${result.value}")
//            uiState = uiState.copy(
//                office = result.value
//            )
//            updateForm(office = result.value)

            return result.value


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return null
    }

    private suspend fun uploadImage(): Boolean {
        var uri: Uri = studentInfoFormState.value.avatarUri ?: return false;
        var results = uploadImageRepository.uploadImage(uri)
        if (results is DomainResult.Success) {
//            Timber.d("loadFriends: leaders: ${results.value}")

//            updateGamerUseCase(profileEditFormState)
            studentInfoFormState.value = studentInfoFormState.value.copy(
                photoPath = results.value.path,
                avatarSynced = true
            )
//            _friendsListState.emit(results.value)
            return true
        } else {
            if (results is DomainResult.Failure) {

                results.throwable?.printStackTrace()
//                uiState.eventSnackbar
                results.throwable?.message?.let {
                    triggerEventSnackbar(it)
                }
            }
        }
        return false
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