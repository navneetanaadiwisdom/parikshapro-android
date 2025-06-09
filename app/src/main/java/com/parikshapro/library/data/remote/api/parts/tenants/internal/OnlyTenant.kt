package com.parikshapro.library.data.remote.api.parts.tenants.internal

import com.parikshapro.library.data.DataConstants

/**
 *Created by Niraj on 8/06/2025
 */
@Target(AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER,
    AnnotationTarget.PROPERTY_SETTER
)
@Retention(AnnotationRetention.RUNTIME)
annotation class OnlyTenant(val tokenType: String =  DataConstants.TokenType.ONLY_TENANT) {

}