package com.parikshapro.library.domain.parts.expenses

import com.parikshapro.library.data.remote.api.parts.expenses.ExpensesApi
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseEditDto
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseTypeEditDto
import com.parikshapro.library.data.remote.base.ApiResult
import com.parikshapro.library.domain.base.DomainResult
import com.parikshapro.library.types.expenses.ExpenseRM
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by Niraj on 20/04/2026
 */
@Singleton
class ExpensesRepository @Inject constructor(
    private val expensesApi: ExpensesApi
) {

    suspend fun search(
        startDate: String? = null,
        endDate: String? = null,
        month: Int? = null,
        year: Int? = null,
        officeId: Int? = null,
        pageIndex: Int = 0,
        size: Int = 10
    ): DomainResult<List<ExpenseRM>> {
        val apiResult = expensesApi.search(startDate, endDate, month, year, officeId, pageIndex, size)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data.data)
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
    }

    suspend fun getExpenseTypes(): DomainResult<List<ExpenseTypeRM>> {
        val apiResult = expensesApi.getExpenseTypes()
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
    }

    suspend fun createExpenseType(editDto: ExpenseTypeEditDto): DomainResult<ExpenseTypeRM> {
        val apiResult = expensesApi.createExpenseType(editDto)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
    }

    suspend fun updateExpenseType(id: Int, editDto: ExpenseTypeEditDto): DomainResult<ExpenseTypeRM> {
        val apiResult = expensesApi.updateExpenseType(id, editDto)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
    }

    suspend fun createExpense(editDto: ExpenseEditDto): DomainResult<ExpenseRM> {
        val apiResult = expensesApi.createExpense(editDto)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
    }

    suspend fun updateExpense(id: Int, editDto: ExpenseEditDto): DomainResult<ExpenseRM> {
        val apiResult = expensesApi.updateExpense(id, editDto)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
    }

    suspend fun checkExpense(expenseFor: String): DomainResult<Boolean> {
        val apiResult = expensesApi.checkExpense(expenseFor)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
    }

    suspend fun deleteExpenseType(id: Long): DomainResult<Boolean> {
        val apiResult = expensesApi.deleteExpenseType(id)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
    }

    suspend fun deleteExpense(id: Long): DomainResult<Boolean> {
        val apiResult = expensesApi.deleteExpense(id)
        return when (apiResult) {
            is ApiResult.Success -> DomainResult.Success(apiResult.data)
            is ApiResult.Message -> DomainResult.Failure(Throwable(apiResult.message))
            is ApiResult.Exception -> DomainResult.Failure(apiResult.throwable)
        }
    }
}
