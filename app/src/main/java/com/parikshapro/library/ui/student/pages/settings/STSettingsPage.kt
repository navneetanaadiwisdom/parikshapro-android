package com.parikshapro.library.ui.student.pages.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 25-09-2026
 */
@Composable
fun STSettingsPage(
    viewModel: STSettingsViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onSnackbarDismiss
    ) { message ->
        snackbarHostState.showSnackbar(message)
    }

    STSettingsScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onClose = viewModel::navigateBack,
        onHelpCenterClick = viewModel::onHelpCenterClick,
        onGetSupportClick = viewModel::onGetSupportClick,
        onChangePasswordClick = viewModel::onChangePasswordClick,
        onRefundPolicyClick = viewModel::onRefundPolicyClick,
        onPrivacyPolicyClick = viewModel::onPrivacyPolicyClick,
        onLogoutClick = viewModel::onLogoutClick,
        onConfirmLogout = viewModel::confirmLogout,
        onDismissLogoutDialog = viewModel::dismissLogoutDialog
    )
}

@Composable
fun STSettingsScreen(
    uiState: STSettingsUiState,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onClose: () -> Unit = {},
    onHelpCenterClick: () -> Unit = {},
    onGetSupportClick: () -> Unit = {},
    onChangePasswordClick: () -> Unit = {},
    onRefundPolicyClick: () -> Unit = {},
    onPrivacyPolicyClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {},
    onConfirmLogout: () -> Unit = {},
    onDismissLogoutDialog: () -> Unit = {}
) {
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(horizontal = TdResDimens.dp24)
            ) {
                Spacer(modifier = Modifier.height(TdResDimens.dp24))

                // Header Top Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Settings",
                        style = TdResTextStyles.h4SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    IconButton(
                        onClick = onClose,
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

                Spacer(modifier = Modifier.height(TdResDimens.dp28))

                // Support Section
                SettingsSectionHeader(title = "Support")
                Spacer(modifier = Modifier.height(TdResDimens.dp8))
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        SettingsOptionRow(
                            iconRes = R.drawable.ic_st_help_center,
                            title = "Help Center",
                            onClick = onHelpCenterClick
                        )
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = TdResDimens.dp16),
                            thickness = 0.8.dp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)
                        )
                        SettingsOptionRow(
                            iconRes = R.drawable.ic_st_get_support,
                            title = "Get Support",
                            onClick = onGetSupportClick
                        )
                    }
                }

                Spacer(modifier = Modifier.height(TdResDimens.dp24))

                // Account Section
                SettingsSectionHeader(title = "Account")
                Spacer(modifier = Modifier.height(TdResDimens.dp8))
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SettingsOptionRow(
                        iconRes = R.drawable.ic_st_change_password,
                        title = "Change Password",
                        onClick = onChangePasswordClick
                    )
                }

                Spacer(modifier = Modifier.height(TdResDimens.dp24))

                // More Section
                SettingsSectionHeader(title = "More")
                Spacer(modifier = Modifier.height(TdResDimens.dp8))
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        SettingsOptionRow(
                            iconRes = R.drawable.ic_st_refund_policy,
                            title = "Refund Policy",
                            onClick = onRefundPolicyClick
                        )
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = TdResDimens.dp16),
                            thickness = 0.8.dp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)
                        )
                        SettingsOptionRow(
                            iconRes = R.drawable.ic_st_privacy_policy,
                            title = "Privacy Policy",
                            onClick = onPrivacyPolicyClick
                        )
                    }
                }

                Spacer(modifier = Modifier.height(TdResDimens.dp32))

                // App Version
                Text(
                    text = "version ${uiState.versionName}",
                    style = TdResTextStyles.caption,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(TdResDimens.dp12))

                // Logout Button
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onLogoutClick() }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = TdResDimens.dp16),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Logout",
                            style = TdResTextStyles.p1SemiBold.copy(fontWeight = FontWeight.SemiBold),
                            color = TdResColors.StateRed
                        )
                    }
                }

                Spacer(modifier = Modifier.height(TdResDimens.dp32))
            }
        }
    }

    if (uiState.showLogoutDialog) {
        AlertDialog(
            onDismissRequest = onDismissLogoutDialog,
            title = {
                Text(
                    text = "Logout",
                    style = TdResTextStyles.h5SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to log out of your account?",
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            },
            confirmButton = {
                TextButton(onClick = onConfirmLogout) {
                    Text(
                        text = "Logout",
                        style = TdResTextStyles.p1SemiBold,
                        color = TdResColors.StateRed
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = onDismissLogoutDialog) {
                    Text(
                        text = "Cancel",
                        style = TdResTextStyles.p1,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(TdResDimens.dp20)
        )
    }
}

@Composable
fun SettingsSectionHeader(title: String) {
    Text(
        text = title,
        style = TdResTextStyles.p2.copy(fontWeight = FontWeight.Medium),
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
        modifier = Modifier.padding(start = 4.dp)
    )
}

@Composable
fun SettingsOptionRow(
    iconRes: Int,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = TdResDimens.dp20, vertical = TdResDimens.dp18),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = title,
            modifier = Modifier.size(22.dp),
            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
        )

        Spacer(modifier = Modifier.width(TdResDimens.dp16))

        Text(
            text = title,
            style = TdResTextStyles.p1.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )

        Icon(
            painter = painterResource(id = R.drawable.ic_if_arrow_right),
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun STSettingsPagePreview() {
    ParikshaProLibraryTheme {
        STSettingsScreen(
            uiState = STSettingsUiState(
                versionName = "1.0.23"
            )
        )
    }
}
