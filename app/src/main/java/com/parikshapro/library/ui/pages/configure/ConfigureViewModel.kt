package com.parikshapro.library.ui.pages.configure

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.remote.api.parts.tenants.dto.TenantEditDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.tenants.TenantsRepository
import com.parikshapro.library.domain.parts.upload.UploadImageRepository
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.configure.args.TenantResultArg
import com.parikshapro.library.ui.pages.configure.forms.TenantAddressFormState
import com.parikshapro.library.ui.pages.configure.forms.TenantDocumentFormState
import com.parikshapro.library.ui.pages.configure.forms.TenantInfoFormState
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


/**
 * Created by Niraj on 14-08-2025
 */

data class ConfigureEditUiState(
    val state: Int = 0,
    val tenantId: String? = null,

    val tenant: TenantRM? = null,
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
class ConfigureViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val tenantsRepository: TenantsRepository,
    val sharedRepository: SharedRepository,
    val uploadImageRepository: UploadImageRepository,

) : ViewModel(){

    var uiState by mutableStateOf(
        ConfigureEditUiState(
//            tenantId = savedStateHandle.getNonBlankOrNullString(
//                "id"
//            )
        )
    )
        private set


    var tenantInfoFormState = mutableStateOf(TenantInfoFormState())

    var tenantAddressFormState = mutableStateOf(TenantAddressFormState())

    var tenantDocumentFormState = mutableStateOf(TenantDocumentFormState())

    init {

        observeFormChanges()
    }


    fun loadStates() {

//        Timber.d("loadStates: ${uiState.officeId}")
        viewModelScope.launch {

        Timber.d("loadStates: ${sharedRepository.getTenantId()}")
           uiState = uiState.copy( tenantId = sharedRepository.getTenantId())
            loadTenant()

        }
    }


    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = TenantResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): TenantResultArg {
        return if (uiState.isUpdated) {

            Timber.d("getResultArgs: ${uiState.isUpdated}")

            TenantResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.tenant,
            )
        } else {
            TenantResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.tenant,
            )
        }
    }


    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { tenantInfoFormState.value }
                .map { state ->

                    formValidateInfo(state, uiState.tenant)


                }
                .distinctUntilChanged()
                .collect { newState ->
                    tenantInfoFormState.value = newState
                }
        }
