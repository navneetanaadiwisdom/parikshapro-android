package com.parikshapro.library.ui.student.pages.dashboard.account

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import coil3.compose.AsyncImage
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.types.branch.student.STProfileRM
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate

@Composable
fun StudentAccountPage(
    viewModel: STStudentAccountViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState

    // Reload data when navigated back to this page
    LaunchedEffect(Unit) {
        viewModel.loadData()
    }

    StudentAccountScreen(
        uiState = uiState,
        onEditClick = viewModel::onEditClick,
        onSettingsClick = viewModel::onSettingsClick,
        onRetryClick = viewModel::loadData
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentAccountScreen(
    uiState: STStudentAccountUiState,
    onEditClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onRetryClick: () -> Unit = {}
) {
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (uiState.isProfileMissing || uiState.profile == null) {
                            "Account"
                        } else {
                            uiState.profile.firstName.orEmpty().take(8).ifBlank { "Account" }
                        },
                        style = TdResTextStyles.h4SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                actions = {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(TdResDimens.dp24))
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.5f))
                            .padding(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = onEditClick, modifier = Modifier.size(36.dp)) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_edit),
                                contentDescription = "Edit",
                                modifier = Modifier.size(20.dp),
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        VerticalDivider(
                            modifier = Modifier
                                .height(20.dp)
                                .width(1.dp),
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
                        )
                        IconButton(onClick = onSettingsClick, modifier = Modifier.size(36.dp)) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_setting_2),
                                contentDescription = "Settings",
                                modifier = Modifier.size(20.dp),
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(TdResDimens.dp12))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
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
                Spacer(modifier = Modifier.height(TdResDimens.dp16))

                if (uiState.isProfileMissing) {
                    CreateProfileBox(onEditClick)
                } else if (uiState.profile != null) {
                    // Profile Info Section
                    ProfileInfoSection(uiState.profile)

                    Spacer(modifier = Modifier.height(TdResDimens.dp32))

                    // Address Card
                    AddressCard(uiState.profile)

                    Spacer(modifier = Modifier.height(TdResDimens.dp16))

                    // Preparing for Card
                    InfoCard(
                        title = "Preparing for",
                        value = uiState.profile.exam?.takeIf { it.isNotBlank() } ?: "Not specified",
                        iconRes = R.drawable.ic_if_exam,
                        backgroundColor = TdResColors.ParikshaProGreen95,
                        contentColor = TdResColors.ParikshaProGreen30
                    )

                    Spacer(modifier = Modifier.height(TdResDimens.dp16))

                    // Next Payment Card
                    NextPaymentCard(uiState.nextPayment)
                } else if (uiState.isInitialLoaded && uiState.error != null) {
                    ProfileErrorBox(
                        message = uiState.error,
                        onRetryClick = onRetryClick
                    )
                }

                Spacer(modifier = Modifier.height(TdResDimens.dp32))
            }
            
            if (uiState.isInProgress) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = TdResColors.ParikshaProPurple
                )
            }
        }
    }
}

@Composable
fun CreateProfileBox(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = TdResColors.ParikshaProPurple.copy(alpha = 0.05f),
        border = BorderStroke(1.dp, TdResColors.ParikshaProPurple.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier.padding(TdResDimens.dp24),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(TdResColors.ParikshaProPurple.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_add),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = TdResColors.ParikshaProPurple
                )
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp16))
            Text(
                text = "Complete Your Profile",
                style = TdResTextStyles.h5SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(TdResDimens.dp8))
            Text(
                text = "Set up your profile to manage your allocations and payments easily.",
                style = TdResTextStyles.p2,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(modifier = Modifier.height(TdResDimens.dp24))
            Button(
                onClick = onClick,
                shape = RoundedCornerShape(TdResDimens.dp12),
                colors = ButtonDefaults.buttonColors(containerColor = TdResColors.ParikshaProPurple)
            ) {
                Text(text = "Create Profile", style = TdResTextStyles.p1SemiBold, color = Color.White)
            }
        }
    }
}

@Composable
fun ProfileErrorBox(
    message: String,
    onRetryClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier.padding(TdResDimens.dp24),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Unable to load profile",
                style = TdResTextStyles.h5SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(TdResDimens.dp8))
            Text(
                text = message,
                style = TdResTextStyles.p2,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(modifier = Modifier.height(TdResDimens.dp20))
            Button(
                onClick = onRetryClick,
                shape = RoundedCornerShape(TdResDimens.dp12),
                colors = ButtonDefaults.buttonColors(containerColor = TdResColors.ParikshaProPurple)
            ) {
                Text(text = "Retry", style = TdResTextStyles.p1SemiBold, color = Color.White)
            }
        }
    }
}

