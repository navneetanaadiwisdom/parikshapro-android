package com.parikshapro.library.data.remote.base

import com.parikshapro.library.data.DataConstants
import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.Moshi
import com.squareup.moshi.adapter
import retrofit2.HttpException
import retrofit2.Response

/**
 *Created by Niraj on 08-02-2024
 */

suspend fun <T : Any> handleApi(
    execute: suspend () -> Response<T>
): ApiResult<T> {
    return try {
        val response = execute()
        val body = response.body()
        if (response.isSuccessful && body != null) {
            ApiResult.Success(body, null)
        } else {
            val message = response.message()

            val errorBody = response.errorBody()
            if (errorBody != null) {

                try {

                    val moshi: Moshi = Moshi.Builder().build()
                    val jsonAdapter: JsonAdapter<ApiErrorDto> =
                        moshi.adapter(ApiErrorDto::class.java)//er<ApiErrorDto>()

                    val errorResult = jsonAdapter.fromJson(errorBody.string())
//                    Timber.d("handleApi isSuccessful 1: ${errorResult?.message}")
                    if (errorResult?.message != null) {
                        return ApiResult.Message(
                            code = response.code(),
                            message = errorResult.message
                        )

                    }


                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }


//            Timber.d("handleApi isSuccessful 2: ${message}")
            ApiResult.Message(code = response.code(), message = message)
        }
    } catch (e: HttpException) {
//        val message = e.message()
//        Timber.d("handleApi error: ${message}")
        ApiResult.Message(code = e.code(), message = e.message())
    } catch (e: Throwable) {
        ApiResult.Exception(e)
    }
}


suspend fun <T : Any> handleApiForHeaders(
    headerKeys:List<String>,
    execute: suspend () -> Response<T>
): ApiResult<T> {
    return try {
        val response = execute()
        val body = response.body()
        if (response.isSuccessful && body != null) {

            var headers = response.headers()
            val headerResult = headerKeys.mapNotNull { key -> headers[key]?.let { Pair(key, it) }  }

            ApiResult.Success(body, headerResult)
        } else {
            val message = response.message()

            val errorBody = response.errorBody()
            if (errorBody != null) {

                try {

                    val moshi: Moshi = Moshi.Builder().build()
                    val jsonAdapter: JsonAdapter<ApiErrorDto> =
                        moshi.adapter(ApiErrorDto::class.java)//er<ApiErrorDto>()

                    val errorResult = jsonAdapter.fromJson(errorBody.string())
//                    Timber.d("handleApi isSuccessful 1: ${errorResult?.message}")
                    if (errorResult?.message != null) {
                        return ApiResult.Message(
                            code = response.code(),
                            message = errorResult.message
                        )

                    }


                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }


//            Timber.d("handleApi isSuccessful 2: ${message}")
            ApiResult.Message(code = response.code(), message = message)
        }
    } catch (e: HttpException) {
//        val message = e.message()
//        Timber.d("handleApi error: ${message}")
        ApiResult.Message(code = e.code(), message = e.message())
    } catch (e: Throwable) {
        ApiResult.Exception(e)
    }
}