//
        viewModelScope.launch {
            snapshotFlow { tenantAddressFormState.value }
                .map { state ->

                    formValidateAddress(state, uiState.tenant)


                }
                .distinctUntilChanged()
                .collect { newState ->
                    tenantAddressFormState.value = newState
                }
        }

        viewModelScope.launch {
            snapshotFlow { tenantDocumentFormState.value }
                .map { state ->

                    formValidateDocument(state, uiState.tenant)


                }
                .distinctUntilChanged()
                .collect { newState ->
                    tenantDocumentFormState.value = newState
                }
        }
    }

    fun onUpdateUiState(state: ConfigureEditUiState) {
        uiState = state
    }

    private fun releaseInfoEdit(){
        uiState = uiState.copy(isEditingInfo = false,
            isRestrictedAddress =  false,
            isRestrictedDocument = false)
    }

    private fun releaseAddressEdit(){
        uiState = uiState.copy(isEditingAddress = false,
            isRestrictedInfo = false,
            isRestrictedDocument = false)
    }

    private fun releaseDocumentEdit(){
        uiState = uiState.copy(isEditingDocument = false,
            isRestrictedInfo = false,
            isRestrictedAddress = false)
    }

    fun formCancelInfo() {

        if (uiState.tenant != null) {
            bindForm(tenant = uiState.tenant!!)
        } else {
            tenantInfoFormState.value = TenantInfoFormState()
        }
        releaseInfoEdit()
    }

    fun formCancelAddress() {

        if (uiState.tenant != null) {
            bindForm(tenant = uiState.tenant!!)
        } else {
            tenantAddressFormState.value = TenantAddressFormState()
        }
        releaseAddressEdit()
    }

    fun formCancelDocument() {

        if (uiState.tenant != null) {
            bindForm(tenant = uiState.tenant!!)
        } else {
            tenantDocumentFormState.value = TenantDocumentFormState()
        }
        releaseDocumentEdit()
    }



    fun formValidateInfo(state: TenantInfoFormState, tenant: TenantRM?): TenantInfoFormState {

        val isValid = state.isValid()

        val isModified = state.isModified(tenant) // If creating new, it's considered modified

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
        state: TenantAddressFormState,
        tenant: TenantRM?
    ): TenantAddressFormState {

        val isValid =
            state.isValid()

        val isModified = state.isModified(tenant) // If creating new, it's considered modified

        Timber.d("formValidateAddress: isValid:  ${isValid}, isModified: ${isModified}")
//        uiState = uiState.copy(
//            isRestrictedInfo = isModified
//        )

        return state.copy(
            isEnabled = isValid && isModified,
//                        usernameError = usernameError
        )
    }

    fun formValidateDocument(
        state: TenantDocumentFormState,
        tenant: TenantRM?
    ): TenantDocumentFormState {

        val isValid =
            state.isValid()

        val isModified = state.isModified(tenant) // If creating new, it's considered modified

        Timber.d("formValidateAddress: isValid:  ${isValid}, isModified: ${isModified}")

        return state.copy(
            isEnabled = isValid && isModified,
//                        usernameError = usernameError
        )
    }


    private fun bindForm(tenant: TenantRM) {

        tenantInfoFormState.value = tenantInfoFormState.value.bind(tenant)
        tenantAddressFormState.value = tenantAddressFormState.value.bind(tenant)
        tenantDocumentFormState.value = tenantDocumentFormState.value.bind(tenant)
    }

    fun bFormSubmitInfo() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            if (tenantInfoFormState.value.avatarUri != null && !tenantInfoFormState.value.avatarSynced) {
                val imagePath = uploadImage(imageUri = tenantInfoFormState.value.avatarUri!!)
                if(imagePath.isNullOrBlank()){
                    uiState = uiState.copy(isInProgress = false)
                    return@launch
                }else {
                    tenantInfoFormState.value = tenantInfoFormState.value.copy(
                        logoPath = imagePath,
                        avatarSynced = true
                    )
                }
//                val isUploaded = uploadImage()
//                if (!isUploaded) {
//                    uiState = uiState.copy(isInProgress = false)
//                    return@launch
//                }
            }

            var dto = tenantInfoFormState.value.toDto(uiState.tenant)

            var result: TenantRM? = null


            if (uiState.tenantId != null) {
                result = updateTenant(uiState.tenantId!!, dto)
            }
            uiState = uiState.copy(
                tenant = result ?: uiState.tenant,
                tenantId =result?.tenantId?:uiState.tenantId,
                isUpdated = uiState.isUpdated || result != null)


            uiState = uiState.copy(isInProgress = false)

            result?.let {
                tenantInfoFormState.value = formValidateInfo(tenantInfoFormState.value, it)
                releaseInfoEdit()
            }


        }
    }

    fun bFormSubmitAddress() {
        viewModelScope.launch {
            if (uiState.tenantId == null) return@launch;
            var dto = tenantAddressFormState.value.toDto(uiState.tenant)
            uiState = uiState.copy(isInProgress = true)

            var result: TenantRM? = null
            if (uiState.tenantId != null) {
                result = updateTenant(uiState.tenantId!!, dto)
            }
            uiState = uiState.copy(isInProgress = false,
                tenant = result ?: uiState.tenant,
                isUpdated = uiState.isUpdated || result != null)



            uiState = uiState.copy(
                isInProgress = false)

            result?.let {
                tenantAddressFormState.value =
                    formValidateAddress(tenantAddressFormState.value, it)
                releaseAddressEdit()
            }


        }
    }


    fun bFormSubmitDocument() {
        viewModelScope.launch {
            if (uiState.tenantId == null) return@launch;
            uiState = uiState.copy(isInProgress = true)

            if (tenantDocumentFormState.value.qrCodeUri != null && !tenantDocumentFormState.value.qrCodeSynced) {
                val imagePath = uploadImage(imageUri = tenantDocumentFormState.value.qrCodeUri!!)
                if(imagePath.isNullOrBlank()){
                    uiState = uiState.copy(isInProgress = false)
                    return@launch
                }else {
                    tenantDocumentFormState.value = tenantDocumentFormState.value.copy(
                        qrCodePath = imagePath,
                        qrCodeSynced = true
                    )
                }
            }



            var dto = tenantDocumentFormState.value.toDto(uiState.tenant)

            var result: TenantRM? = null


            result = updateTenant(uiState.tenantId!!, dto)

            uiState = uiState.copy(
                tenant = result ?: uiState.tenant,
                isUpdated = uiState.isUpdated || result != null)

            uiState = uiState.copy(
                isInProgress = false)
            result?.let {
                tenantDocumentFormState.value = formValidateDocument(tenantDocumentFormState.value, it)
                releaseDocumentEdit()
            }


        }
    }


    /* ********************************************************************
    *                              Domain
    */

    private suspend fun loadTenant() {
        if (uiState.tenantId == null) return;


        var result = tenantsRepository.byId(uiState.tenantId!!)

        if (result is DomainResult.Success) {
            Timber.d("loadStudent: ${result.value}")
            uiState = uiState.copy(
                tenant = result.value
            )
            bindForm(tenant = result.value)


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }




    private suspend fun updateTenant(id: String, dto: TenantEditDto): TenantRM? {

        var result = tenantsRepository.update(id, dto)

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

//    private suspend fun uploadImage(): Boolean {
//        var uri: Uri = tenantInfoFormState.value.avatarUri ?: return false;
//        var results = uploadImageRepository.uploadImage(uri)
//        if (results is DomainResult.Success) {
////            Timber.d("loadFriends: leaders: ${results.value}")
//
////            updateGamerUseCase(profileEditFormState)
//            tenantInfoFormState.value = tenantInfoFormState.value.copy(
//                photoPath = results.value.path,
//                avatarSynced = true
//            )
////            _friendsListState.emit(results.value)
//            return true
//        } else {
//            if (results is DomainResult.Failure) {
//
//                results.throwable?.printStackTrace()
////                uiState.eventSnackbar
//                results.throwable?.message?.let {
//                    triggerEventSnackbar(it)
//                }
//            }
//        }
//        return false
//    }

    private suspend fun uploadImage( imageUri: Uri): String? {
        var results = uploadImageRepository.uploadImage(imageUri)
        if (results is DomainResult.Success) {
//            Timber.d("loadFriends: leaders: ${results.value}")

//            updateGamerUseCase(profileEditFormState)

            return results.value.path
        } else {
            if (results is DomainResult.Failure) {

                results.throwable?.printStackTrace()
//                uiState.eventSnackbar
                results.throwable?.message?.let {
                    triggerEventSnackbar(it)
                }
            }
        }
        return null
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