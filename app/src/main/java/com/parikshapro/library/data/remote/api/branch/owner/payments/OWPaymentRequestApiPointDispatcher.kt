package com.parikshapro.library.data.remote.api.branch.owner.payments

import com.parikshapro.library.BuildConfig
import com.parikshapro.library.data.local.datastore.PreferenceStorage
import com.parikshapro.library.data.remote.api.branch.owner.payments.dto.OWPaymentRequestEdit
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

    override suspend fun getAllRequests(
        kind: String?,
        status: String?,
        paymentType: String?,
        officeId: Int?
    ): Response<List<OWPaymentRequestRM>> {
        return if (isMock()) {
            mock.getAllRequests(kind, status, paymentType, officeId)
        } else {
            real.getAllRequests(kind, status, paymentType, officeId)
        }
    }

    override suspend fun getPendingRequests(
        kind: String?,
        paymentType: String?,
        officeId: Int?
    ): Response<List<OWPaymentRequestRM>> {
        return if (isMock()) {
            mock.getPendingRequests(kind, paymentType, officeId)
        } else {
            real.getPendingRequests(kind, paymentType, officeId)
        }
    }

    override suspend fun getRequestById(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        return if (isMock()) mock.getRequestById(id, kind) else real.getRequestById(id, kind)
    }

    override suspend fun approveRequest(
        id: Int,
        kind: String?,
        body: OWPaymentRequestEdit?
    ): Response<OWPaymentRequestRM> {
        return if (isMock()) mock.approveRequest(id, kind, body) else real.approveRequest(id, kind, body)
    }

    override suspend fun rejectRequest(id: Int, kind: String?): Response<OWPaymentRequestRM> {
        return if (isMock()) mock.rejectRequest(id, kind) else real.rejectRequest(id, kind)
    }

    @Deprecated("Use getAllRequests with kind=REGISTRATION instead")
    override suspend fun getRegistrationRequests(): Response<List<OWPaymentRequestRM>> {
        return if (isMock()) mock.getRegistrationRequests() else real.getRegistrationRequests()
    }

    @Deprecated("Use getPendingRequests with kind=REGISTRATION instead")
    override suspend fun getPendingRegistrationRequests(): Response<List<OWPaymentRequestRM>> {
        return if (isMock()) mock.getPendingRegistrationRequests() else real.getPendingRegistrationRequests()
    }

    @Deprecated("Use getRequestById with kind=REGISTRATION instead")
    override suspend fun getRegistrationRequestById(id: Int): Response<OWPaymentRequestRM> {
        return if (isMock()) mock.getRegistrationRequestById(id) else real.getRegistrationRequestById(id)
    }

    @Deprecated("Use approveRequest with kind=REGISTRATION instead")
    override suspend fun approveRegistrationRequest(
        id: Int,
        body: OWPaymentRequestEdit?
    ): Response<OWPaymentRequestRM> {
        return if (isMock()) {
            mock.approveRegistrationRequest(id, body)
        } else {
            real.approveRegistrationRequest(id, body)
        }
    }

    @Deprecated("Use rejectRequest with kind=REGISTRATION instead")
    override suspend fun rejectRegistrationRequest(id: Int): Response<OWPaymentRequestRM> {
        return if (isMock()) mock.rejectRegistrationRequest(id) else real.rejectRegistrationRequest(id)
    }
}
