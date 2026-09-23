package com.parikshapro.library.data.remote.api.branch.owner.payments

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.types.branch.owner.OWPaymentRequestRM
import kotlinx.coroutines.flow.first
import retrofit2.Response

/**
 * Created by Niraj Agent on 21-09-2026
 */
class OWPaymentRequestApiPointDispatcher(
    private val real: OWPaymentRequestApiPoint,
    private val mock: OWPaymentRequestApiPoint,
    private val preferenceStorage: PreferenceStorage
) : OWPaymentRequestApiPoint {

    private suspend fun isMock(): Boolean {
        return if (BuildConfig.DEBUG_OVERALL) {
            preferenceStorage.isMockMode.first() ?: true
        } else {
            false
        }
    }

    override suspend fun getPendingRequests(kind: String?, paymentType: String?): Response<List<OWPaymentRequestRM>> {
        return if (isMock()) mock.getPendingRequests(kind, paymentType) else real.getPendingRequests(kind, paymentType)
    }

    override suspend fun getRequestById(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        return if (isMock()) mock.getRequestById(id, kind) else real.getRequestById(id, kind)
    }

    override suspend fun approveRequest(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        return if (isMock()) mock.approveRequest(id, kind) else real.approveRequest(id, kind)
    }

    override suspend fun rejectRequest(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        return if (isMock()) mock.rejectRequest(id, kind) else real.rejectRequest(id, kind)
    }
}
