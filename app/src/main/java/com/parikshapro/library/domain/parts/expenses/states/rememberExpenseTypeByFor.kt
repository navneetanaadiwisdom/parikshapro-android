package com.parikshapro.library.domain.parts.expenses.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import dagger.hilt.android.EntryPointAccessors
import timber.log.Timber

/**
 * Created by Niraj on 25/04/2026
 */
@Composable
fun rememberExpenseTypeByFor(
    expensesFor: String?,
    initialExpenseType: ExpenseTypeRM? = null,
    allowNullable: Boolean = false
): MutableState<ExpenseTypeRM?> {

    val isInPreview = LocalInspectionMode.current
    val expenseTypeState = remember { mutableStateOf(initialExpenseType) }

    if (!isInPreview) {
        val context = LocalContext.current.applicationContext
        val expensesRepository = remember {
            EntryPointAccessors.fromApplication(
                context,
                ExpensesRepositoryEntryPoint::class.java
            ).expensesRepository()
        }

        LaunchedEffect(expensesFor, allowNullable) {
            if (!expensesFor.isNullOrBlank()) {
                if (expenseTypeState.value?.expenseType != expensesFor) {
                    when (val result = expensesRepository.getExpenseTypes()) {
                        is DomainResult.Success -> {
                            expenseTypeState.value = result.value.find { it.expenseType == expensesFor }
                        }
                        is DomainResult.Failure -> {
                            Timber.e(result.throwable, "Failed to fetch expense type by for: $expensesFor")
                        }
                    }
                }
            } else if (allowNullable) {
                expenseTypeState.value = null
            }
        }
    }

    return expenseTypeState
}
