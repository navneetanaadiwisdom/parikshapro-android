package com.parikshapro.library.data.dummy

import com.parikshapro.library.types.subscription_pay.SubscriptionPayPaymentPartRM
import com.parikshapro.library.types.subscription_pay.SubscriptionPayPaymentRM
import com.parikshapro.library.types.subscriptions.ClientPaymentRM
import com.parikshapro.library.types.subscriptions.ClientSubscriptionRM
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


    val clientSubscription = ClientSubscriptionRM(
        clientId = 912,
        clientSubscriptionId = 21,
        endDate = "2025-09-10T00:00:00.000+0000",
        startDate = "2025-06-12T00:00:00.000+0000",

        subscriptionId = 1,
        tenantId = "demolib"
    )


    val  clientPaymentCompleted = ClientPaymentRM(
        clientPaymentId = 100,
        razorpayOrderId = null,
        razorpayPaymentId = null,
        razorpaySignature = null,
        clientId = 1135,
        clientSubscriptionId = 2,
        amount = 1,
        paymentDate = "2025-12-09T20:39:38.610+0000",
        libraryPaymentStatus = "COMPLETED",
        libraryPaymentMethod = "UPI_QR",
        receipt = null,
        tenantId = "pay1",
        orderId = "OMO2512100208347360725075V",
        transactionId = "OM2512100208372647713887V"
    )

    val clientPaymentPending = ClientPaymentRM(
        clientPaymentId = 102,
        razorpayOrderId = null,
        razorpayPaymentId = null,
        razorpaySignature = null,
        clientId = 1135,
        clientSubscriptionId = 2,
        amount = 2,
        paymentDate = "2025-12-10T00:25:20.358+0000",
        libraryPaymentStatus = "PENDING",
        libraryPaymentMethod = "UPI_QR",
        receipt = null,
        tenantId = "pay1",
        orderId = "OMO2512100541148250725552V",
        transactionId = "OM2512100541162002414481V"
    )

    val clientPaymentFailed = ClientPaymentRM(
        clientPaymentId = 105,
        razorpayOrderId = null,
        razorpayPaymentId = null,
        razorpaySignature = null,
        clientId = 1135,
        clientSubscriptionId = 2,
        amount = 2,
        paymentDate = "2025-12-10T01:35:01.629+0000",
        libraryPaymentStatus = "FAILED",
        libraryPaymentMethod = "UPI_QR",
        receipt = null,
        tenantId = "pay1",
        orderId = "OMO2512100704474211344686V",
        transactionId = "OM2512100704483492051449V"
    )


    val subscriptionPaymentCompleted = SubscriptionPayPaymentRM(
        orderId = "OMO2512100208347360725075V",
        state = "COMPLETED",
        currency = "INR",
        amount = 100,
        payableCurrency = "INR",
        payableAmount = 100,
        feeCurrency = "INR",
        feeAmount = 0,
        expireAt = 1765400000000,
        paymentDetails = listOf(
            SubscriptionPayPaymentPartRM(
                transactionId = "OM2512100208372647713887V",
                paymentMode = "UPI_QR",
                timestamp = 1765399178610,
                currency = "INR",
                amount = 100,
                payableCurrency = "INR",
                payableAmount = 100,
                feeCurrency = "INR",
                feeAmount = 0,
                state = "COMPLETED",
                errorCode = null,
                detailedErrorCode = null
            )
        )
    )

    val subscriptionPaymentPending = SubscriptionPayPaymentRM(
        orderId = "OMO2512100541148250725552V",
        state = "PENDING",
        currency = "INR",
        amount = 200,
        payableCurrency = "INR",
        payableAmount = 200,
        feeCurrency = "INR",
        feeAmount = 0,
        expireAt = 1765403600000,
        paymentDetails = listOf(
            SubscriptionPayPaymentPartRM(
                transactionId = "OM2512100541162002414481V",
                paymentMode = "UPI_QR",
                timestamp = 1765400720358,
                currency = "INR",
                amount = 200,
                payableCurrency = "INR",
                payableAmount = 200,
                feeCurrency = "INR",
                feeAmount = 0,
                state = "PENDING",
                errorCode = null,
                detailedErrorCode = null
            )
        )
    )


    val subscriptionPaymentFailed = SubscriptionPayPaymentRM(
        orderId = "OMO2512100704474211344686V",
        state = "FAILED",
        currency = "INR",
        amount = 200,
        payableCurrency = "INR",
        payableAmount = 200,
        feeCurrency = "INR",
        feeAmount = 0,
        expireAt = 1765407200000,
        paymentDetails = listOf(
            SubscriptionPayPaymentPartRM(
                transactionId = "OM2512100704483492051449V",
                paymentMode = "UPI_QR",
                timestamp = 1765404901629,
                currency = "INR",
                amount = 200,
                payableCurrency = "INR",
                payableAmount = 200,
                feeCurrency = "INR",
                feeAmount = 0,
                state = "FAILED",
                errorCode = "PAYMENT_FAILED",
                detailedErrorCode = "UPI_COLLECT_DECLINED"
            )
        )
    )





}