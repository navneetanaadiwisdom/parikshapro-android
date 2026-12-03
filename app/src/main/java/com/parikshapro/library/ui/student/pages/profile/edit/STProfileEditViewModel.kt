package com.parikshapro.library.ui.student.pages.profile.edit

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.student.profile.STProfileApiException
import com.parikshapro.library.domain.student.profile.STProfileRepository
import com.parikshapro.library.domain.student.upload.STUploadImageRepository
import com.parikshapro.library.types.branch.student.STProfileRM
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.students.edit.forms.StudentAddressFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentDocumentFormState
import com.parikshapro.library.ui.pages.students.edit.forms.StudentInfoFormState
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

/**
 * Created by Niraj Agent on 16-09-2026
 */
data class STProfileEditUiState(
    val profile: STProfileRM? = null,
    val isRestrictedInfo: Boolean = false,
    val isRestrictedAddress: Boolean = false,
    val isRestrictedDocument: Boolean = false,
    val isEditingInfo: Boolean = false,
    val isEditingAddress: Boolean = false,
    val isEditingDocument: Boolean = false,
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class STProfileEditViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    private val profileRepository: STProfileRepository,
    private val uploadImageRepository: STUploadImageRepository
) : ViewModel() {

    var uiState by mutableStateOf(STProfileEditUiState())
        private set

    var studentInfoFormState = mutableStateOf(StudentInfoFormState())
    var studentAddressFormState = mutableStateOf(StudentAddressFormState())
    var studentDocumentFormState = mutableStateOf(StudentDocumentFormState())

    init {
        observeFormChanges()
        loadProfile()
    }

    private fun loadProfile() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val result = profileRepository.getProfile()
            if (result is DomainResult.Success) {
                uiState = uiState.copy(profile = result.value)
                bindForm(result.value)
            } else if (result is DomainResult.Failure) {
                val exception = result.throwable
                if (exception is STProfileApiException && exception.code == 404) {
                    // Profile doesn't exist yet, which is fine in edit mode (it means we're creating one)
                } else {
                    result.throwable?.message?.let { triggerEventSnackbar(it) }
                }
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { studentInfoFormState.value }
                .map { state -> formValidateInfo(state, uiState.profile) }
                .distinctUntilChanged()
                .collect { newState -> studentInfoFormState.value = newState }
        }

        viewModelScope.launch {
            snapshotFlow { studentAddressFormState.value }
                .map { state -> formValidateAddress(state, uiState.profile) }
                .distinctUntilChanged()
                .collect { newState -> studentAddressFormState.value = newState }
        }

        viewModelScope.launch {
            snapshotFlow { studentDocumentFormState.value }
                .map { state -> formValidateDocument(state, uiState.profile) }
                .distinctUntilChanged()
                .collect { newState -> studentDocumentFormState.value = newState }
        }
    }

    private fun bindForm(profile: STProfileRM) {
        studentInfoFormState.value = studentInfoFormState.value.bind(profile)
        studentAddressFormState.value = studentAddressFormState.value.bind(profile)
        studentDocumentFormState.value = studentDocumentFormState.value.bind(profile)
    }

    fun onUpdateUiState(state: STProfileEditUiState) {
        uiState = state
    }

    fun navigateBack() {
        appNavigator.tryNavigateBack<Unit>()
    }

    fun formCancelInfo() {
        uiState.profile?.let { bindForm(it) }
        uiState = uiState.copy(isEditingInfo = false, isRestrictedAddress = false, isRestrictedDocument = false)
    }

    fun formCancelAddress() {
        uiState.profile?.let { bindForm(it) }
        uiState = uiState.copy(isEditingAddress = false, isRestrictedInfo = false, isRestrictedDocument = false)
    }

    fun formCancelDocument() {
        uiState.profile?.let { bindForm(it) }
        uiState = uiState.copy(isEditingDocument = false, isRestrictedInfo = false, isRestrictedAddress = false)
    }

    private fun formValidateInfo(state: StudentInfoFormState, profile: STProfileRM?): StudentInfoFormState {
        val isValid = state.firstName.isNotBlank() && state.contact.isNotBlank()
        val isModified = state.isModified(profile)
        return state.copy(isEnabled = isValid && isModified)
    }

    private fun formValidateAddress(state: StudentAddressFormState, profile: STProfileRM?): StudentAddressFormState {
        val isValid = state.isValid()
        val isModified = state.isModified(profile)
        return state.copy(isEnabled = isValid && isModified)
    }

    private fun formValidateDocument(state: StudentDocumentFormState, profile: STProfileRM?): StudentDocumentFormState {
        val isModified = state.isModified(profile)
        return state.copy(isEnabled = isModified)
    }

    fun bFormSubmitInfo() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            
            if (studentInfoFormState.value.avatarUri != null && !studentInfoFormState.value.avatarSynced) {
                val path = uploadImage(studentInfoFormState.value.avatarUri!!)
                if (path != null) {
                    studentInfoFormState.value = studentInfoFormState.value.copy(photoPath = path, avatarSynced = true)
                } else {
                    uiState = uiState.copy(isInProgress = false)
                    return@launch
                }
            }

            val updatedProfile = studentInfoFormState.value.toRM(uiState.profile)
            val result = profileRepository.updateProfile(updatedProfile)
            
            if (result is DomainResult.Success) {
                uiState = uiState.copy(profile = result.value, isUpdated = true)
                bindForm(result.value)
                uiState = uiState.copy(isEditingInfo = false, isRestrictedAddress = false, isRestrictedDocument = false)
            } else if (result is DomainResult.Failure) {
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun bFormSubmitAddress() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            val updatedProfile = studentAddressFormState.value.toRM(uiState.profile)
            val result = profileRepository.updateProfile(updatedProfile)
            
            if (result is DomainResult.Success) {
                uiState = uiState.copy(profile = result.value, isUpdated = true)
                bindForm(result.value)
                uiState = uiState.copy(isEditingAddress = false, isRestrictedInfo = false, isRestrictedDocument = false)
            } else if (result is DomainResult.Failure) {
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    fun bFormSubmitDocument() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)
            
            if (studentDocumentFormState.value.govtIdUri != null && !studentDocumentFormState.value.govtIdSynced) {
                val path = uploadImage(studentDocumentFormState.value.govtIdUri!!)
                if (path != null) {
                    studentDocumentFormState.value = studentDocumentFormState.value.copy(govtIdPath = path, govtIdSynced = true)
                }
            }
            
            if (studentDocumentFormState.value.signatureUri != null && !studentDocumentFormState.value.signatureSynced) {
                val path = uploadImage(studentDocumentFormState.value.signatureUri!!)
                if (path != null) {
                    studentDocumentFormState.value = studentDocumentFormState.value.copy(signaturePath = path, signatureSynced = true)
                }
            }

            val updatedProfile = studentDocumentFormState.value.toRM(uiState.profile)
            val result = profileRepository.updateProfile(updatedProfile)
            
            if (result is DomainResult.Success) {
                uiState = uiState.copy(profile = result.value, isUpdated = true)
                bindForm(result.value)
                uiState = uiState.copy(isEditingDocument = false, isRestrictedInfo = false, isRestrictedAddress = false)
            } else if (result is DomainResult.Failure) {
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
            uiState = uiState.copy(isInProgress = false)
        }
    }

    private suspend fun uploadImage(uri: Uri): String? {
        val result = uploadImageRepository.uploadImage(uri)
        return if (result is DomainResult.Success) result.value.path else null
    }

    fun triggerEventSnackbar(message: String) {
        uiState = uiState.copy(eventSnackbar = triggered(message))
    }

    fun onConsumedEventSnackbar() {
        uiState = uiState.copy(eventSnackbar = consumed())
    }
}
