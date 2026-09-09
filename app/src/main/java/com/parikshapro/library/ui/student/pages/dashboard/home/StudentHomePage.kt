package com.parikshapro.library.ui.student.pages.dashboard.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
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
        onPaymentClick = viewModel::onPaymentClick,
        snackbarHostState = snackbarHostState
    )
}

@Composable
fun StudentHomeScreen(
    uiState: StudentHomeUiState,
    onJoinNewSpace: () -> Unit = {},
    onSeeAllPendingSeatPayments: () -> Unit = {},
    onSeeAllPendingLockerPayments: () -> Unit = {},
    onPaymentClick: (com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM) -> Unit = {},
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    val notificationIcon = R.drawable.ic_if_clock // placeholder

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(
                start = TdResDimens.dp24,
                end = TdResDimens.dp24,
                top = TdResDimens.dp16,
                bottom = TdResDimens.dp24
            ),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp24)
        ) {
            // Top Bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.pariksha_pro),
                        contentDescription = "Pariksha Pro",
                        modifier = Modifier.height(TdResDimens.dp32)
                    )
                    
                    Box {
                        IconButton(
                            onClick = { /* TODO */ },
                            modifier = Modifier
                                .size(TdResDimens.dp44)
                                .background(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                                    shape = CircleShape
                                )
                        ) {
                            Icon(
                                painter = painterResource(id = notificationIcon),
                                contentDescription = "Notifications",
                                modifier = Modifier.size(TdResDimens.dp24),
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        // Red Dot
                        Box(
                            modifier = Modifier
                                .size(TdResDimens.dp10)
                                .align(Alignment.TopEnd)
                                .background(color = TdResColors.ParikshaProPink, shape = CircleShape)
                                .border(BorderStroke(1.dp, Color.White), CircleShape)
                        )
                    }
                }
            }

            // Join new space card
            item {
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
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.03f),
                            shape = RoundedCornerShape(TdResDimens.dp24)
                        )
                        .border(
                            BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)),
                            shape = RoundedCornerShape(TdResDimens.dp24)
                        )
                        .padding(TdResDimens.dp16)
                ) {
                    STHomeSectionHeader(
                        title = "Recent Activities",
                        onSeeAll = { /* TODO */ }
                    )
                    
                    Spacer(modifier = Modifier.height(TdResDimens.dp12))
                    
                    STRecentActivityItem(
                        title = "Congrats !!, You seat has been updated to 23 in Andh Library",
                        date = "Friday, 14 October",
                        icon = R.drawable.ic_if_book_saved
                    )
                    
                    STRecentActivityItem(
                        title = "Locker No. 12 is assigned in Andh Library",
                        date = "Monday, 11 October",
                        icon = R.drawable.ic_if_lock
                    )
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

            if (uiState.isInProgress) {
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
            
            if (!uiState.isInProgress) {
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
                pendingLockerPayments = STDummyDataPayment.PENDING_LOCKER_PAYMENTS_LIST
            )
        )
    }
}
