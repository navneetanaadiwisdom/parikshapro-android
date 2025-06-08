package com.parikshapro.library.data.remote.api.parts.auth.internal

import com.parikshapro.library.data.DataConstants


/**
 *Created by Niraj on 8/06/2025
 */
@Target(AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER,
    AnnotationTarget.PROPERTY_SETTER
)
@Retention(AnnotationRetention.RUNTIME)
annotation class Authorized(val tokenType: String =  DataConstants.TokenType.AUTH_IN_TENANT) {

}
