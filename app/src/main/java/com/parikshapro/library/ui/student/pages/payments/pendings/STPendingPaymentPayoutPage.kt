package com.parikshapro.library.ui.student.pages.payments.pendings

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STStudentLockerAllocationRM
import com.parikshapro.library.types.branch.student.STStudentSeatAllocationRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.images.ImagePickerWidget
import com.parikshapro.library.utils.UtilDate.fromIsoToDateOrNull
import com.parikshapro.library.utils.UtilDate.readableDate
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 09-09-2026
 */
@Composable
fun STPendingPaymentPayoutPage(
    viewModel: STPendingPaymentPayoutViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    EventEffect(
        event = uiState.eventSuccess,
        onConsumed = viewModel::onConsumedEventSuccess
    ) {
        // Success handled by consumed callback in VM (navigates back)
    }

    STPendingPaymentPayoutScreen(
        uiState = uiState,
        onClose = viewModel::navigateBack,
        onToggleExpand = viewModel::onToggleExpand,
        onScreenshotUploaded = viewModel::onScreenshotUploaded,
        onConfirmPaid = viewModel::onConfirmPaid,
        snackbarHostState = snackbarHostState
    )
}

@Composable
fun STPendingPaymentPayoutScreen(
    uiState: STPendingPaymentPayoutUiState,
    onClose: () -> Unit = {},
    onToggleExpand: () -> Unit = {},
    onScreenshotUploaded: (String) -> Unit = {},
    onConfirmPaid: () -> Unit = {},
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = TdResDimens.dp24),
            verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
        ) {
            item {
                Spacer(modifier = Modifier.height(TdResDimens.dp24))
                
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Pending Payment",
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
                
                Spacer(modifier = Modifier.height(TdResDimens.dp24))
            }

            // Library Info Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(TdResDimens.dp24),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
                ) {
                    Row(
                        modifier = Modifier.padding(TdResDimens.dp12),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(TdResDimens.dp48)
                                .clip(RoundedCornerShape(TdResDimens.dp12))
                                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.student_main),
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        }
                        Spacer(modifier = Modifier.width(TdResDimens.dp12))
                        Column {
                            Text(
                                text = "Library",
                                style = TdResTextStyles.caption,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            Text(
                                text = uiState.upiDetails?.organizationName ?: "Loading...",
                                style = TdResTextStyles.p2SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Amount Section
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Total Amount Due",
                        style = TdResTextStyles.caption,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "₹",
                            style = TdResTextStyles.h2SemiBold.copy(fontSize = 24.sp),
                            modifier = Modifier.padding(top = 4.dp),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${(uiState.paymentSetting?.amount ?: 0.0).toInt()}",
                            style = TdResTextStyles.h1SemiBold.copy(fontSize = 48.sp),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // QR Code Section
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        modifier = Modifier.size(240.dp),
                        shape = RoundedCornerShape(TdResDimens.dp24),
                        color = Color.White,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.3f))
                    ) {
                        Box(modifier = Modifier.padding(TdResDimens.dp16)) {
                            Image(
                                painter = painterResource(id = R.drawable.student_main), 
                                contentDescription = "QR Code",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(TdResDimens.dp12))
                    
                    Button(
                        onClick = { /* Open UPI App intent */ },
                        shape = RoundedCornerShape(TdResDimens.dp16),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TdResColors.ParikshaProPurple.copy(alpha = 0.15f),
                            contentColor = TdResColors.ParikshaProPurple
                        ),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 24.dp, vertical = 8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_if_expense), 
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Open In UPI App", style = TdResTextStyles.p2SemiBold)
                        }
                    }
                }
            }

            // Allocation Details Expandable
            item {
                val rotation by animateFloatAsState(targetValue = if (uiState.isExpanded) 180f else 0f)
                
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(TdResDimens.dp20),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
                ) {
                    Column {
                        val number = if (uiState.seatId != null) uiState.seatAllocation?.seatNumber else uiState.lockerAllocation?.lockerNumber
                        
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onToggleExpand() }
                                .padding(TdResDimens.dp16),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    painter = painterResource(id = if (uiState.seatId != null) R.drawable.ic_if_book_saved else R.drawable.ic_if_lock),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (uiState.isExpanded) (if (uiState.seatId != null) "Seat" else "Locker") 
                                           else "${if (uiState.seatId != null) "Seat" else "Locker"}:${number ?: ""}  \u2022  Period",
                                    style = TdResTextStyles.p2SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowDown,
                                contentDescription = null,
                                modifier = Modifier.rotate(rotation),
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                            )
                        }
                        
                        AnimatedVisibility(visible = uiState.isExpanded) {
                            Column(modifier = Modifier.padding(horizontal = TdResDimens.dp16, vertical = TdResDimens.dp8)) {
                                Text(
                                    text = uiState.upiDetails?.organizationName ?: "",
                                    style = TdResTextStyles.p1SemiBold
                                )
                                // Seat/Locker Badge
                                Box(
                                    modifier = Modifier
                                        .padding(vertical = 8.dp)
                                        .size(24.dp)
                                        .background(
                                            color = if (uiState.seatId != null) TdResColors.ParikshaProPink else TdResColors.CameraBlue,
                                            shape = CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${number ?: ""}",
                                        style = TdResTextStyles.p3SemiBold,
                                        color = Color.White
                                    )
                                }
                                
                                // Shifts (Only for seats)
                                if (uiState.seatId != null) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        uiState.seatAllocation?.office?.shifts?.forEach { shift ->
                                            Surface(
                                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                                                shape = RoundedCornerShape(4.dp)
                                            ) {
                                                Text(
                                                    text = shift.shiftName ?: "",
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                                    style = TdResTextStyles.caption
                                                )
                                            }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(16.dp))
                                }
                                
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(painterResource(id = R.drawable.ic_if_calendar), null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Period", style = TdResTextStyles.caption, color = Color.Gray)
                                }
                                
                                val validFrom = if (uiState.seatId != null) uiState.seatAllocation?.validFrom else uiState.lockerAllocation?.validFrom
                                val validTo = if (uiState.seatId != null) uiState.seatAllocation?.validTo else uiState.lockerAllocation?.validTo
                                
                                Text(
                                    text = "${validFrom.fromIsoToDateOrNull().readableDate() ?: ""} - ${validTo.fromIsoToDateOrNull().readableDate() ?: ""}",
                                    style = TdResTextStyles.p2SemiBold
                                )
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                Row(modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("Payment Type", style = TdResTextStyles.caption, color = Color.Gray)
                                        Text(text = uiState.paymentSetting?.paymentType?.replace("_", " ") ?: "Monthly", style = TdResTextStyles.p2)
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("Due Date", style = TdResTextStyles.caption, color = Color.Gray)
                                        val dueDate = if (uiState.seatId != null) uiState.seatAllocation?.validTo else uiState.lockerAllocation?.validTo
                                        Text(text = dueDate.fromIsoToDateOrNull().readableDate() ?: "13 December", style = TdResTextStyles.p2SemiBold, color = TdResColors.ParikshaProPink)
                                    }
                                }
                                Spacer(modifier = Modifier.height(16.dp))
                            }
                        }
                    }
                }
            }

            // Last Payment Section
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(TdResDimens.dp20),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
                ) {
                    Row(
                        modifier = Modifier.padding(TdResDimens.dp16),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_if_calendar),
                            contentDescription = null,
                            modifier = Modifier.size(TdResDimens.dp24),
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.width(TdResDimens.dp12))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = "Last Payment", style = TdResTextStyles.p2SemiBold)
                        }
                    }
                }
            }

            // Screenshot Upload
            item {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    ImagePickerWidget(
                        size = 140.dp,
                        labelAddImage = "Upload the photo or screenshot",
                        onPicked = { uri -> 
                            uri?.let { onScreenshotUploaded(it.toString()) }
                        }
                    )
                }
            }

            // Confirm Button
            item {
                Button(
                    onClick = onConfirmPaid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(TdResDimens.dp16),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TdResColors.ParikshaProPurple
                    ),
                    enabled = !uiState.isInProgress
                ) {
                    if (uiState.isInProgress) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                    } else {
                        Text(text = "Confirm if paid", style = TdResTextStyles.button, color = Color.White)
                    }
                }
                Spacer(modifier = Modifier.height(TdResDimens.dp24))
            }
        }
    }
}
