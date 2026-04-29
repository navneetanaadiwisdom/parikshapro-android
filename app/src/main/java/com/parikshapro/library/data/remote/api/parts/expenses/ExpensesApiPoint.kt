package com.parikshapro.library.data.remote.api.parts.expenses

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseEditDto
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseGetAllDto
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseGetAllQueryDto
import com.parikshapro.library.data.remote.api.parts.expenses.dto.ExpenseTypeEditDto
import com.parikshapro.library.types.expenses.ExpenseRM
import com.parikshapro.library.types.expenses.ExpenseTypeRM
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Created by Niraj on 20/04/2026
 */
interface ExpensesApiPoint {

    @Authorized
    @POST("library/expenses/search")
    suspend fun search(
        @Body body: ExpenseGetAllQueryDto
    ): Response<ExpenseGetAllDto>

    @Authorized
    @GET("library/expense/type")
    suspend fun getExpenseTypes(): Response<List<ExpenseTypeRM>>

    @Authorized
    @GET("library/expense/type/{id}")
    suspend fun getExpenseTypeById(
        @Path("id") id: Long
    ): Response<ExpenseTypeRM>

    @Authorized
    @POST("library/expense/type")
    suspend fun createExpenseType(
        @Body body: ExpenseTypeEditDto
    ): Response<ExpenseTypeRM>

    @Authorized
    @PUT("library/expense/type")
    suspend fun updateExpenseType(
        @Body body: ExpenseTypeEditDto
    ): Response<ExpenseTypeRM>

    @Authorized
    @POST("library/expenses")
    suspend fun createExpense(
        @Body body: ExpenseEditDto
    ): Response<ExpenseRM>

    @Authorized
    @PUT("library/expenses")
    suspend fun updateExpense(
        @Body body: ExpenseEditDto
    ): Response<ExpenseRM>

    @Authorized
    @GET("library/expenses/check")
    suspend fun checkExpense(
        @Query("expenseFor") expenseFor: String
    ): Response<Boolean>

    @Authorized
    @GET("library/expenses/{id}")
    suspend fun getById(
        @Path("id") id: Int
    ): Response<ExpenseRM>

    @Authorized
    @DELETE("library/expense/type/{id}")
    suspend fun deleteExpenseType(
        @Path("id") id: Long
    ): Response<Boolean>

    @Authorized
    @DELETE("library/expenses/{id}")
    suspend fun deleteExpense(
        @Path("id") id: Long
    ): Response<Boolean>


}
