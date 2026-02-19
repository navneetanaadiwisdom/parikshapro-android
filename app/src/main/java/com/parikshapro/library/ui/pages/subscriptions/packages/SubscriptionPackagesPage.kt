package com.parikshapro.library.ui.pages.subscriptions.packages

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.dummy.DummyDataStudent
import com.parikshapro.library.data.dummy.DummyDataSubscriptions
import com.parikshapro.library.types.subscriptions.SubscriptionPackageRM
import com.parikshapro.library.ui.pages.subscriptions.packages.parts.SubscriptionDialog
import com.parikshapro.library.ui.pages.subscriptions.packages.parts.SubscriptionPackageCardWidget
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.line.DottedLine
import de.palm.composestateevents.EventEffect
import timber.log.Timber
import kotlin.math.roundToInt
import androidx.core.net.toUri
import com.parikshapro.library.BuildConfig
import com.parikshapro.library.ui.pages.subscriptions.packages.parts.SubscriptionCompletionModal
import com.parikshapro.library.ui.pages.subscriptions.packages.parts.SubscriptionCompletionModalV2

import com.phonepe.intent.sdk.api.PhonePeKt
import com.phonepe.intent.sdk.api.models.PhonePeEnvironment


/**
 * Created by Niraj on 05-09-2025
 */
@Composable
fun SubscriptionPackagesPage(
    viewModel: SubscriptionPackagesViewModel = hiltViewModel(), id: String? = null,

    ) {

    var showSubscriptionDialog by remember { mutableStateOf<SubscriptionPackageRM?>(null) }


    val snackbarHostState = remember { SnackbarHostState() }

    val context = LocalContext.current

    if (showSubscriptionDialog != null) {
        SubscriptionDialog(
            onDismissRequest = { showSubscriptionDialog = null },
            subscriptionPackage = showSubscriptionDialog,
            offices = viewModel.uiState.offices,
            onPayClick = {
//                viewModel.bLaunchWebsite()
                showSubscriptionDialog = null
//                viewModel.navigateToHome()

                viewModel.bSubscribe()


//                val intent = Intent(Intent.ACTION_VIEW, "https://parikshapro.com".toUri()).apply {
//                    flags = Intent.FLAG_ACTIVITY_NEW_TASK
//                }
//                context.startActivity(intent)
            })

    }

    var showCompletionModal by remember { mutableStateOf(false) }
    if (showCompletionModal) {
        SubscriptionCompletionModalV2(


            subscriptionPayPayment = viewModel.uiState.subscriptionPayPayment,
            onGoHome = {
                showCompletionModal = false
                viewModel.navigateToHome()
            },
            onDismiss = {
                showCompletionModal = false

                if (viewModel.uiState.subscriptionPayPayment?.state == DataConstants.SubscriptionPay.STATE_COMPLETED) {
                    viewModel.navigateToHome()
                }
            }
        )
    }

    val activity = LocalActivity.current



    LaunchedEffect(Unit) {

        if (activity != null) {

            val flowId = viewModel.getRandomString(20)
            PhonePeKt.init(
                context = activity,
                merchantId = BuildConfig.PHONEPE_CLIENT_ID,
                flowId = flowId,
                enableLogging = false,
                phonePeEnvironment = PhonePeEnvironment.RELEASE,
                appId = null
            )
        }
        viewModel.loadStates()
    }

    val phonePeLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.StartActivityForResult()
        ) { result ->
            val success = result.resultCode == Activity.RESULT_OK
            viewModel.onPaymentResultV2(success)
        }



    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    EventEffect(
        event = viewModel.uiState.eventCompleted,
        onConsumed = viewModel::onConsumedEventCompleted
    ) {
        // show modal
        showCompletionModal = true
    }

    EventEffect(
        event = viewModel.uiState.eventSubscriptionPayOrder,
        onConsumed = viewModel::onConsumedEventSubscriptionPayOrder
    ) {
        Timber.d("ShiftSelectorModal: eventCompleted")
//        sheetState.hide()
//        onDone(it)

//        it.orderId

        if (activity == null) return@EventEffect



        try {
            PhonePeKt.startCheckoutPage(
                context = context,
                token = it.token,
                orderId = it.orderId,
                activityResultLauncher = phonePeLauncher
            )
        } catch (ex: Exception) {
            viewModel.onPaymentResultV2(false)
            // Transaction could not be started.
            // Either re-init the SDK and call startCheckoutPage again or use other ways to complete your transaction.
        }

    }


