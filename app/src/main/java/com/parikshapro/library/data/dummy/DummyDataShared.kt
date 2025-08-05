package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.dashboard.DashboardRM
import com.parikshapro.library.types.payments.PaymentRM


/**
 * Created by Niraj on 30-07-2025
 */
object DummyDataShared {

    val DASHBOARD = DashboardRM(
        payment = 400.0,
        registeredStudent = 0,
        deregisteredStudent = 0,
        vacantSeat = 18,
        allocatedSeat = 1,
        totalSeat = 20,
        joiningStudents = 3,
        leftStudents =2
    )

    val TENANT_ID = "lib123"
}