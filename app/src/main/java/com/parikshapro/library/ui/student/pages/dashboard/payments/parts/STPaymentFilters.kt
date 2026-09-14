package com.parikshapro.library.ui.student.pages.dashboard.payments.parts

import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.types.filters.FilterDateRange

/**
 * Created by Niraj Agent on 14-09-2026
 */
data class STPaymentFilters(
    val library: STTenantRM? = null,
    val dateRange: FilterDateRange = FilterDateRange()
) {
    fun hasActiveFilters(): Boolean = library != null || dateRange.hasValue()
    
    val activeFiltersCount: Int
        get() = (if (library != null) 1 else 0) + (if (dateRange.hasValue()) 1 else 0)

    companion object {
        const val DATE_FOR_PAYMENT = 1
        val DATE_FOR_LABELS = mapOf(
            DATE_FOR_PAYMENT to "Payment"
        )
    }
}
