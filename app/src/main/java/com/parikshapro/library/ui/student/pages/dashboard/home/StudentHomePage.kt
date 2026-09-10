package com.parikshapro.library.ui.student.pages.dashboard.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.data.dummy.branch.student.STDummyDataPayment
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.student.pages.dashboard.home.parts.STHomeSectionHeader
import com.parikshapro.library.ui.student.pages.dashboard.home.parts.STRecentActivityItem
import com.parikshapro.library.ui.sections.payments.parts.STStudentPendingPaymentItemCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 08-09-2026
 */
@Composable
fun StudentHomePage(
    viewModel: StudentHomeViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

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
        onPaymentClick = viewModel::onPaymentClick,
        snackbarHostState = snackbarHostState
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
    onPaymentClick: (com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM) -> Unit = {},
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Image(
                        painter = painterResource(id = R.drawable.pariksha_pro),
                        contentDescription = "Pariksha Pro",
                        modifier = Modifier.height(TdResDimens.dp32)
                    )
                },
                actions = {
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
                                painter = painterResource(id = R.drawable.ic_if_info_circle),
                                contentDescription = "Notifications",
                                modifier = Modifier.size(TdResDimens.dp24),
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        // Unread Badge
                        if (uiState.unreadNotificationCount > 0) {
                            Box(
                                modifier = Modifier
                                    .size(TdResDimens.dp10)
                                    .align(Alignment.TopEnd)
                                    .background(color = TdResColors.ParikshaProPink, shape = CircleShape)
                                    .border(BorderStroke(1.dp, Color.White), CircleShape)
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.onSurface
                ),
                windowInsets = WindowInsets(0)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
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
            if (uiState.recentActivities.isNotEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.03f),
                                shape = RoundedCornerShape(TdResDimens.dp24)
                            )
                            .border(
                                BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)
                                ),
                                shape = RoundedCornerShape(TdResDimens.dp24)
                            )
                            .padding(TdResDimens.dp16)
                    ) {
                        STHomeSectionHeader(
                            title = "Recent Activities",
                            onSeeAll = onSeeAllNotifications
                        )

                        Spacer(modifier = Modifier.height(TdResDimens.dp12))

                        uiState.recentActivities.forEach { notification ->
                            STRecentActivityItem(notification = notification)
                        }
                    }
                }
            }

            // Pending Seat Payments
            item {
                STHomeSectionHeader(
                    title = "Pending Seat Payments",
                    icon = R.drawable.ic_if_book_saved,
                    onSeeAll = onSeeAllPendingSeatPayments
                )
            }

            if (uiState.isInProgress && uiState.pendingSeatPayments.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = TdResColors.ParikshaProPurple)
                    }
                }
            } else {
                val seatPayments = uiState.pendingSeatPayments.take(2)
                items(seatPayments) { payment ->
                    STStudentPendingPaymentItemCard(
                        payment = payment,
                        onClick = { onPaymentClick(payment) }
                    )
                }
            }

            // Pending Locker Payments
            item {
                STHomeSectionHeader(
                    title = "Pending Locker Payments",
                    icon = R.drawable.ic_if_lock,
                    onSeeAll = onSeeAllPendingLockerPayments
                )
            }
            
            if (!uiState.isInProgress || uiState.pendingLockerPayments.isNotEmpty()) {
                val lockerPayments = uiState.pendingLockerPayments.take(2)
                items(lockerPayments) { payment ->
                    STStudentPendingPaymentItemCard(
                        payment = payment,
                        onClick = { onPaymentClick(payment) }
                    )
                }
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
