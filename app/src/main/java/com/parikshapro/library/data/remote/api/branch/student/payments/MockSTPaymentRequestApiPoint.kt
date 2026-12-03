package com.parikshapro.library.data.remote.api.branch.student.payments

import com.parikshapro.library.data.remote.api.branch.student.payments.dto.STPaymentRequestEdit
import com.parikshapro.library.types.branch.student.STPaymentRequestRM
import okhttp3.ResponseBody.Companion.toResponseBody
import retrofit2.Response
import javax.inject.Inject

/**
 * Created by Niraj Agent on 26-09-2026
 */
class MockSTPaymentRequestApiPoint @Inject constructor() : STPaymentRequestApiPoint {

    private val mockPaymentRequests = mutableListOf(
        STPaymentRequestRM(
            kind = "REGISTRATION",
            id = 1,
            userId = 75,
            tenantId = "demolib",
            studentId = 82,
            officeId = 1,
            paymentType = "REGISTRATION_FEE",
            status = "PENDING",
            transactionId = "pp_upi_reg_fee_20260921",
            transactionAmount = 200.0,
            paymentMode = "UPI",
            paymentDate = "2026-09-21T00:00:00.000+0000",
            notificationId = 51,
            screenshotPath = "demolib/library/payment/screenshot/images/75/21-Sep-2026/reg_fee.jpg",
            createdDate = "2026-09-21T08:00:00.000+0000",
            updatedDate = "2026-09-21T08:00:00.000+0000"
        ),
        STPaymentRequestRM(
            kind = "SEAT",
            id = 5,
            userId = 75,
            tenantId = "demolib",
            studentId = 82,
            officeId = 1,
            paymentType = "MONTHLY_FEE",
            status = "PENDING",
            transactionId = "pp_cash_44686463-6607-4797-90b9-1a20b6bad4oo",
            transactionAmount = 300.0,
            paymentMode = "CASH",
            paymentDate = "2026-09-04T00:00:00.000+0000",
            validFrom = "2026-05-05T00:00:00.000+0000",
            validTo = "2026-04-04T00:00:00.000+0000",
            notificationId = 28,
            screenshotPath = "demolib/library/payment/screenshot/images/75/07-Sep-2026/421_payment_screenshot.jpg",
            createdDate = "2026-09-05T13:51:53.944+0000",
            updatedDate = "2026-09-05T13:51:53.944+0000",
            seatAllocationId = 29,
            seatNumber = 22,
            shiftId = "2"
        ),
        STPaymentRequestRM(
            kind = "LOCKER",
            id = 2,
            userId = 75,
            tenantId = "demolib",
            studentId = 82,
            officeId = 1,
            paymentType = "LOCKER_FEE",
            status = "APPROVED",
            transactionId = "pp_cash_44686463-6607-4797-90b9-1a20b6bad4oo",
            transactionAmount = 100.0,
            paymentMode = "CASH",
            paymentDate = "2026-09-04T00:00:00.000+0000",
            validFrom = "2026-05-05T00:00:00.000+0000",
            validTo = "2026-04-04T00:00:00.000+0000",
            notificationId = 27,
            screenshotPath = "demolib/library/payment/screenshot/images/75/07-Sep-2026/421_payment_screenshot.jpg",
            createdDate = "2026-09-05T13:40:00.000+0000",
            updatedDate = "2026-09-05T14:10:00.000+0000",
            lockerAllocationId = 17,
            lockerNumber = 19
        )
    )

    override suspend fun requestSeatPayment(
        studentId: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        val newRequest = STPaymentRequestRM(
            kind = "SEAT",
            id = (mockPaymentRequests.maxOfOrNull { it.id ?: 0 } ?: 0) + 1,
            userId = studentId,
            tenantId = body.tenantId,
            studentId = body.studentId ?: studentId,
            officeId = body.officeId,
            paymentType = body.paymentType ?: "MONTHLY_FEE",
            status = "PENDING",
            transactionId = body.transactionId,
            transactionAmount = body.transactionAmount,
            paymentMode = body.paymentMode,
            paymentDate = body.paymentDate,
            validFrom = body.validFrom,
            validTo = body.validTo,
            screenshotPath = body.screenshotPath,
            seatAllocationId = body.seatAllocationId,
            seatNumber = body.seatNumber,
            shiftId = body.shiftId,
        )
        mockPaymentRequests.add(0, newRequest)
        return Response.success(newRequest)
    }

