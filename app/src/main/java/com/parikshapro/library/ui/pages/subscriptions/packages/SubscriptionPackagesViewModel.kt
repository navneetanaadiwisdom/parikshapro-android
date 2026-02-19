package com.parikshapro.library.ui.pages.subscriptions.packages

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.subscriptions.dto.ClientPaymentReqDto
import com.parikshapro.library.di.AppModule
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.auth.AuthRepository
import com.parikshapro.library.domain.parts.lockers.LockerAllocationsRepository
import com.parikshapro.library.domain.parts.offices.OfficesRepository
import com.parikshapro.library.domain.parts.payments.PaymentsRepository
import com.parikshapro.library.domain.parts.seats.SeatAllocationsRepository
import com.parikshapro.library.domain.parts.shared.SharedRepository
import com.parikshapro.library.domain.parts.shifts.ShiftsRepository
import com.parikshapro.library.domain.parts.students.StudentsRepository
import com.parikshapro.library.domain.parts.subscriptions.SubscriptionsRepository
import com.parikshapro.library.domain.parts.upload.UploadImageRepository
import com.parikshapro.library.domain.parts.users.UsersRepository
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.subscription_pay.SubscriptionPayOrderRM
import com.parikshapro.library.types.subscription_pay.SubscriptionPayPaymentRM
import com.parikshapro.library.types.subscriptions.ClientPaymentRM
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
import com.parikshapro.library.types.subscriptions.SubscriptionPackageRM
import com.parikshapro.library.ui.nav.app.NavDirectionsApp
import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.pages.students.args.StudentResultArg
import com.parikshapro.library.ui.pages.students.list.StudentsListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import de.palm.composestateevents.StateEventWithContent
import de.palm.composestateevents.consumed
import de.palm.composestateevents.triggered
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Named


/**
 * Created by Niraj on 05-09-2025
 */
data class SubscriptionPackagesUiState(
    val state: Int = 0,
    val clientSubscription: ClientSubscriptionRM? = null,
    val packages: List<SubscriptionPackageRM> = listOf(),
    val selectedPackage: SubscriptionPackageRM? = null,

    val subscriptionPayOrder: SubscriptionPayOrderRM? = null,
    val subscriptionPayPayment: SubscriptionPayPaymentRM? = null,
    val clientPayment: ClientPaymentRM? = null,

    val offices: List<OfficeRM> = listOf(),
    val isInProgress: Boolean = false,
    val isUpdated: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed(),
    val eventSubscriptionPayOrder: StateEventWithContent<SubscriptionPayOrderRM> = consumed(),

    val eventCompleted: StateEventWithContent<Boolean> = consumed(),
//    val editResultArgs: StudentResultArg? = null

)

