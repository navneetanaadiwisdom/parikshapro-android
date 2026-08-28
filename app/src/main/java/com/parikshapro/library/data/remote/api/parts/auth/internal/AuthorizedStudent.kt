package com.parikshapro.library.data.remote.api.parts.auth.internal

import com.parikshapro.library.data.DataConstants


/**
 * Created by Niraj Agent on 23-08-2026
 */
@Target(AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER,
    AnnotationTarget.PROPERTY_SETTER
)
@Retention(AnnotationRetention.RUNTIME)
annotation class AuthorizedStudent(val tokenType: String =  DataConstants.TokenType.AUTH_STUDENT)