    override suspend fun requestLockerPayment(
        studentId: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        val newRequest = STPaymentRequestRM(
            kind = "LOCKER",
            id = (mockPaymentRequests.maxOfOrNull { it.id ?: 0 } ?: 0) + 1,
            userId = studentId,
            tenantId = body.tenantId,
            studentId = body.studentId ?: studentId,
            officeId = body.officeId,
            paymentType = body.paymentType ?: "LOCKER_FEE",
            status = "PENDING",
            transactionId = body.transactionId,
            transactionAmount = body.transactionAmount,
            paymentMode = body.paymentMode,
            paymentDate = body.paymentDate,
            validFrom = body.validFrom,
            validTo = body.validTo,
            screenshotPath = body.screenshotPath,
            lockerAllocationId = body.lockerAllocationId,
            lockerNumber = body.lockerNumber,
        )
        mockPaymentRequests.add(0, newRequest)
        return Response.success(newRequest)
    }

    override suspend fun createRegistrationPaymentRequest(
        userId: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        val newRequest = STPaymentRequestRM(
            kind = "REGISTRATION",
            id = (mockPaymentRequests.maxOfOrNull { it.id ?: 0 } ?: 0) + 1,
            userId = userId,
            tenantId = body.tenantId,
            studentId = body.studentId,
            officeId = body.officeId,
            paymentType = body.paymentType ?: "REGISTRATION_FEE",
            status = "PENDING",
            transactionId = body.transactionId,
            transactionAmount = body.transactionAmount,
            paymentMode = body.paymentMode,
            paymentDate = body.paymentDate,
            screenshotPath = body.screenshotPath
        )
        mockPaymentRequests.add(0, newRequest)
        return Response.success(newRequest)
    }

