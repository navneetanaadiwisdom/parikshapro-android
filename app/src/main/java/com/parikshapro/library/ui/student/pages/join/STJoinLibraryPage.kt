package com.parikshapro.library.ui.student.pages.join

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.images.SquareImageWidget
import com.parikshapro.library.ui.widgets.v2.buttons.AppIconButtonV2Widget
import com.parikshapro.library.ui.widgets.v2.buttons.SolidButtonV2Widget
import com.parikshapro.library.ui.student.widgets.info.STInfoRowWidget
import com.parikshapro.library.ui.student.pages.join.parts.STJoinLibraryAlerts
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 24-08-2026
 */

@Composable
fun STJoinLibraryPage(
    viewModel: STJoinLibraryViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onNavigateToDashboard: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val uiState = viewModel.uiState

    STJoinLibraryScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onSearch = viewModel::searchLibrary,
        onJoin = viewModel::joinLibrary,
        onBack = onBack,
        onClearSearch = viewModel::clearSearch
    )

    STJoinLibraryAlerts(
        isSuccess = uiState.isJoinRequestSuccess,
        isAlreadyJoined = uiState.isAlreadyJoined,
        isAlreadyRequested = uiState.isAlreadyRequested,
        onGoToSpace = onNavigateToDashboard,
        onDismiss = viewModel::onDismissAlerts
    )

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) { message ->
        snackbarHostState.showSnackbar(message)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun STJoinLibraryScreen(
    uiState: STJoinLibraryUiState,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onSearchQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    onJoin: () -> Unit,
    onBack: () -> Unit,
    onClearSearch: () -> Unit
) {
    val scrollState = rememberScrollState()
    val isScrolled by remember {
        derivedStateOf {
            scrollState.value > 0
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
            .imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            val backgroundColor by animateColorAsState(
                targetValue = if (isScrolled) MaterialTheme.colorScheme.surface else Color.Transparent,
                label = "topBarBackground"
            )

            TopAppBar(
                title = {
                    Text(
                        "Join Library",
                        style = TdResTextStyles.h3SemiBold,
                    )
                },
                navigationIcon = {

                },
                actions = {
                    AppIconButtonV2Widget(
                        modifier = Modifier
                        .padding(end = TdResDimens.dp20),
                        icon = {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_cancel),
                                contentDescription = "Back",
                                modifier = Modifier.size(TdResDimens.dp24)
                            )
                        },
                        onClick = onBack
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor
                ),
                modifier = Modifier.padding(horizontal = TdResDimens.dp8)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(scrollState)
                .padding(horizontal = TdResDimens.dp24)
        ) {
            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            
            Text(
                text = "Search Library",
                style = TdResTextStyles.p2,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            
            Spacer(modifier = Modifier.height(TdResDimens.dp8))

            // Search Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(TdResDimens.dp24)
                    )
                    .padding(horizontal = TdResDimens.dp16),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_search),
                        contentDescription = null,
                        tint = TdResColors.ParikshaProPurple,
                        modifier = Modifier.size(TdResDimens.dp24)
                    )
                    
                    TextField(
                        value = uiState.searchQuery,
                        onValueChange = onSearchQueryChange,
                        modifier = Modifier.weight(1f),
                        placeholder = {
                            Text("Type library Id ..", style = TdResTextStyles.p1)
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                        ),
                        singleLine = true,
                        textStyle = TdResTextStyles.p1
                    )

                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = if (uiState.libraryResult != null) onClearSearch else onSearch,
                            modifier = Modifier
                                .size(36.dp)
                                .background(
                                    color = TdResColors.ParikshaProPurple,
                                    shape = CircleShape
                                )
                        ) {
                            if (uiState.libraryResult != null) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Clear",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            } else {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_if_arrow_right),
                                    contentDescription = "Search",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp).rotate(-90f)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp24))

            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    color = TdResColors.ParikshaProPurple
                )
            } else if (uiState.libraryResult != null) {
                LibraryResultCard(
                    tenant = uiState.libraryResult,
                    onJoin = onJoin,
                    isAlreadyJoined = uiState.isAlreadyJoined,
                    isAlreadyRequested = uiState.isAlreadyRequested
                )
            }
        }
    }
}

@Composable
fun LibraryResultCard(
    tenant: STTenantRM,
    onJoin: () -> Unit,
    isAlreadyJoined: Boolean = false,
    isAlreadyRequested: Boolean = false
) {
    val buttonEnabled = !isAlreadyJoined && !isAlreadyRequested
    val buttonLabel = when {
        isAlreadyJoined -> "Already Joined"
        isAlreadyRequested -> "Request Pending"
        else -> "Join Library"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(TdResDimens.dp16),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        )
    ) {
        Column(
            modifier = Modifier.padding(TdResDimens.dp16)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                SquareImageWidget(
                    imageUrl = tenant.logoPath,
                    placeholderName = tenant.organizationName,
                    size = 48.dp
                )
                
                Spacer(modifier = Modifier.width(TdResDimens.dp12))
                
                Column {
                    Text(
                        text = "Library",
                        style = TdResTextStyles.h6,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    Text(
                        text = tenant.organizationName ?: "Unknown Library",
                        style = TdResTextStyles.h5Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp16))

            // Contact info section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(TdResDimens.dp12),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.02f)
                )
            ) {
                Column(modifier = Modifier.padding(TdResDimens.dp12)) {
                    STInfoRowWidget(label = "Email", value = (tenant.emailId ?: "-"))
                    STInfoRowWidget(label = "Phone", value = tenant.contact ?: "-")
                    STInfoRowWidget(label = "Whatsapp", value = tenant.whatsAppContact ?: "-")
                }
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp12))

            // Address section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(TdResDimens.dp12),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.02f)
                )
            ) {
                Column(modifier = Modifier.padding(TdResDimens.dp12)) {
                    Text(
                        text = "Address",
                        style = TdResTextStyles.h6Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    STInfoRowWidget(label = "State", value = tenant.state ?: "-")
                    STInfoRowWidget(label = "City", value = tenant.city ?: "-")
                }
            }

            Spacer(modifier = Modifier.height(TdResDimens.dp24))

            SolidButtonV2Widget(
                label = buttonLabel,
                onClick = onJoin,
                modifier = Modifier.fillMaxWidth(),
                colorPrimary = TdResColors.ParikshaProPurple,
                enabled = buttonEnabled
            )
            
            Spacer(modifier = Modifier.height(TdResDimens.dp8))
            
            Text(
                text = if (buttonEnabled) "The library owner will be notified after this" else "You have already interacted with this library",
                style = TdResTextStyles.p2,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun STJoinLibraryScreenPreview() {
    ParikshaProLibraryTheme {
        STJoinLibraryScreen(
            uiState = STJoinLibraryUiState(
                searchQuery = "lib123",
                libraryResult = com.parikshapro.library.data.dummy.branch.student.STDummyDataTenant.SEARCH_RESULT
            ),
            onSearchQueryChange = {},
            onSearch = {},
            onJoin = {},
            onBack = {},
            onClearSearch = {}
        )
    }
}
