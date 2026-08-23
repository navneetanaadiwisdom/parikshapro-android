package com.parikshapro.library.ui.labs.root

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.domain.owner.shared.SharedOwnerRepository
import com.parikshapro.library.providers.google.GoogleCredentialSignInResult
import com.parikshapro.library.providers.google.GoogleSignInLegacy
import com.parikshapro.library.providers.google.GoogleSignInProvider
import com.parikshapro.library.ui.owner.nav.NavDirectionsOwnerApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named

/**
 * Created by Niraj on 3-01-2025.
 */

data class LabsUiState(
    val state: Int = 0,
    val isMockMode: Boolean = true,
    val selectedOldTab: Int = 1,
    val selectedTab: Int = 1,
)

@HiltViewModel
class LabsViewModel @Inject constructor(
    @ApplicationContext var context: Context,

    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    val sharedOwnerRepository: SharedOwnerRepository,
    val authRepository: AuthRepository,

    private val mPreferenceStorage: PreferenceStorage,
    var savedStateHandle: SavedStateHandle,
    var googleSignInProvider: GoogleSignInProvider,
    var googleSignInLegacy: GoogleSignInLegacy
) : ViewModel() {

    var isPlaying = false
    var uiState by mutableStateOf(LabsUiState())
        private set

    private var mediaPlayer = MediaPlayer()


//    private
//    private val posterIdSharedFlow: MutableSharedFlow<Long> = MutableSharedFlow(replay = 1)
//
//    val posterDetailsFlow = posterIdSharedFlow.flatMapLatest {
//        detailRepository.getPosterById(it)
//    }

    init {
        Timber.tag("gjkf").d("init LabsViewModel $uiState")
        viewModelScope.launch {
            mPreferenceStorage.isMockMode.collect { isMock ->
                uiState = uiState.copy(isMockMode = isMock ?: true)
            }
        }
    }

    fun toggleMockMode() {
        viewModelScope.launch {
            mPreferenceStorage.setMockMode(!uiState.isMockMode)
        }
    }


    fun getGoogleSignInIntent() = googleSignInLegacy.getSignInIntent()

    suspend fun handleSignInResult(data: Intent?) {
        val idToken = googleSignInLegacy.handleSignInResult(data)
        if (!idToken.isNullOrEmpty()) {
            // send to server
            Timber.d("Signed in!")
//            uiState = uiState.copy(message = "Signed in!")
        } else {
            Timber.d("Google sign-in failed")
//            uiState = uiState.copy(error = "Google sign-in failed")
        }
    }


    fun printPref(){
        viewModelScope.launch {
            mPreferenceStorage.printAll()
        }

    }

    fun logout(){
        viewModelScope.launch {
            authRepository.logout()
        }

    }

    suspend fun launchCredentialManager(context : Activity): GoogleCredentialSignInResult {
//        viewModelScope.launch {
         return   googleSignInProvider.launchCredentialManager(context)
//        }

    }

    fun navigateToOfficeEdit(){
        /*savedStateHandle.consumeResultOnce<OfficeEditResultArg> (
            UiConstants.NavigationResultArgs.RESULT_KEY
        ){
            // Handle result of type D1 from B1
            Timber.d("OfficeEditResultArg 2: ${it}")
        }*/
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.OfficeEdit.route}92",
            popUpToRoute = null,
            inclusive = false
        )

    }

    fun navigateToShiftEdit(){
        /*savedStateHandle.consumeResultOnce<OfficeEditResultArg> (
            UiConstants.NavigationResultArgs.RESULT_KEY
        ){
            // Handle result of type D1 from B1
            Timber.d("OfficeEditResultArg 2: ${it}")
        }*/
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.ShiftEdit.route}204",
            popUpToRoute = null,
            inclusive = false
        )

    }

    fun navigateToStudentDetails(){
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.StudentDetails.route}962",
            popUpToRoute = null,
            inclusive = false
        )

    }

    fun navigateToStudentEdit(){
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.StudentEdits.route}962",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToSeatAllocationEdit(){
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.SeatAllocationEdit.route}753",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToLockerAllocationEdit(){
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.LockerAllocationEdit.route}90",
            popUpToRoute = null,
            inclusive = false
        )
    }

    fun navigateToPaymentEdit(){
        appNavigator.tryNavigateToInApp(
            "${NavDirectionsOwnerApp.PaymentCreateForStudent.route}962",
            popUpToRoute = null,
            inclusive = false
        )
    }




}
