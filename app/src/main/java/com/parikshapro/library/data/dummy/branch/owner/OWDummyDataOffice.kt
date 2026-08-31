package com.parikshapro.library.data.dummy.branch.owner

import com.parikshapro.library.data.dummy.branch.student.STDummyDataOffice

/**
 * Created by Niraj Agent on 28-08-2026
 */
object OWDummyDataOffice {

    val OFFICE = STDummyDataOffice.OFFICE_92

    val OFFICES = listOf(
        STDummyDataOffice.OFFICE_92,
        STDummyDataOffice.OFFICE_96,
        STDummyDataOffice.OFFICE_275,
        STDummyDataOffice.OFFICE_275.copy(
            id = 103, 
            name = "Owner Branch 3 (North)", 
            address = "Delhi Central Market"
        )
    )
}
