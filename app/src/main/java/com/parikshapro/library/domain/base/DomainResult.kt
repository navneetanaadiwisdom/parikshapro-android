package com.parikshapro.library.domain.base


/**
 * Created by Niraj on 9/06/2025
 */
sealed interface DomainResult<out T> {
    data class Success<T>(val value: T) : DomainResult<T>
    data class Failure(val throwable: Throwable? = null) :
        DomainResult<Nothing>
}