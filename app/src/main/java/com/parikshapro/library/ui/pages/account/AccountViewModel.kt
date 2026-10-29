package com.parikshapro.library.ui.pages.account

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.remote.api.parts.users.dto.UserEditDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.domain.parts.lockers.LockerAllocationsRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.domain.parts.shifts.ShiftsRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.domain.parts.subscriptions.SubscriptionsRepository
import com.parikshapro.library.domain.parts.users.UsersRepository
import com.parikshapro.library.domain.parts.upload.UploadImageRepository
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import com.parikshapro.library.types.users.UserDetailRM
import com.parikshapro.library.ui.UiConstants
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerAuth
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.account.args.UserDetailResultArg
import com.parikshapro.library.ui.pages.account.forms.UserAddressFormState
import com.parikshapro.library.ui.pages.account.forms.UserInfoFormState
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
 * Created by Niraj on 15-08-2025
 */


data class AccountEditUiState(
    val state: Int = 0,
    val clientSubscription: ClientSubscriptionRM? = null,
    val userId: Int? = null,
    val userDetailId: Int? = null,

    val userDetail: UserDetailRM? = null,
    val isRestrictedInfo: Boolean = false,
    val isRestrictedAddress: Boolean = false,
    val isRestrictedOthers: Boolean = false,
    val isEditingInfo: Boolean = false,
    val isEditingAddress: Boolean = false,
    val isEditingDocument: Boolean = false,
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()

)

