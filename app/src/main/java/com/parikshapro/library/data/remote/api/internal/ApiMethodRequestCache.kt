package com.parikshapro.library.data.remote.api.internal

import javax.inject.Inject
import javax.inject.Singleton

/**
 *Created by Niraj on 8/06/2025
 */
@Singleton
class ApiMethodRequestCache @Inject constructor() {

    private val map = HashMap<Int, String>()

    fun register(requestIdentifier: Int, tokenType: String) {
        map[requestIdentifier] = tokenType
    }

    fun getCredentialType(requestIdentifier: Int) = map[requestIdentifier]

    fun clear() {
        map.clear()
    }
}
