package com.parikshapro.library.ui.student.pages.payments.list

import android.widget.Toast
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.payments.receipts.details.PaymentReceiptSection
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.utilities.ShareUtilities
import com.parikshapro.library.ui.utilities.capture.capturePreviewToDownload
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.launch
import timber.log.Timber

/**
 * Created by Niraj Agent on 12-09-2026
 */
@Composable
fun STPaymentDetailPage(
    viewModel: STPaymentDetailViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val activity = LocalActivity.current
    val coroutineScope = rememberCoroutineScope()

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    STPaymentDetailScreen(
        uiState = uiState,
        onBack = viewModel::navigateBack,
        onClickDownload = { isSharing ->
            val payment = uiState.payment
            val office = uiState.office
            
            if (payment == null || activity == null) return@STPaymentDetailScreen
            val tenant = uiState.tenant ?: com.parikshapro.library.types.tenants.TenantRM(
                tenantId = payment.tenantId ?: "",
                organizationName = payment.libraryName,
                logoPath = null,
                isActive = true
            )

            val history = payment.toHistoryRM()
            val student = StudentRM(
                id = payment.studentId,
                firstName = payment.studentName ?: "Student",
                middleName = null,
                lastName = null,
                emailId = null,
                contact = null,
                gender = null,
                whatsAppContact = null,
                photoPath = null,
                signaturePath = null,
                govtIdPath = null,
                address = null,
                city = null,
                state = null,
                country = null,
                zipcode = null,
                registrationDate = null,
                exam = null,
                guardianName = null,
                relation = null,
                educationalQualification = null,
                bloodGroup = null,
                guardianEmergencyContact = null,
                status = "ACTIVE",
                seatAllocation = null,
                lockerAllocation = null
            )

            val fileName = "${student.firstName.replace(" ", "-")}_${payment.dateDisplay.replace(" ", "-")}.pdf"

            coroutineScope.launch {
                try {
                    val path = capturePreviewToDownload(
                        activity = activity,
                        widthInDp = 524.dp,
                        composable = {
                            PaymentReceiptSection(
                                modifier = Modifier.fillMaxWidth(),
                                payment = history,
                                tenant = tenant,
                                student = student,
                                office = office
                            )
                        },
                        fileName = fileName,
                        asPdf = !isSharing,
                        forceLightTheme = true
                    )

                    if (path != null) {
                        if (isSharing) {
                            val message = viewModel.getShareableMessage()
                            ShareUtilities.shareMessageOrFileViaWhatsApp(
                                context, path, "image/png", "", message
                            )
                        } else {
                            Toast.makeText(context, "PDF saved: $path", Toast.LENGTH_LONG).show()
                        }
                    }
                } catch (e: Exception) {
                    Timber.e(e, "Failed to generate PDF")
                    Toast.makeText(context, "Failed to generate PDF", Toast.LENGTH_LONG).show()
                }
            }
        },
        snackbarHostState = snackbarHostState
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun STPaymentDetailScreen(
    uiState: STPaymentDetailUiState,
    onBack: () -> Unit = {},
    onClickDownload: (Boolean) -> Unit = {},
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = TdResDimens.dp24, vertical = TdResDimens.dp16),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(TdResDimens.dp36)
                        .background(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier.size(TdResDimens.dp20),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                Text(
                    text = "Payment Detail",
                    style = TdResTextStyles.h6SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
                        onClick = { onClickDownload(false) }
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_round_download_24),
                            modifier = Modifier.size(20.dp),
                            contentDescription = "Download",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    IconButton(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
                        onClick = { onClickDownload(true) }
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_if_whatsapp_filled),
                            modifier = Modifier.size(20.dp),
                            tint = null,
                            contentDescription = "Share"
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = TdResColors.ParikshaProPurple
                )
            } else if (uiState.payment != null) {
                val tenant = uiState.tenant ?: com.parikshapro.library.types.tenants.TenantRM(
                    tenantId = uiState.payment.tenantId ?: "",
                    organizationName = uiState.payment.libraryName,
                    logoPath = null,
                    isActive = true
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    val history = uiState.payment.toHistoryRM()
                    
                    val student = StudentRM(
                        id = uiState.payment.studentId,
                        firstName = uiState.payment.studentName ?: "Student",
                        middleName = null,
                        lastName = null,
                        emailId = null,
                        contact = null,
                        gender = null,
                        whatsAppContact = null,
                        photoPath = null,
                        signaturePath = null,
                        govtIdPath = null,
                        address = null,
                        city = null,
                        state = null,
                        country = null,
                        zipcode = null,
                        registrationDate = null,
                        exam = null,
                        guardianName = null,
                        relation = null,
                        educationalQualification = null,
                        bloodGroup = null,
                        guardianEmergencyContact = null,
                        status = "ACTIVE",
                        seatAllocation = null,
                        lockerAllocation = null
                    )

                    PaymentReceiptSection(
                        payment = history,
                        tenant = tenant,
                        student = student,
                        office = uiState.office
                    )
                }
            } else {
                Text(
                    text = "Payment details not available",
                    style = TdResTextStyles.p1,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}

private fun STPaymentRM.toHistoryRM(): PaymentHistoryRM {
    return PaymentHistoryRM(
        id = paymentId,
        officeId = officeId,
        shiftId = shiftId,
        seatNumber = seatNumber,
        lockerNumber = lockerNumber,
        studentId = studentId,
        paymentId = paymentId,
        allocationDate = createdDate,
        transactionId = transactionId,
        transactionAmount = transactionAmount,
        paymentMode = paymentMode,
        paymentDate = paymentDate,
        validTo = validTo,
        validFrom = validFrom,
        createdDate = createdDate,
        updatedDate = updatedDate,
        paymentType = paymentType
    )
}

@Preview(showBackground = true)
@Composable
fun STPaymentDetailPreview() {
    ParikshaProLibraryTheme {
        STPaymentDetailScreen(
            uiState = STPaymentDetailUiState(
                payment = STPaymentRM(
                    paymentId = 1,
                    transactionId = "TXN101",
                    transactionAmount = 1000.0,
                    paymentMode = "CASH",
                    paymentDate = "2026-11-08T00:00:00.000+0000",
                    studentId = 1,
                    officeId = 1,
                    shiftId = "2",
                    seatNumber = 12,
                    lockerNumber = null,
                    validFrom = "2026-11-08T00:00:00.000+0000",
                    validTo = "2026-12-08T00:00:00.000+0000",
                    updatedDate = "2026-11-08T00:00:00.000+0000",
                    createdDate = "2026-11-08T00:00:00.000+0000",
                    isActive = true,
                    year = 2025,
                    month = 11,
                    totalTransactionAmount = 10500.0,
                    paymentType = "MONTHLY_FEE",
                    studentName = "Ank Student",
                    libraryName = "Gyanar Library",
                    tenantId = "demolib",
                    autoDeallocation = false,
                    screenshotPath = null
                )
            )
        )
    }
}