@HiltViewModel
class AccountViewModel @Inject constructor(
    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,
    savedStateHandle: SavedStateHandle,
    val subscriptionsRepository: SubscriptionsRepository,
    val authRepository: AuthRepository,
    val usersRepository: UsersRepository,
    val sharedOwnerRepository: SharedOwnerRepository,
    val studentsRepository: StudentsRepository,
    val officesRepository: OfficesRepository,
    val paymentsRepository: PaymentsRepository,
    val shiftsRepository: ShiftsRepository,
    val seatAllocationsRepository: SeatAllocationsRepository,
    val lockerAllocationsRepository: LockerAllocationsRepository,
    val uploadImageRepository: UploadImageRepository,

    ) : ViewModel() {

    var uiState by mutableStateOf(
        AccountEditUiState(
//            userDetailId = savedStateHandle.getNonBlankOrNullString(
//                "id"
//            )
        )
    )
        private set


    var userDetailInfoFormState = mutableStateOf(UserInfoFormState())

    var userDetailAddressFormState = mutableStateOf(UserAddressFormState())


    init {

        observeFormChanges()
    }


    fun loadStates() {

//        Timber.d("loadStates: ${uiState.officeId}")
        viewModelScope.launch {

            Timber.d("loadStates: ${sharedOwnerRepository.getUserId()}")
            uiState = uiState.copy(
                userDetailId = sharedOwnerRepository.getUserDetailId(),
                userId = sharedOwnerRepository.getUserId()
            )
            loadUser()
//            loadSubscriptionStats()

        }
    }
    fun bOnClickSubscriptionEdit() {
        navigateToSubscriptionPackages()
    }

    private fun navigateToSubscriptionPackages() {

        appNavigator.tryNavigateToInApp(
//            NavDirectionsApp.Dashboard.route,
            NavDirectionsOwnerApp.SubscriptionPackages.route,

        )
    }

    private fun navigateToLauncher() {

        appNavigator.tryNavigateToInApp(
            route = NavDirectionsOwnerApp.Splash.route,
//            startRoute = null,// NavDirectionsApp.Splash.route,
//            appRoute = UiConstants.AppRoute.ROOT,
            popUpToRoute = NavDirectionsOwnerApp.Dashboard.route,
            inclusive = true,
        )
    }

    private fun navigateToMainLauncher() {

        appNavigator.tryNavigateToOtherApp(
            route = NavDirectionsApp.Launcher.route,

            appRoute = UiConstants.AppRoute.ROOT,
            startRoute = null,// NavDirectionsApp.Splash.route,
//            appRoute = UiConstants.AppRoute.ROOT,
            popUpToRoute = NavDirectionsOwnerApp.Dashboard.route,
            inclusive = true,
        )
    }

    private fun navigateToChangePassword() {
        appNavigator.tryNavigateToInApp(
            route = NavDirectionsOwnerAuth.ChangePasswordV2.route,
//            popUpToRoute = NavDirectionsApp.Splash.route,
//            inclusive = true
        )
    }


    fun navigateBack() {
        appNavigator.tryNavigateBack(
            result = getResultArgs(),
            resultKey = UserDetailResultArg.RESULT_KEY
        )

    }

    fun getResultArgs(): UserDetailResultArg {
        return if (uiState.isUpdated) {

            Timber.d("getResultArgs: ${uiState.isUpdated}")

            UserDetailResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultSuccess,
                data = uiState.userDetail,
            )
        } else {
            UserDetailResultArg(
                resultArg = UiConstants.NavigationResultArgs.resultCanceled,
                data = uiState.userDetail,
            )
        }
    }

    fun bChangePassword() {
        navigateToChangePassword()
    }


    private fun observeFormChanges() {
        viewModelScope.launch {
            snapshotFlow { userDetailInfoFormState.value }
                .map { state ->
                    formValidateInfo(state, uiState.userDetail)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    userDetailInfoFormState.value = newState
                }
        }
//
        /*
        viewModelScope.launch {
            snapshotFlow { userDetailAddressFormState.value }
                .map { state ->
                    formValidateAddress(state, uiState.userDetail)
                }
                .distinctUntilChanged()
                .collect { newState ->
                    userDetailAddressFormState.value = newState
                }
        }
        */


    }

    fun onUpdateUiState(state: AccountEditUiState) {
        uiState = state
    }

    private fun releaseInfoEdit() {
        uiState = uiState.copy(
            isEditingInfo = false,
            isRestrictedAddress = false,
            isRestrictedOthers = false
        )
    }

    private fun releaseAddressEdit() {
        uiState = uiState.copy(
            isEditingAddress = false,
            isRestrictedInfo = false,
            isRestrictedOthers = false
        )
    }


    fun formCancelInfo() {

        if (uiState.userDetail != null) {
            bindForm(userDetail = uiState.userDetail!!)
        } else {
            userDetailInfoFormState.value = UserInfoFormState()
        }
        releaseInfoEdit()
    }

    fun formCancelAddress() {

        if (uiState.userDetail != null) {
            bindForm(userDetail = uiState.userDetail!!)
        } else {
            userDetailAddressFormState.value = UserAddressFormState()
        }
        releaseAddressEdit()
    }


    fun formValidateInfo(state: UserInfoFormState, userDetail: UserDetailRM?): UserInfoFormState {

        val isValid = state.isValid()

        val isModified = state.isModified(userDetail) // If creating new, it's considered modified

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
        state: UserAddressFormState,
        userDetail: UserDetailRM?
    ): UserAddressFormState {

        val isValid =
            state.isValid()

        val isModified = state.isModified(userDetail) // If creating new, it's considered modified

        Timber.d("formValidateAddress: isValid:  ${isValid}, isModified: ${isModified}")
//        uiState = uiState.copy(
//            isRestrictedInfo = isModified
//        )

        return state.copy(
            isEnabled = isValid && isModified,
//                        usernameError = usernameError
        )
    }


    private fun bindForm(userDetail: UserDetailRM) {

        userDetailInfoFormState.value = userDetailInfoFormState.value.bind(userDetail)
        userDetailAddressFormState.value = userDetailAddressFormState.value.bind(userDetail)
    }

    fun bFormSubmitInfo() {
        viewModelScope.launch {
            uiState = uiState.copy(isInProgress = true)

            if (userDetailInfoFormState.value.avatarUri != null && !userDetailInfoFormState.value.avatarSynced) {
                val imagePath = uploadImage(imageUri = userDetailInfoFormState.value.avatarUri!!)
                if (imagePath.isNullOrBlank()) {
                    uiState = uiState.copy(isInProgress = false)
                    return@launch
                } else {
                    userDetailInfoFormState.value = userDetailInfoFormState.value.copy(
                        photoPath = imagePath,
                        avatarSynced = true
                    )
                }
//                val isUploaded = uploadImage()
//                if (!isUploaded) {
//                    uiState = uiState.copy(isInProgress = false)
//                    return@launch
//                }
            }

            var dto = userDetailInfoFormState.value.toDto(uiState.userDetail)

            var result: UserDetailRM? = null


            if (uiState.userId != null && uiState.userDetailId != null) {
                result = updateUser(uiState.userDetailId!!, dto)
            }
            uiState = uiState.copy(
                userDetail = result ?: uiState.userDetail,
//                userDetailId = result?.userDetailId ?: uiState.userDetailId,
                isUpdated = uiState.isUpdated || result != null
            )


            uiState = uiState.copy(isInProgress = false)

            result?.let {
                userDetailInfoFormState.value = formValidateInfo(userDetailInfoFormState.value, it)
                releaseInfoEdit()
            }


        }
    }

    fun bFormSubmitAddress() {
        viewModelScope.launch {
            if (uiState.userDetailId == null) return@launch;
            var dto = userDetailAddressFormState.value.toDto(uiState.userDetail)
            uiState = uiState.copy(isInProgress = true)

            var result: UserDetailRM? = null
            if (uiState.userId != null && uiState.userDetailId != null) {
                result = updateUser(uiState.userDetailId!!, dto)
            }
            uiState = uiState.copy(
                isInProgress = false,
                userDetail = result ?: uiState.userDetail,
                isUpdated = uiState.isUpdated || result != null
            )



            uiState = uiState.copy(
                isInProgress = false
            )

            result?.let {
                userDetailAddressFormState.value =
                    formValidateAddress(userDetailAddressFormState.value, it)
                releaseAddressEdit()
            }


        }
    }


    /* ********************************************************************
    *                              Domain
    */

    private suspend fun loadSubscriptionStats(): ClientSubscriptionRM? {
        var result = subscriptionsRepository.clientSubscription()

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")
            sharedOwnerRepository.setCurrentClientSubscription(result.value)
            uiState = uiState.copy(
                clientSubscription = result.value
            )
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

    private suspend fun loadUser() {
        if (uiState.userDetailId == null) return;


        var result = usersRepository.detailsById(uiState.userDetailId!!)

        if (result is DomainResult.Success) {
            Timber.d("loadStudent: ${result.value}")
            uiState = uiState.copy(
                userDetail = result.value,
                 clientSubscription = result.value.clientSubscriptionDto
            )
            bindForm(userDetail = result.value)


        } else {
            if (result is DomainResult.Failure) {

                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }
    }


    private suspend fun updateUser(detailId: Int, dto: UserEditDto): UserDetailRM? {

        var result = usersRepository.update(detailId, dto)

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
//        var uri: Uri = userDetailInfoFormState.value.avatarUri ?: return false;
//        var results = uploadImageRepository.uploadImage(uri)
//        if (results is DomainResult.Success) {
////            Timber.d("loadFriends: leaders: ${results.value}")
//
////            updateGamerUseCase(profileEditFormState)
//            userDetailInfoFormState.value = userDetailInfoFormState.value.copy(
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

    private suspend fun uploadImage(imageUri: Uri): String? {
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

    fun bLogout() {



        viewModelScope.launch {
            authRepository.logout()


            sharedOwnerRepository.clearAll()



            usersRepository.clearAll()
            studentsRepository.clearAll()
            officesRepository.clearAll()
            paymentsRepository.clearAll()
            seatAllocationsRepository.clearAll()
            shiftsRepository.clearAll()
            lockerAllocationsRepository.clearAll()
            navigateToMainLauncher()




        }

    }




}