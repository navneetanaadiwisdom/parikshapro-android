package com.parikshapro.library.ui.student.pages.dashboard.home

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Badge
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.branch.student.STDummyDataPayment
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import androidx.navigation.NavBackStackEntry
import com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM
import com.parikshapro.library.ui.student.pages.dashboard.home.args.STStudentHomeArgsResultWatcher
import com.parikshapro.library.ui.student.pages.dashboard.home.parts.*
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 08-09-2026
 */
@Composable
fun StudentHomePage(
    entry: NavBackStackEntry? = null,
    viewModel: StudentHomeViewModel = hiltViewModel(),
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    val uiState = viewModel.uiState

    STStudentHomeArgsResultWatcher(entry) { result ->
        if (result.unreadCount != null) {
            viewModel.updateUnreadCount(result.unreadCount)
        }
        viewModel.loadData()
    }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    StudentHomeScreen(
        uiState = uiState,
        onJoinNewSpace = viewModel::onJoinNewSpace,
        onSeeAllPendingSeatPayments = viewModel::onSeeAllPendingSeatPayments,
        onSeeAllPendingLockerPayments = viewModel::onSeeAllPendingLockerPayments,
        onSeeAllNotifications = viewModel::onSeeAllNotifications,
        onAccountClick = viewModel::onAccountClick,
        onPaymentClick = viewModel::onPaymentClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentHomeScreen(
    uiState: StudentHomeUiState,
    onJoinNewSpace: () -> Unit = {},
    onSeeAllPendingSeatPayments: () -> Unit = {},
    onSeeAllPendingLockerPayments: () -> Unit = {},
    onSeeAllNotifications: () -> Unit = {},
    onAccountClick: () -> Unit = {},
    onPaymentClick: (STStudentPendingPaymentRM) -> Unit = {}
) {

    val lazyListState = rememberLazyListState()
    val isScrolled by remember {
        derivedStateOf {
            (lazyListState.firstVisibleItemIndex > 0) || (lazyListState.firstVisibleItemScrollOffset > 0)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        topBar = {
            val backgroundColor by animateColorAsState(
                targetValue = if (isScrolled) MaterialTheme.colorScheme.surface else Color.Transparent,
                label = "topBarBackground"
            )


            TopAppBar(
                title = {
                    Image(
                        painter = painterResource(id = R.drawable.pariksha_pro),
                        contentDescription = "Pariksha Pro",
                        modifier = Modifier.height(TdResDimens.dp32)
                    )
                },
                actions = {
                    /*Box(
                        modifier = Modifier
                            .padding(end = TdResDimens.dp8)
                            .clickable { onAccountClick() }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(TdResDimens.dp44)
                                .background(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_security_user_outlined),
                                contentDescription = "Account",
                                modifier = Modifier.size(24.dp),
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }*/

                    Box(
                        modifier = Modifier
                            .padding(end = TdResDimens.dp24)
                            .clickable { onSeeAllNotifications() }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(TdResDimens.dp44)
                                .background(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_notification),
                                contentDescription = "Notifications",
                                modifier = Modifier.size(TdResDimens.dp24),
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        // Unread Badge
                        if (uiState.unreadNotificationCount > 0) {
                            Badge(
                                modifier = Modifier.align(Alignment.TopEnd),
                                containerColor = TdResColors.ParikshaProPink,
                                contentColor = Color.White
                            ) {
                                Text(
                                    text = if (uiState.unreadNotificationCount > 99) "99+" else uiState.unreadNotificationCount.toString()
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            state = lazyListState,
            contentPadding = PaddingValues(
                start = TdResDimens.dp24,
                end = TdResDimens.dp24,
                top = paddingValues.calculateTopPadding(),
                bottom = TdResDimens.dp24
            ),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp24)
        ) {
            // Join new space card
            item {
                Spacer(modifier = Modifier.height(TdResDimens.dp8))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(TdResDimens.dp24))
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    TdResColors.ParikshaProPurple60,
                                    TdResColors.ParikshaProPurple30
                                )
                            )
                        )
                        .clickable { onJoinNewSpace() }
                ) {
                    Row(
                        modifier = Modifier
                            .padding(TdResDimens.dp20)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Join new space",
                                style = TdResTextStyles.h5SemiBold,
                                color = Color.White
                            )
                            Text(
                                text = "Join using Library Id Provided",
                                style = TdResTextStyles.caption,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(TdResDimens.dp44)
                                .background(
                                    color = Color.White.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(TdResDimens.dp12)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_rounded_person_add_24),
                                contentDescription = null,
                                modifier = Modifier.size(TdResDimens.dp24),
                                tint = Color.White
                            )
                        }
                    }
                }
            }

            // Recent Activities
            if (uiState.recentActivities.isEmpty()) {
                if (!uiState.isInProgress) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = TdResDimens.dp32),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No activities so far",
                                style = TdResTextStyles.p1,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            } else {
                item {
                    STHomeRecentActivitiesSection(
                        recentActivities = uiState.recentActivities,
                        onSeeAll = onSeeAllNotifications
                    )
                }
            }

            // Pending Seat Payments
            item {
                STHomePendingSeatPaymentsSection(
                    isInProgress = uiState.isInProgress,
                    pendingPayments = uiState.pendingSeatPayments,
                    onSeeAll = onSeeAllPendingSeatPayments,
                    onPaymentClick = onPaymentClick
                )
            }

            // Pending Locker Payments
            item {
                STHomePendingLockerPaymentsSection(
                    isInProgress = uiState.isInProgress,
                    pendingPayments = uiState.pendingLockerPayments,
                    onSeeAll = onSeeAllPendingLockerPayments,
                    onPaymentClick = onPaymentClick
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentHomeScreenPreview() {
    ParikshaProLibraryTheme {
        StudentHomeScreen(
            uiState = StudentHomeUiState(
                pendingSeatPayments = STDummyDataPayment.PENDING_SEAT_PAYMENTS_LIST,
                pendingLockerPayments = STDummyDataPayment.PENDING_LOCKER_PAYMENTS_LIST,
                recentActivities = com.parikshapro.library.data.dummy.branch.student.STDummyDataNotification.NOTIFICATIONS.take(2)
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudentHomeScreenEmptyPreview() {
    ParikshaProLibraryTheme {
        StudentHomeScreen(
            uiState = StudentHomeUiState(
                pendingSeatPayments = emptyList(),
                pendingLockerPayments = emptyList(),
                recentActivities = emptyList()
            )
        )
    }
}