@HiltViewModel
class SubscriptionPackagesViewModel @Inject constructor(

    @Named(AppModule.NAVIGATOR_ROOT) val appNavigator: AppNavigator,
    @ApplicationContext var context: Context,

    savedStateHandle: SavedStateHandle,
    val subscriptionsRepository: SubscriptionsRepository,
    val authRepository: AuthRepository,
    val usersRepository: UsersRepository,
    val sharedRepository: SharedRepository,
    val studentsRepository: StudentsRepository,
    val officesRepository: OfficesRepository,
    val paymentsRepository: PaymentsRepository,
    val shiftsRepository: ShiftsRepository,
    val seatAllocationsRepository: SeatAllocationsRepository,
    val lockerAllocationsRepository: LockerAllocationsRepository,
    val uploadImageRepository: UploadImageRepository,

    ) : ViewModel() {

    var uiState by mutableStateOf(SubscriptionPackagesUiState())
        private set

    fun loadStates() {
        viewModelScope.launch {
            // loadOffice()
            uiState = uiState.copy(isInProgress = true)
            loadSubscriptionStats()
            loadOffices()
            loadPackages()
            uiState = uiState.copy(isInProgress = false)
        }
    }

    /*fun bLaunchWebsite() {
//        TODO("Not yet implemented")
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)
    }*/

    fun navigateBack() {
        appNavigator.tryNavigateBack<Any>(

//            result = getResultArgs(),

//            resultKey = StudentResultArg.RESULT_KEY
        )

    }

    private fun navigateToLauncher() {

        appNavigator.tryNavigateToInApp(
            route = NavDirectionsApp.Splash.route,
//            startRoute = null,// NavDirectionsApp.Splash.route,
//            appRoute = UiConstants.AppRoute.ROOT,
            popUpToRoute = NavDirectionsApp.Dashboard.route,
            inclusive = true,
        )
    }

    fun navigateToHome() {
        appNavigator.tryNavigateBack<Any>(
            inclusive = true,
            route = NavDirectionsApp.Account.route
//            result = getResultArgs(),

//            resultKey = StudentResultArg.RESULT_KEY
        )
    }

    fun bLogout() {
        viewModelScope.launch {
            authRepository.logout()
            sharedRepository.clearAll()
            usersRepository.clearAll()
            studentsRepository.clearAll()
            officesRepository.clearAll()
            paymentsRepository.clearAll()
            seatAllocationsRepository.clearAll()
            shiftsRepository.clearAll()
            lockerAllocationsRepository.clearAll()
            navigateToLauncher()
        }

    }

    fun getRandomString(length: Int): String {
        val allowedChars = ALPHA_NUMERIC_STRING
        return (1..length)
            .map { allowedChars.random() }
            .joinToString("")
    }

    /* ******************************************************************
     *                                      payment
     */

    fun onConsumedEventSubscriptionPayOrder() {
        uiState = uiState.copy(eventSubscriptionPayOrder = consumed())
    }

    fun onPaymentResultV2(success: Boolean) {

        Timber.d("#phonepe onPaymentResult: ${success}")

        viewModelScope.launch {
            val merchantOrderId = uiState.subscriptionPayOrder?.merchantOrderId ?: return@launch;
            val subscriptionPayPayment = loadOrderStatus(merchantOrderId)

//                ?: return@launch
//            val subscriptionId = uiState.selectedPackage?.subscriptionId ?: return@launch

//            val tenantId = sharedRepository.getTenantId() ?: return@launch
//
//            val paymentMethod = subscriptionPayPayment.getPaymentMethod() ?: return@launch
//            val dto = ClientPaymentReqDto(
//                amount = subscriptionPayPayment.amount / 100,
//                libraryPaymentStatus = subscriptionPayPayment.state,
//                transactionId = subscriptionPayPayment.getTransactionId(),
//                orderId = merchantOrderId,
//                clientSubscriptionId = subscriptionId,
//                tenantId = tenantId,
//                libraryPaymentMethod = paymentMethod
//            )
//
//            val clientPayment = updateClientPayment(dto)
            uiState = uiState.copy(subscriptionPayPayment = subscriptionPayPayment)
            if(subscriptionPayPayment==null){
                triggerEventSnackbar("Payment failed!!")

                return@launch
            }
//            if (success) {
                triggerEventCompleted()
//            }
//            uiState = uiState.copy(eventCompleted = consumed())

        }
    }

    fun onPaymentResult(success: Boolean) {

        Timber.d("#phonepe onPaymentResult: ${success}")

        if(!success){
            triggerEventSnackbar("Payment failed!!")
        }


        viewModelScope.launch {
            val merchantOrderId = uiState.subscriptionPayOrder?.merchantOrderId ?: return@launch;
            val subscriptionPayPayment = loadOrderStatus(merchantOrderId) ?: return@launch
            val subscriptionId = uiState.selectedPackage?.subscriptionId ?: return@launch

            val tenantId = sharedRepository.getTenantId() ?: return@launch

            val paymentMethod = subscriptionPayPayment.getPaymentMethod() ?: return@launch
            val dto = ClientPaymentReqDto(
                amount = subscriptionPayPayment.amount / 100,
                libraryPaymentStatus = subscriptionPayPayment.state,
                transactionId = subscriptionPayPayment.getTransactionId(),
                orderId = merchantOrderId,
                clientSubscriptionId = subscriptionId,
                tenantId = tenantId,
                libraryPaymentMethod = paymentMethod
            )

            val clientPayment = updateClientPayment(dto)
            uiState = uiState.copy(clientPayment = clientPayment)

            if (clientPayment != null) {
                triggerEventCompleted()
            }
//            uiState = uiState.copy(eventCompleted = consumed())

        }
    }

    fun setSelectedSubscription(selectedPackage: SubscriptionPackageRM?) {
        uiState = uiState.copy(selectedPackage = selectedPackage)

    }

    fun bSubscribe() {
        viewModelScope.launch {
            val selectedPackage = uiState.selectedPackage ?: return@launch
            uiState.copy(subscriptionPayOrder = null)
            var order = createOrder()

            if (order != null) {
                triggerEventPhonePay()
            }


        }

    }

    fun triggerEventPhonePay() {

        val subscriptionPayOrder = uiState.subscriptionPayOrder ?: return
        uiState = uiState.copy(
            eventSubscriptionPayOrder = triggered<SubscriptionPayOrderRM>(subscriptionPayOrder)
        )
    }

    fun triggerEventCompleted() {
        uiState = uiState.copy(eventCompleted = triggered(true))
    }


    fun onConsumedEventCompleted() {
        uiState = uiState.copy(eventCompleted = consumed())
    }


    /* ***********************************************************************
     *                                        Domain
     */

    private suspend fun loadSubscriptionStats(): ClientSubscriptionRM? {
        val result = subscriptionsRepository.clientSubscription()

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")
            sharedRepository.setCurrentClientSubscription(result.value)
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


    private suspend fun loadPackages(): List<SubscriptionPackageRM>? {
        var result = subscriptionsRepository.packages()

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")
            uiState = uiState.copy(
                packages = result.value.filter { it.planType == DataConstants.SubscriptionPackage.PLAN_TYPE_YEARLY || it.planType == DataConstants.SubscriptionPackage.PLAN_TYPE_MONTHLY }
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


    private suspend fun loadOffices(): List<OfficeRM>? {
        var result = officesRepository.getAllClientForTenant()

        if (result is DomainResult.Success) {
            Timber.d("validateTenant: ${result.value}")
            uiState = uiState.copy(
                offices = result.value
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

    /* ******************************************************************8*
     *                                             Payment
     */

    suspend fun createOrder(): SubscriptionPayOrderRM? {

        if (uiState.selectedPackage == null) {
            return null;
        }

        val tenantId = sharedRepository.getTenantId() ?: return null

        val userDetailId = sharedRepository.getUserDetailId() ?: return null

        val seatPrice: Double = uiState.selectedPackage?.price ?: 0.0;
        val seatsCount: Int = uiState.offices.fold(0) { c, office -> c + (office.totalSeat ?: 0) }

        val totalAmount = seatPrice * seatsCount;

        val subscriptionId = uiState.selectedPackage?.subscriptionId ?: return null

        val result =
            subscriptionsRepository.createOrder(
                totalAmount.toInt(),
                subscriptionId = subscriptionId,
                tenantId = tenantId,
                userDetailId = userDetailId
            )


        if (result is DomainResult.Success) {
            uiState = uiState.copy(subscriptionPayOrder = result.value.orderResponse)
            return result.value.orderResponse
        } else {
            if (result is DomainResult.Failure) {
                result.throwable?.printStackTrace()
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return null
    }

    suspend fun loadOrderStatus(merchantOrderId: String): SubscriptionPayPaymentRM? {
        val result = subscriptionsRepository.checkOrderStatus(merchantOrderId)
        if (result is DomainResult.Success) {
            uiState = uiState.copy(subscriptionPayPayment = result.value)
            return result.value;
        } else {
            if (result is DomainResult.Failure) {
                result.throwable?.printStackTrace()
//                uiState.eventSnackbar
                result.throwable?.message?.let { triggerEventSnackbar(it) }
            }
        }

        return null
    }


    suspend fun updateClientPayment(reqDto: ClientPaymentReqDto): ClientPaymentRM? {
        val result = subscriptionsRepository.clientPayment(reqDto)
        if (result is DomainResult.Success) {
            uiState = uiState.copy(clientPayment = result.value)
            return result.value;
        } else {
            if (result is DomainResult.Failure) {
                result.throwable?.printStackTrace()
                result.throwable?.message?.let { triggerEventSnackbar(it) }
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


    companion object {
        private const val ALPHA_NUMERIC_STRING =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
    }


}