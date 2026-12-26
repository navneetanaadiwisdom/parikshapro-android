package com.parikshapro.library.ui.owner.pages.payments.requests.detail

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.parikshapro.library.R
import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.students.parts.StudentAvatarWidget
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.images.FullScreenImageDialog
import com.parikshapro.library.ui.widgets.inputs.TdDatePickerField
import com.parikshapro.library.ui.widgets.inputs.TdOutlinedTextField
import com.parikshapro.library.ui.widgets.notifications.isDecidedRequestStatus
import com.parikshapro.library.ui.widgets.notifications.notificationStatusColor
import com.parikshapro.library.ui.widgets.notifications.requestStatusLabel
import com.parikshapro.library.utils.UtilDate.readableDate
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 21-09-2026
 */
@Composable
fun OWPaymentRequestDetailPage(
    viewModel: OWPaymentRequestDetailViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    BackHandler(enabled = true) {
        viewModel.navigateBack()
    }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    OWPaymentRequestDetailScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBackClick = viewModel::navigateBack,
        onApprove = viewModel::approveRequest,
        onReject = viewModel::rejectRequest,
        onValidFromChange = viewModel::onValidFromChange,
        onValidToChange = viewModel::onValidToChange
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OWPaymentRequestDetailScreen(
    uiState: OWPaymentRequestDetailUiState,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onBackClick: () -> Unit = {},
    onApprove: () -> Unit = {},
    onReject: () -> Unit = {},
    onValidFromChange: (Date?) -> Unit = {},
    onValidToChange: (Date?) -> Unit = {}
) {
    val title = when (uiState.request?.kind ?: uiState.kind) {
        DataConstants.PaymentRequest.KIND_SEAT -> "Seat Payment Request"
        DataConstants.PaymentRequest.KIND_LOCKER -> "Locker Payment Request"
        else -> "Payment Request"
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        title,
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
        val scrollState = rememberScrollState()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(TdResDimens.dp24),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp24)
        ) {
            val request = uiState.request ?: return@Column
            val student = request.student
            val isSeat = request.kind == "SEAT"
            val isSeatOrLocker = request.kind == DataConstants.PaymentRequest.KIND_SEAT
                    || request.kind == DataConstants.PaymentRequest.KIND_LOCKER
            val isDecided = isDecidedRequestStatus(request.status)
            val paymentStatusPeriod = if (isSeatOrLocker) {
                val from = uiState.validFrom.readableDate(SimpleDateFormat("d MMM", Locale.getDefault()))
                val to = uiState.validTo.readableDate(SimpleDateFormat("d MMM", Locale.getDefault()))
                if (from != null && to != null) "$from - $to" else "-"
            } else {
                request.periodDisplay
            }

            // 1. Student Info Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(TdResDimens.dp24),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f)
            ) {
                Row(
                    modifier = Modifier.padding(TdResDimens.dp16),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
                ) {
                    StudentAvatarWidget(
                        photoPath = student?.photoPath,
                        size = 48.dp,
                        name = student?.getFullName(),
                        isCircular = true
                    )
                    Column {
                        Text(
                            text = student?.getFirstAndLastName() ?: "Student",
                            style = TdResTextStyles.p1SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = student?.getContactInfo() ?: "",
                            style = TdResTextStyles.caption,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            }

            // 2. Allocation Info Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(TdResDimens.dp24),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
            ) {
                Column(modifier = Modifier.padding(TdResDimens.dp20), verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = if (isSeat) R.drawable.ic_if_book_saved else R.drawable.ic_if_lock),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(TdResDimens.dp8))
                        Text(
                            text = if (isSeat) "Seat Allocation" else "Locker Allocation",
                            style = TdResTextStyles.p2,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    Text(
                        text = uiState.officeName?.takeIf { it.isNotBlank() }
                            ?: request.tenantId?.takeIf { it.isNotBlank() }
                            ?: "-",
                        style = TdResTextStyles.h6Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(TdResDimens.dp28)
                                .background(color = if (isSeat) TdResColors.ParikshaProPink else TdResColors.CameraBlue, shape = CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = (if (isSeat) request.seatNumber else request.lockerNumber)?.toString() ?: "",
                                style = TdResTextStyles.buttonSmall,
                                color = Color.White
                            )
                        }
                        repeat(2) {
                            Spacer(modifier = Modifier.width(TdResDimens.dp4))
                            Box(
                                modifier = Modifier
                                    .size(TdResDimens.dp28)
                                    .background(color = (if (isSeat) TdResColors.ParikshaProPink else TdResColors.CameraBlue).copy(alpha = 0.15f), shape = CircleShape)
                            )
                        }
                    }

                    if (isSeat && uiState.shiftNames.isNotEmpty()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            uiState.shiftNames.forEach { shift ->
                                Box(
                                    modifier = Modifier
                                        .background(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(text = shift, style = TdResTextStyles.caption, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
                                }
                            }
                        }
                    }
                }
            }

            // 3. Payment Status Card
            Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Payment Status", style = TdResTextStyles.p1SemiBold, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                    if (isDecided) {
                        Text(
                            text = requestStatusLabel(request.status),
                            style = TdResTextStyles.p2,
                            color = notificationStatusColor(request.status)
                        )
                    }
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(TdResDimens.dp24),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.02f)
                ) {
                    Row(
                        modifier = Modifier.padding(TdResDimens.dp20),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = paymentStatusPeriod,
                                style = TdResTextStyles.p1SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Paid On: ${request.paymentDateDisplay}",
                                style = TdResTextStyles.caption,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }

                        Text(
                            text = request.amountFormatted,
                            style = TdResTextStyles.h4SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        val screenshotUrl = if (!request.screenshotPath.isNullOrBlank()) {
                            if (request.screenshotPath.startsWith("http")) request.screenshotPath else DataConstants.URLS.PHOTO + request.screenshotPath
                        } else null

                        if (!screenshotUrl.isNullOrBlank()) {
                            var showFullScreen by remember { mutableStateOf(false) }

                            if (showFullScreen) {
                                FullScreenImageDialog(
                                    imageModel = screenshotUrl,
                                    contentDescription = "Payment Screenshot",
                                    onDismiss = { showFullScreen = false },
                                )
                            }

                            AsyncImage(
                                model = screenshotUrl,
                                contentDescription = "Payment Screenshot",
                                modifier = Modifier
                                    .size(width = 60.dp, height = 45.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .border(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                                    .clickable { showFullScreen = true },
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }
            }

            // 4. Allocation Period
            if (request.kind == DataConstants.PaymentRequest.KIND_SEAT || request.kind == DataConstants.PaymentRequest.KIND_LOCKER) {
                Column(verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)) {
                    Text(
                        "Allocation Period",
                        style = TdResTextStyles.p1SemiBold,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp12)
                    ) {
                        if (isDecided) {
                            TdOutlinedTextField(
                                modifier = Modifier.fillMaxWidth(),
                                label = "Valid From",
                                value = uiState.validFrom.readableDate() ?: "-",
                                enabled = false,
                                disableTypingForClick = true
                            )
                            TdOutlinedTextField(
                                modifier = Modifier.fillMaxWidth(),
                                label = "Valid Till",
                                value = uiState.validTo.readableDate() ?: "-",
                                enabled = false,
                                disableTypingForClick = true
                            )
                        } else {
                            TdDatePickerField(
                                modifier = Modifier.fillMaxWidth(),
                                label = "Valid From",
                                value = uiState.validFrom,
                                onValueChange = onValidFromChange
                            )
                            TdDatePickerField(
                                modifier = Modifier.fillMaxWidth(),
                                label = "Valid Till",
                                value = uiState.validTo,
                                onValueChange = onValidToChange
                            )
                        }
                    }
                }
            }

            if (!isDecided) {
                Spacer(modifier = Modifier.weight(1f))

                // 5. Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
                ) {
                    Button(
                        onClick = onReject,
                        modifier = Modifier
                            .weight(1f)
                            .height(TdResDimens.dp56),
                        shape = RoundedCornerShape(TdResDimens.dp16),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
                    ) {
                        Text("Reject", style = TdResTextStyles.button, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
                    }

                    Button(
                        onClick = onApprove,
                        modifier = Modifier
                            .weight(1f)
                            .height(TdResDimens.dp56),
                        shape = RoundedCornerShape(TdResDimens.dp16),
                        colors = ButtonDefaults.buttonColors(containerColor = TdResColors.ParikshaProPurple)
                    ) {
                        Text("Approve", style = TdResTextStyles.button, color = Color.White)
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
fun OWPaymentRequestDetailPagePreview() {
    ParikshaProLibraryTheme {
        OWPaymentRequestDetailScreen(
            uiState = OWPaymentRequestDetailUiState(
                request = com.parikshapro.library.data.dummy.branch.owner.OWDummyDataPaymentRequest.PAYMENT_REQUESTS[0]
            )
        )
    }
}
