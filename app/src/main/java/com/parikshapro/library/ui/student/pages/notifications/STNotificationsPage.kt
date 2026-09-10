package com.parikshapro.library.ui.student.pages.notifications

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STNotificationRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 10-09-2026
 */
@Composable
fun STNotificationsPage(
    viewModel: STNotificationsViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState

    STNotificationsScreen(
        uiState = uiState,
        onBack = viewModel::navigateBack,
        onMarkAllAsRead = viewModel::markAllAsRead,
        onNotificationClick = { viewModel.markAsRead(it) }
    )
}

@Composable
fun STNotificationsScreen(
    uiState: STNotificationsUiState,
    onBack: () -> Unit = {},
    onMarkAllAsRead: () -> Unit = {},
    onNotificationClick: (STNotificationRM) -> Unit = {}
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = TdResDimens.dp24)
        ) {
            Spacer(modifier = Modifier.height(TdResDimens.dp24))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Notifications",
                        style = TdResTextStyles.h4SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (uiState.unreadCount > 0) {
                        Spacer(modifier = Modifier.width(TdResDimens.dp8))
                        Surface(
                            color = TdResColors.ParikshaProPink,
                            shape = CircleShape,
                            modifier = Modifier.size(24.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${uiState.unreadCount}",
                                    style = TdResTextStyles.caption.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(TdResDimens.dp36)
                        .background(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                            shape = CircleShape
                        ),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_cancel),
                        contentDescription = "Close",
                        modifier = Modifier.size(TdResDimens.dp20),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp32))

            if (uiState.isInProgress && uiState.notifications.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = TdResColors.ParikshaProPurple)
                }
            } else if (uiState.notifications.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = "No notifications yet", style = TdResTextStyles.p1)
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(TdResDimens.dp4),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(uiState.notifications) { notification ->
                        STNotificationItem(
                            notification = notification,
                            onClick = { onNotificationClick(notification) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun STNotificationItem(
    notification: STNotificationRM,
    onClick: () -> Unit = {}
) {
    val isUnread = notification.studentRead != true
    val iconRes = notification.iconRes

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = if (isUnread) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.03f) else Color.Transparent
    ) {
        Row(
            modifier = Modifier.padding(TdResDimens.dp12),
            verticalAlignment = Alignment.Top
        ) {
            // Icon with unread dot
            Box {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                            shape = RoundedCornerShape(TdResDimens.dp16)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                    )
                }
                if (isUnread) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 2.dp, end = 2.dp)
                            .size(10.dp)
                            .background(TdResColors.ParikshaProPink, CircleShape)
                    )
                }
            }

            Spacer(modifier = Modifier.width(TdResDimens.dp12))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = notification.title ?: "",
                    style = TdResTextStyles.p1SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_calendar),
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = notification.dateDisplay,
                        style = TdResTextStyles.caption,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                    )
                }
            }

            // Optional Right Image (Library/Space photo)
            if (notification.type?.contains("REQUEST") == true) {
                Spacer(modifier = Modifier.width(8.dp))
                Image(
                    painter = painterResource(id = R.drawable.student_main), // Placeholder
                    contentDescription = null,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun STNotificationsPagePreview() {
    ParikshaProLibraryTheme {
        STNotificationsScreen(
            uiState = STNotificationsUiState(
                unreadCount = 2,
                notifications = com.parikshapro.library.data.dummy.branch.student.STDummyDataNotification.NOTIFICATIONS
            )
        )
    }
}
