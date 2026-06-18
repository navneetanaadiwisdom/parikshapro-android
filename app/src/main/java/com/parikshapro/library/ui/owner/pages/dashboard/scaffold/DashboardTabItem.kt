package com.parikshapro.library.ui.owner.pages.dashboard.scaffold

/**
 * Created by Niraj on 7/01/2025
 */
data class DashboardTabItem(
    val tabName: String,
    val tabRoute: String,
    var appRoute: String?  =  null,

    val inApp: Boolean

) {
}