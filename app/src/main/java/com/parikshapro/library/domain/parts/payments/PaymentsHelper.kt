package com.parikshapro.library.domain.parts.payments

import com.parikshapro.library.types.allocations.PaymentHistoryRM
import com.parikshapro.library.types.offices.OfficeRM
import com.parikshapro.library.types.students.StudentRM
import com.parikshapro.library.types.tenants.TenantRM
import com.parikshapro.library.utils.orDash
import com.parikshapro.library.utils.orDefaultIfBlank
import kotlin.collections.ifEmpty
import kotlin.collections.joinToString


/**
 * Created by Niraj on 13-04-2026
 */
object PaymentsHelper {

    fun getShareableMessage(  payment: PaymentHistoryRM ,
                              tenant: TenantRM ,
                              student: StudentRM ,
                              office: OfficeRM ): String? {


        var breakdown = "*${tenant.organizationName ?: tenant.tenantId}* (_Payment Receipt_)\n\n";

        breakdown += "*Name:* ${student.getFullName()}\n"
        breakdown += "*Email-ID:* ${student.emailId.orDefaultIfBlank("NA")}\n"
        breakdown += "*Contact No:* ${student.contact.orDash()}\n"

        breakdown += "*Office:* ${office.name}\n"

        if (payment.seatNumber != null) {
            breakdown += "*Seat No:* ${payment.seatNumber}\n"
        }

        if (payment.shiftId != null) {

            val shiftIds = payment.getShiftIds()

            breakdown += "*Shift:* ${
                office.shifts?.filter { shiftIds.contains(it.id) }?.map { it.getTimeRange() }
                    ?.ifEmpty { listOf("deleted") }?.joinToString(", ")  ?: ""
            }\n"
        }


        if (payment.lockerNumber != null) {

            breakdown += "*Locker No:* ${payment.lockerNumber}\n"
        }


        breakdown += "*Valid From:* ${payment.validFromDisplayFull}\n"
        breakdown += "*Valid To:* ${payment.validToDisplayFull}\n"
        breakdown += "*Payment Mode:* ${payment.paymentMode}\n"
        breakdown += "*Payment Id:* ${payment.transactionId}\n"
        breakdown += "*Payment Date:* ${payment.paymentDateDisplayFull}\n"
        breakdown += "*Paid Amount:* ${payment.amountFormatted}\n"
        breakdown += "\n`This is computer generated invoice hence signature is not required.`"
        /*
        var message = """
             breakdown
        """
        */

        return breakdown

    }

}