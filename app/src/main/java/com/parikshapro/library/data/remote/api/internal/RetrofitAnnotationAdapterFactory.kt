package com.parikshapro.library.data.remote.api.internal

import com.parikshapro.library.data.remote.api.parts.auth.internal.Authorized
import com.parikshapro.library.data.remote.api.parts.auth.internal.AuthorizedStudent
import com.parikshapro.library.data.remote.api.parts.tenants.internal.OnlyTenant
import retrofit2.Call
import retrofit2.CallAdapter
import retrofit2.Retrofit
import java.lang.reflect.Type
import javax.inject.Inject

/**
 *Created by Niraj on 8/06/2025
 */
class RetrofitAnnotationAdapterFactory @Inject constructor(var mApiMethodRequestCache: ApiMethodRequestCache) : CallAdapter.Factory() {

    override fun get(
        returnType: Type,
        annotations: Array<Annotation>,
        retrofit: Retrofit
    ): CallAdapter<*, *>? {
        val auth = isAuthenticated(annotations)

        val authStudent = isStudentAuthenticated(annotations)

        val tenant =    needTenant(annotations);


        val callAdapterFactories = retrofit.callAdapterFactories()
            .filterNot { it is RetrofitAnnotationAdapterFactory }
        for (i in callAdapterFactories.indices) {
            val adapter = callAdapterFactories[i].get(returnType, annotations, retrofit)
            adapter?.let { it1 ->
                auth?.let {
                    return RetrofitAnnotationCallAdapter(
                        it1 as CallAdapter<Any, out Any>,
                        auth.tokenType,
                        mApiMethodRequestCache)
                }

                authStudent?.let {
                    return RetrofitAnnotationCallAdapter(
                        it1 as CallAdapter<Any, out Any>,
                        authStudent.tokenType,
                        mApiMethodRequestCache)
                }

                tenant?.let {
                    return RetrofitAnnotationCallAdapter(
                        it1 as CallAdapter<Any, out Any>,
                        tenant.tokenType,
                        mApiMethodRequestCache)
                }
                return adapter
            }
        }
        return null

    }



    /**
     * checks if an [Authenticated] annotation exists on this request.
     *
     * @param annotations annotations to check
     * @return if the [Authenticated] annotation exists it returns it, otherwise `null`
     */
    private fun isAuthenticated(annotations: Array<Annotation>): Authorized? {
        for (annotation in annotations) {
            if (Authorized::class == annotation.annotationClass) return annotation as Authorized
        }
        return null
    }

    private fun isStudentAuthenticated(annotations: Array<Annotation>): AuthorizedStudent? {
        for (annotation in annotations) {
            if (AuthorizedStudent::class == annotation.annotationClass) return annotation as AuthorizedStudent
        }
        return null
    }


    private fun needTenant(annotations: Array<Annotation>): OnlyTenant? {
        for (annotation in annotations) {
            if (OnlyTenant::class == annotation.annotationClass) return annotation as OnlyTenant
        }
        return null
    }

    /**
     * This [CallAdapter] is a wrapper adapter. After registering the request as an
     * authenticated request, it executes the given [CallAdapter.adapt] call
     *
     * @param <CREDENTIAL_TYPE>  Type of Token to use
     * @param <RETURN_TYPE> Return type of the call
     */
    internal class RetrofitAnnotationCallAdapter<RETURN_TYPE : Any>(
        private val adapter: CallAdapter<Any, RETURN_TYPE>,
        private val tokenType: String,
        private val registration: ApiMethodRequestCache
    ) : CallAdapter<Any, RETURN_TYPE> {

        override fun responseType(): Type = adapter.responseType()

        override fun adapt(call: Call<Any>): RETURN_TYPE {
            registration.register(
                ApiRequestHelper.createUniqueIdentifier(
                    call.request()
                ), tokenType)
            return adapter.adapt(call)
        }
    }
}