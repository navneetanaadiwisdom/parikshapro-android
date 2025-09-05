package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.subscriptions.SubscriptionPackageRM
import com.parikshapro.library.types.tenants.TenantRM


/**
 * Created by Niraj on 05-09-2025
 */
object DummyDataSubscriptions {
    val packages = listOf(
        SubscriptionPackageRM(
            subscriptionId = 1,
            planType = "FREE",
            price = 0.00,
            durationInDays = 90
        ),
        SubscriptionPackageRM(
            subscriptionId = 2,
            planType = "MONTHLY",
            price = 1.00,
            durationInDays = 30
        ),
        SubscriptionPackageRM(
            subscriptionId = 3,
            planType = "YEARLY",
            price = 10.00,
            durationInDays = 365
        )
    )


}