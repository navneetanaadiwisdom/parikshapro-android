package com.parikshapro.library.data.remote.base

/**
 *Created by Niraj on 08-02-2024
 */
sealed interface ApiResult<T> {

    class Success<T>(val data: T) : ApiResult<T>

    class Message<T>(val code: Int, val message: String?) : ApiResult<T>

    class Exception<T>(val throwable: Throwable): ApiResult<T>


}