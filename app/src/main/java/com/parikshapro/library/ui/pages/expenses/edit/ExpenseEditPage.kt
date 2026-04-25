package com.parikshapro.library.ui.pages.expenses.edit

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.ui.pages.expenses.edit.forms.ExpenseEditFormWidget
import de.palm.composestateevents.EventEffect

/**
 * Created by Niraj on 21/04/2026
 */
@Composable
fun ExpenseEditPage(
    viewModel: ExpenseEditViewModel = hiltViewModel(),
    id: String? = null
) {
    val snackbarHostState = remember { SnackbarHostState() }

    EventEffect(
        event = viewModel.uiState.eventSnackbar,
        onConsumed = viewModel::onConsumedEventSnackbar
    ) {
        snackbarHostState.showSnackbar(it)
    }

    BackHandler {
        viewModel.navigateBack()
    }

    Box {
        ExpenseEditScreen(
            uiState = viewModel.uiState,
            formState = viewModel.formState,
            snackbarHostState = snackbarHostState,
            onExpenseForChange = viewModel::onExpenseForChange,
            onAmountChange = viewModel::onAmountChange,
            onDateChange = viewModel::onDateChange,
            onOfficeChanged = viewModel::onOfficeChanged,
            onSubmit = viewModel::submit,
            navigateBack = viewModel::navigateBack
        )

        if (viewModel.uiState.isInProgress) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(enabled = false) {}
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(modifier = Modifier.width(64.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseEditScreen(
    uiState: ExpenseEditUiState,
    formState: com.parikshapro.library.ui.pages.expenses.edit.forms.ExpenseFormState,
    snackbarHostState: SnackbarHostState,
    onExpenseForChange: (String) -> Unit,
    onAmountChange: (String) -> Unit,
    onDateChange: (java.util.Date?) -> Unit,
    onOfficeChanged: (com.parikshapro.library.types.offices.OfficeRM?) -> Unit,
    onSubmit: () -> Unit,
    navigateBack: () -> Unit
) {
    val lazyListState = rememberLazyListState()
    Scaffold(
        modifier = Modifier.fillMaxSize().imePadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(if (uiState.expenseId == null) "Add Expense" else "Edit Expense") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            state = lazyListState
        ) {
            item {
                Spacer(Modifier.height(8.dp))
                ExpenseEditFormWidget(
                    formState = formState,
                    onExpenseForChange = onExpenseForChange,
                    onAmountChange = onAmountChange,
                    onDateChange = onDateChange,
                    onOfficeChanged = onOfficeChanged,
                    onSubmit = onSubmit
                )
            }
        }
    }
}
