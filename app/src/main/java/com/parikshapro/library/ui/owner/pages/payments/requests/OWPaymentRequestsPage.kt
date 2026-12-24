package com.parikshapro.library.ui.owner.pages.payments.requests

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import com.parikshapro.library.ui.nav.LocalNavigationState
import com.parikshapro.library.ui.owner.pages.payments.requests.args.OWPaymentRequestsArgsResultWatcher
import com.parikshapro.library.ui.owner.pages.payments.requests.parts.OWPaymentRequestItem
import com.parikshapro.library.ui.owner.sections.office.selector.OfficeSelector
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 21-09-2026
 */
@Composable
fun OWPaymentRequestsPage(
    viewModel: OWPaymentRequestsViewModel
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }
    val navController = LocalNavigationState.rootNavigation.getNavController

    BackHandler(enabled = true) {
        viewModel.navigateBack()
    }

    OWPaymentRequestsArgsResultWatcher(navController.currentBackStackEntry) {
        viewModel.reloadRequests()
    }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    OWPaymentRequestsScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBackClick = viewModel::navigateBack,
        onItemClick = viewModel::navigateToDetail
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWPaymentRequestsScreen(
    uiState: OWPaymentRequestsUiState,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onBackClick: () -> Unit = {},
    onItemClick: (OWPaymentRequestRM) -> Unit = {}
) {
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        uiState.title,
                        style = TdResTextStyles.h5Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Office Selector (Purple Solid Pill)
            OfficeSelector(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = TdResDimens.dp24, vertical = TdResDimens.dp8),
                isSolid = true,
                isAddMode = false,
                colorPrimary = TdResColors.ParikshaProPurple,
                isMock = false
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(TdResDimens.dp24),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
            ) {
                items(
                    items = uiState.requests,
                    key = { "${it.kind.orEmpty()}_${it.id ?: it.hashCode()}" }
                ) { request ->
                    OWPaymentRequestItem(
                        request = request,
                        onExtend = { onItemClick(request) }
                    )
                }

                if (uiState.requests.isEmpty() && !uiState.isLoading) {
                    item {
                        Box(modifier = Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                            Text("No pending payment requests", style = TdResTextStyles.p1, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                        }
                    }
                }
            }
        }

        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = TdResColors.ParikshaProPurple)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OWPaymentRequestsPagePreview() {
    ParikshaProLibraryTheme {
        OWPaymentRequestsScreen(
            uiState = OWPaymentRequestsUiState(
                isLoading = false,
                requests = com.parikshapro.library.data.dummy.branch.owner.OWDummyDataPaymentRequest.PAYMENT_REQUESTS,
                title = "Seat Payment Requests"
            )
        )
    }
}
