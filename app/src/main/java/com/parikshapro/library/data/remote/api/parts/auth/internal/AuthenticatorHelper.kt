package com.parikshapro.library.data.remote.api.parts.auth.internal

import okhttp3.Request

/**
 *Created by Niraj on 8/06/2025
 */
object AuthenticatorHelper {

    private const val HASH_PRIME = 31

    /**
     * Creates an identifier, which can identify the request by itself
     *
     * @param request request to create the identifier for
     * @return an identifier
     */
    fun createUniqueIdentifier(request: Request) =
        request.url.hashCode() + HASH_PRIME * request.method.hashCode()
}