@Composable
fun ProfileInfoSection(profile: STProfileRM) {
    Column(horizontalAlignment = Alignment.Start) {
        Box {
            val avatarUrl = profile.photoPath?.takeIf { it.isNotBlank() }?.let { path ->
                if (path.startsWith("http://") || path.startsWith("https://")) path
                else DataConstants.URLS.PHOTO + path
            }
            val displayName = profile.getFullName().ifBlank { profile.emailId.orEmpty() }
            Surface(
                modifier = Modifier.size(100.dp),
                shape = RoundedCornerShape(TdResDimens.dp24),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp
            ) {
                if (avatarUrl != null) {
                    AsyncImage(
                        model = avatarUrl,
                        contentDescription = "Profile Photo",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)),
                        contentAlignment = Alignment.Center
                    ) {
                        val initial = displayName.trim().firstOrNull()?.uppercase()
                        if (initial != null) {
                            Text(
                                text = initial,
                                style = TdResTextStyles.h2SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Rounded.Person,
                                contentDescription = "Profile Photo",
                                modifier = Modifier.size(44.dp),
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }
            // Badge
            Surface(
                color = TdResColors.ParikshaProPink,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .size(36.dp)
                    .align(Alignment.BottomEnd)
                    .offset(x = 8.dp, y = 4.dp)
                    .border(2.dp, Color.White, RoundedCornerShape(12.dp))
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_round_apartment_24),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(TdResDimens.dp16))

        Text(
            text = profile.getFullName().ifBlank { "-" },
            style = TdResTextStyles.h4SemiBold.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )

        val joinedDate = profile.registrationDate?.fromIsoToDateOrNull()?.readableDate()
        if (joinedDate != null) {
            Text(
                text = "Joined: $joinedDate",
                style = TdResTextStyles.caption,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }

        val contactInfo = profile.getContactInfo()
        if (contactInfo.isNotBlank()) {
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = contactInfo,
                style = TdResTextStyles.p1SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun AddressCard(profile: STProfileRM) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(TdResDimens.dp20)) {
            Text(
                text = "Address",
                style = TdResTextStyles.p1SemiBold.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(TdResDimens.dp12))

            Row {
                Text(
                    text = "State",
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.width(60.dp)
                )
                Text(
                    text = ": ${profile.state?.takeIf { it.isNotBlank() } ?: "-"}",
                    style = TdResTextStyles.p2SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(modifier = Modifier.height(TdResDimens.dp8))
            Row {
                Text(
                    text = "City",
                    style = TdResTextStyles.p2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.width(60.dp)
                )
                Text(
                    text = ": ${profile.city?.takeIf { it.isNotBlank() } ?: "-"}",
                    style = TdResTextStyles.p2SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun InfoCard(
    title: String,
    value: String,
    iconRes: Int,
    backgroundColor: Color,
    contentColor: Color
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = backgroundColor
    ) {
        Row(
            modifier = Modifier.padding(TdResDimens.dp20),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(TdResDimens.dp12)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = contentColor
                )
            }
            
            Spacer(modifier = Modifier.width(TdResDimens.dp16))
            
            Column {
                Text(
                    text = title,
                    style = TdResTextStyles.caption,
                    color = contentColor.copy(alpha = 0.7f)
                )
                Text(
                    text = value,
                    style = TdResTextStyles.h5SemiBold.copy(fontWeight = FontWeight.Bold),
                    color = contentColor
                )
            }
        }
    }
}

@Composable
fun NextPaymentCard(payment: com.parikshapro.library.types.branch.student.STStudentPendingPaymentRM?) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(TdResDimens.dp24),
        color = TdResColors.ParikshaProYellow95
    ) {
        Row(
            modifier = Modifier.padding(TdResDimens.dp20),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(TdResDimens.dp12)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_payments),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = TdResColors.ParikshaProYellow40
                )
            }
            
            Spacer(modifier = Modifier.width(TdResDimens.dp16))
            
            Column {
                Text(
                    text = "Next Payment",
                    style = TdResTextStyles.caption,
                    color = TdResColors.ParikshaProYellow20.copy(alpha = 0.7f)
                )
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = payment?.amountDueFormatted ?: "₹0",
                        style = TdResTextStyles.h5SemiBold.copy(fontWeight = FontWeight.Bold),
                        color = TdResColors.ParikshaProYellow20
                    )
                    Spacer(modifier = Modifier.width(TdResDimens.dp8))
                    Icon(
                        painter = painterResource(id = R.drawable.ic_if_calendar),
                        contentDescription = null,
                        modifier = Modifier.size(14.dp).padding(bottom = 2.dp),
                        tint = TdResColors.ParikshaProYellow20
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = payment?.dueDateDisplay ?: "-",
                        style = TdResTextStyles.caption,
                        color = TdResColors.ParikshaProYellow20,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentAccountPagePreview() {
    ParikshaProLibraryTheme {
        StudentAccountScreen(
            uiState = STStudentAccountUiState(
                isInitialLoaded = true,
                profile = STProfileRM(
                    firstName = "Sonu",
                    lastName = "Nigam",
                    emailId = "nigam@gmail.com",
                    contact = "8581-816-866",
                    address = "Shop No.3, Ali Sermik Nagar, Kurla,",
                    city = "Mumbai",
                    exam = "CAT",
                    registrationDate = "2024-11-06T10:00:00.000+0000"
                )
            )
        )
    }
}
