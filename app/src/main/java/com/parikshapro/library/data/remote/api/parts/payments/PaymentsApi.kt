package com.parikshapro.library.data.remote.api.parts.payments

import com.parikshapro.library.data.DataConstants
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentEditDto
import com.parikshapro.library.data.remote.api.parts.payments.dto.PaymentGetAllQueryDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentEditDto
import com.parikshapro.library.data.remote.api.parts.students.dto.StudentGetAllQueryDto
import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 14/07/2025
 */
class PaymentsApi @Inject constructor(
    val apiPoint: PaymentsApiPoint

) {

    suspend fun create(editDto: PaymentEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.create(editDto) }
    }

    suspend fun update(id: Int, editDto: PaymentEditDto) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.update(id, editDto) }
    }

    suspend fun getById(id: Int) = withContext(Dispatchers.IO) {
        return@withContext handleApi { apiPoint.getById(id) }
    }


    suspend fun lastByStudentId(studentId: Int, paymentType: String?) =
        withContext(Dispatchers.IO) {

            if (paymentType != null) {
                return@withContext handleApi {
                    apiPoint.lastByStudentAndPaymentType(
                        studentId,
                        paymentType
                    )
                }
            } else {
                return@withContext handleApi { apiPoint.lastByStudentId(studentId) }
            }
        }

    suspend fun searchAll(
        size: Int = DataConstants.Pagination.PAGE_SIZE,
        page: Int = 0,
        searchTerm: String? = null,
        startDate: String? = null,
        endDate: String? = null,
        officeId: Int? = null,
        month: Int? = null,
        year: String? = null,
        shiftIds: String? = null,
    ) = withContext(Dispatchers.IO) {
        return@withContext handleApi {
            apiPoint.searchAll(
                PaymentGetAllQueryDto(
                    size, page, searchTerm,
                    officeId = officeId,
                    startDate = startDate,
                    endDate = endDate,
                    month = month,
                    year = year,
                    shiftId = shiftIds,
                )
            )
        }
    }


}