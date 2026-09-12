package com.parikshapro.library.ui.student.pages.dashboard.payments

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STPaymentRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.sections.payments.parts.STPaymentItemCard
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.search.SearchInputWidget
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj Agent on 12-09-2026
 */
@Composable
fun STPaymentsPage(
    viewModel: STPaymentsViewModel = hiltViewModel(),
    paddingValues: PaddingValues = PaddingValues()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    STPaymentsScreen(
        uiState = uiState,
        paddingValues = paddingValues,
        onSearch = viewModel::onSearchQueryChanged,
        onPaymentClick = viewModel::onPaymentClick
    )
}

@Composable
fun STPaymentsScreen(
    uiState: STPaymentsUiState,
    paddingValues: PaddingValues = PaddingValues(),
    onSearch: (String) -> Unit = {},
    onPaymentClick: (STPaymentRM) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = TdResDimens.dp24)
            .statusBarsPadding()
    ) {
        Spacer(modifier = Modifier.height(TdResDimens.dp24))
        Text(
            text = "Payments",
            style = TdResTextStyles.h4SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(TdResDimens.dp32))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Total Amount",
                style = TdResTextStyles.caption,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "₹",
                    style = TdResTextStyles.h2SemiBold.copy(fontSize = 24.sp),
                    modifier = Modifier.padding(top = 4.dp),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${uiState.totalAmount.toInt()}",
                    style = TdResTextStyles.h1SemiBold.copy(fontSize = 48.sp),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(TdResDimens.dp32))

        // Search Bar
        SearchInputWidget(
            query = uiState.searchQuery,
            onQueryChange = onSearch,
            hint = "type name, transaction ..",
            trailingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_if_filter_search),
                    contentDescription = "Filter",
                    modifier = Modifier.size(TdResDimens.dp24),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        )

        Spacer(modifier = Modifier.height(TdResDimens.dp24))

        if (uiState.isInProgress && uiState.payments.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = TdResColors.ParikshaProPurple)
            }
        } else if (uiState.payments.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "No payments found", style = TdResTextStyles.p1)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(uiState.payments) { payment ->
                    STPaymentItemCard(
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
fun STPaymentsPreview() {
    ParikshaProLibraryTheme {
        STPaymentsScreen(
            uiState = STPaymentsUiState(
                totalAmount = 10500.0,
                payments = emptyList<STPaymentRM>()
            )
        )
    }
}