//
    BackHandler(enabled = true) {
        Timber.d("haha here")
//        viewModel.onPopBackStack(
//            LocalNavigationState.rootNavigation.getNavController
//                .previousBackStackEntry
//        )


        viewModel.navigateBack()
    }

    Box {
        SubscriptionPackagesScreen(
            uiState = viewModel.uiState,
            snackbarHostState,
//            student = viewModel.uiState.student,
            onClickSubscriptionPackage = {
                viewModel.setSelectedSubscription(it)
                showSubscriptionDialog = it
            },
            onClickLogout = {
                viewModel.bLogout()
            },
            navigateBack = {
                viewModel.navigateBack()
            }
        )

        if (viewModel.uiState.isInProgress) {
            Column(

                Modifier
                    .fillMaxSize()
                    .clickable { }
                    .background(color = Color.Black.copy(alpha = 0.5f)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.width(64.dp),
                )

            }
        }
    }

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionPackagesScreen(
    uiState: SubscriptionPackagesUiState,
    snackbarHostState: SnackbarHostState,
    onClickSubscriptionPackage: (SubscriptionPackageRM) -> Unit = {},
    onClickLogout: () -> Unit = {},
//    student: StudentRM? = null,
    onUpdateUiState: (uiState: SubscriptionPackagesUiState) -> Unit = {},
    navigateBack: () -> Unit = {},

    ) {
    val lazyListState = rememberLazyListState()
    Scaffold(

        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

        topBar = {
            TopAppBar(
                title = { Text("Subscribe") },
                navigationIcon = {
                    if (uiState.clientSubscription?.isActive() == true) {
                        IconButton(onClick = navigateBack) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                        }
                    }
                },
                actions = {
                    if (uiState.clientSubscription?.isActive() != true) {
                        Box(
                            modifier = Modifier
                                .padding(end = TdResDimens.dp20)
                                .wrapContentWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    MaterialTheme.colorScheme.onSurface.copy(
                                        alpha = 0.04f
                                    )
                                )
                                .clickable { onClickLogout() }
                                .padding(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.wrapContentWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                Text(
                                    "logout",
                                    color = TdResColors.StateRed,
                                    style = TdResTextStyles.buttonSmall
                                )

                            }
                        }
                    }
                }
            )
        },
//        floatingActionButton = {
//            FloatingActionButton(onClick = onAdd) {
//                Icon(Icons.Default.Add, contentDescription = null)
//            }
//        }
    ) {

        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

//        Column(
//            modifier = Modifier
//                .padding(padding)
//
//                .fillMaxSize()
//
//                .verticalScroll(rememberScrollState()),
//        ) {
//            SearchBar(uiState.searchQuery, onSearch)


            Spacer(Modifier.height(8.dp))

//            OfficeSelector(
//                modifier = Modifier
//                    .padding(horizontal = 20.dp)
//            )
            for (subscriptionPackage in uiState.packages) {


                SubscriptionPackageCardWidget(
                    primaryColor = if (DataConstants.SubscriptionPackage.PLAN_TYPE_MONTHLY == subscriptionPackage.planType) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                    badgeColor = if (DataConstants.SubscriptionPackage.PLAN_TYPE_MONTHLY == subscriptionPackage.planType) TdResColors.StateSand else TdResColors.StateGreen,
                    features = DataConstants.SubscriptionPackage.PLAN_TYPES_FEATURE_MAP[subscriptionPackage.planType]
                        ?: listOf(),
                    ctaText = DataConstants.SubscriptionPackage.PLAN_TYPES_ACTION_LABEL_MAP[subscriptionPackage.planType]
                        ?: "Select",
                    badgeText = DataConstants.SubscriptionPackage.PLAN_TYPES_BADGE_LABEL_MAP[subscriptionPackage.planType],
                    priceText = "\u20B9${(subscriptionPackage.price ?: 0.0).roundToInt()}${DataConstants.SubscriptionPackage.PLAN_TYPES_METRIC_MAP[subscriptionPackage.planType]}",
                    onClickButton = {
                        onClickSubscriptionPackage(subscriptionPackage)
                    }


                )


            }


        }
    }
}


@Preview(

    heightDp = 1200
)
@Composable
fun SubscriptionPackagesScreenPreview() {


    val snackbarHostState = remember {
        SnackbarHostState(

        )
    }
    ParikshaProLibraryTheme(darkTheme = true) {
        SubscriptionPackagesScreen(
            uiState = SubscriptionPackagesUiState(
                packages = DummyDataSubscriptions.packages
            ),
            snackbarHostState = snackbarHostState
//            student = DummyDataStudent.STUDENT
        )
    }
}