    override suspend fun getRegistrationPaymentRequestById(id: Int): Response<STPaymentRequestRM> {
        val request = mockPaymentRequests.find { it.id == id && (it.kind == "REGISTRATION" || it.paymentType == "REGISTRATION_FEE") }
        return if (request != null) {
            Response.success(request)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }

    override suspend fun getSeatPaymentRequestById(id: Int): Response<STPaymentRequestRM> {
        val request = mockPaymentRequests.find { it.id == id && (it.kind == "SEAT" || it.seatAllocationId != null) }
        return if (request != null) {
            Response.success(request)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }

    override suspend fun getLockerPaymentRequestById(id: Int): Response<STPaymentRequestRM> {
        val request = mockPaymentRequests.find { it.id == id && (it.kind == "LOCKER" || it.lockerAllocationId != null) }
        return if (request != null) {
            Response.success(request)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }

    override suspend fun updateSeatPaymentRequest(
        id: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        val index = mockPaymentRequests.indexOfFirst {
            it.id == id && (it.kind == "SEAT" || it.seatAllocationId != null)
        }
        if (index == -1) return Response.error(404, "Not Found".toResponseBody(null))
        val existing = mockPaymentRequests[index]
        if (!existing.status.equals("PENDING", ignoreCase = true)) {
            return Response.error(400, "Only a pending payment request can be updated.".toResponseBody(null))
        }
        val updated = existing.copy(
            tenantId = body.tenantId ?: existing.tenantId,
            officeId = body.officeId ?: existing.officeId,
            transactionId = body.transactionId ?: existing.transactionId,
            transactionAmount = body.transactionAmount ?: existing.transactionAmount,
            paymentMode = body.paymentMode ?: existing.paymentMode,
            paymentDate = body.paymentDate ?: existing.paymentDate,
            validFrom = body.validFrom ?: existing.validFrom,
            validTo = body.validTo ?: existing.validTo,
            screenshotPath = body.screenshotPath ?: existing.screenshotPath,
            seatAllocationId = body.seatAllocationId ?: existing.seatAllocationId,
            seatNumber = body.seatNumber ?: existing.seatNumber,
            shiftId = body.shiftId ?: existing.shiftId,
            paymentType = body.paymentType ?: existing.paymentType,
        )
        mockPaymentRequests[index] = updated
        return Response.success(updated)
    }

    override suspend fun updateLockerPaymentRequest(
        id: Int,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        val index = mockPaymentRequests.indexOfFirst {
            it.id == id && (it.kind == "LOCKER" || it.lockerAllocationId != null)
        }
        if (index == -1) return Response.error(404, "Not Found".toResponseBody(null))
        val existing = mockPaymentRequests[index]
        if (!existing.status.equals("PENDING", ignoreCase = true)) {
            return Response.error(400, "Only a pending payment request can be updated.".toResponseBody(null))
        }
        val updated = existing.copy(
            tenantId = body.tenantId ?: existing.tenantId,
            officeId = body.officeId ?: existing.officeId,
            transactionId = body.transactionId ?: existing.transactionId,
            transactionAmount = body.transactionAmount ?: existing.transactionAmount,
            paymentMode = body.paymentMode ?: existing.paymentMode,
            paymentDate = body.paymentDate ?: existing.paymentDate,
            validFrom = body.validFrom ?: existing.validFrom,
            validTo = body.validTo ?: existing.validTo,
            screenshotPath = body.screenshotPath ?: existing.screenshotPath,
            lockerAllocationId = body.lockerAllocationId ?: existing.lockerAllocationId,
            lockerNumber = body.lockerNumber ?: existing.lockerNumber,
            paymentType = body.paymentType ?: existing.paymentType,
        )
        mockPaymentRequests[index] = updated
        return Response.success(updated)
    }

    override suspend fun getStudentPaymentRequests(
        userId: Int,
        status: String?,
        kind: String?,
        paymentType: String?
    ): Response<List<STPaymentRequestRM>> {
        var filtered = mockPaymentRequests.filter { it.userId == userId || userId == 0 }
        if (status != null) {
            filtered = filtered.filter { it.status.equals(status, ignoreCase = true) }
        }
        if (kind != null) {
            filtered = filtered.filter { it.kind.equals(kind, ignoreCase = true) }
        }
        if (paymentType != null) {
            filtered = filtered.filter { it.paymentType.equals(paymentType, ignoreCase = true) }
        }
        return Response.success(filtered)
    }

    override suspend fun getStudentPaymentRequestById(
        id: Int,
        userId: Int,
        kind: String?
    ): Response<STPaymentRequestRM> {
        val request = mockPaymentRequests.find {
            it.id == id &&
            (it.userId == userId || userId == 0) &&
            (kind == null || it.kind.equals(kind, ignoreCase = true))
        }
        return if (request != null) {
            Response.success(request)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }

    override suspend fun updateStudentPaymentRequestStatus(
        id: Int,
        userId: Int,
        status: String,
        kind: String?
    ): Response<STPaymentRequestRM> {
        val index = mockPaymentRequests.indexOfFirst {
            it.id == id &&
            (it.userId == userId || userId == 0) &&
            (kind == null || it.kind.equals(kind, ignoreCase = true))
        }
        return if (index != -1) {
            val existing = mockPaymentRequests[index]
            if (existing.status != "PENDING" && (status == "CANCEL" || status == "CANCELLED")) {
                return Response.error(406, "Not Pending".toResponseBody(null))
            }
            val newStatus = if (status == "CANCEL") "CANCELLED" else status
            val updated = existing.copy(status = newStatus)
            mockPaymentRequests[index] = updated
            Response.success(updated)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }

    override suspend fun updateStudentPaymentRequestScreenshot(
        id: Int,
        userId: Int,
        kind: String?,
        screenshotPath: String
    ): Response<STPaymentRequestRM> {
        val index = mockPaymentRequests.indexOfFirst {
            it.id == id &&
            (it.userId == userId || userId == 0) &&
            (kind == null || it.kind.equals(kind, ignoreCase = true))
        }
        return if (index != -1) {
            val updated = mockPaymentRequests[index].copy(screenshotPath = screenshotPath)
            mockPaymentRequests[index] = updated
            Response.success(updated)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }

    override suspend fun updateStudentPaymentRequest(
        id: Int,
        userId: Int,
        kind: String?,
        body: STPaymentRequestEdit
    ): Response<STPaymentRequestRM> {
        val index = mockPaymentRequests.indexOfFirst {
            it.id == id &&
            (it.userId == userId || userId == 0) &&
            (kind == null || it.kind.equals(kind, ignoreCase = true))
        }
        return if (index != -1) {
            val existing = mockPaymentRequests[index]
            val updated = existing.copy(
                officeId = body.officeId ?: existing.officeId,
                transactionId = body.transactionId ?: existing.transactionId,
                transactionAmount = body.transactionAmount ?: existing.transactionAmount,
                paymentMode = body.paymentMode ?: existing.paymentMode,
                paymentDate = body.paymentDate ?: existing.paymentDate,
                validFrom = body.validFrom ?: existing.validFrom,
                validTo = body.validTo ?: existing.validTo,
                screenshotPath = body.screenshotPath ?: existing.screenshotPath,
                seatAllocationId = body.seatAllocationId ?: existing.seatAllocationId,
                seatNumber = body.seatNumber ?: existing.seatNumber,
                shiftId = body.shiftId ?: existing.shiftId,
                lockerAllocationId = body.lockerAllocationId ?: existing.lockerAllocationId,
                lockerNumber = body.lockerNumber ?: existing.lockerNumber,
                status = body.status ?: existing.status
            )
            mockPaymentRequests[index] = updated
            Response.success(updated)
        } else {
            Response.error(404, "Not Found".toResponseBody(null))
        }
    }
}
