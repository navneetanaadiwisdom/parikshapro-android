package com.parikshapro.library.domain.parts.expenses.states

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.domain.parts.expenses.ExpensesRepository
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import timber.log.Timber

@EntryPoint
@InstallIn(SingletonComponent::class)
interface ExpensesRepositoryEntryPoint {
    fun expensesRepository(): ExpensesRepository
}

/**
 * Created by Niraj on 25/04/2026
 */
@Composable
fun rememberExpenseTypeById(
    expenseTypeId: Int?,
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

        LaunchedEffect(expenseTypeId, allowNullable) {
            if (expenseTypeId != null && (expenseTypeState.value?.id != expenseTypeId || expenseTypeState.value == null)) {
                // Since there is no byId for ExpenseType in the current repository snippet, 
                // we might need to find it from the list or implement byId.
                // For now, let's assume we fetch all and find the one.
                when (val result = expensesRepository.getExpenseTypes()) {
                    is DomainResult.Success -> {
                        expenseTypeState.value = result.value.find { it.id == expenseTypeId }
                    }
                    is DomainResult.Failure -> {
                        Timber.e(result.throwable, "Failed to fetch expense type by id")
                    }
                }
            } else if (expenseTypeId == null && allowNullable) {
                expenseTypeState.value = null
            }
        }
    }

    return expenseTypeState
}
