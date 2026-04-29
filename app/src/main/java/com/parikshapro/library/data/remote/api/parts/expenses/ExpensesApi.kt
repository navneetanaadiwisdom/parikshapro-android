package com.parikshapro.library.data.remote.api.parts.expenses

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseEditDto
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseGetAllQueryDto
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseTypeEditDto
import com.parikshapro.library.data.remote.base.handleApi
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Created by Niraj on 20/04/2026
 */
class ExpensesApi @Inject constructor(
    private val apiPoint: ExpensesApiPoint
) {

    suspend fun search(
        startDate: String? = null,
        endDate: String? = null,
        month: Int? = null,
        year: Int? = null,
        officeId: Int? = null,
        text: String? = null,
        pageIndex: Int = 0,
        size: Int = DataConstants.Pagination.PAGE_SIZE
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.search(
                ExpenseGetAllQueryDto(
                    startDate = startDate,
                    endDate = endDate,
                    month = month,
                    year = year,
                    officeId = officeId,
                    text = text,
                    pageIndex = pageIndex,
                    size = size
                )
            )
        }
    }

    suspend fun getExpenseTypes() = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getExpenseTypes() }
    }

    suspend fun getExpenseTypeById(id: Long) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getExpenseTypeById(id) }
    }

    suspend fun createExpenseType(editDto: ExpenseTypeEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.createExpenseType(editDto)
        }
    }

    suspend fun updateExpenseType(id: Int, editDto: ExpenseTypeEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.updateExpenseType(editDto.copy(id=id))
        }
    }

    suspend fun updateExpense(id: Int, editDto: ExpenseEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.updateExpense(editDto.copy(id=id))
        }
    }

    suspend fun createExpense(editDto: ExpenseEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.createExpense(editDto)
        }
    }

    suspend fun checkExpense(expenseFor: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.checkExpense(expenseFor)
        }
    }

    suspend fun getById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.getById(id)
        }
    }

    suspend fun deleteExpenseType(id: Long) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.deleteExpenseType(id)
        }
    }

    suspend fun deleteExpense(id: Long) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.deleteExpense(id)
        }
    }
}
