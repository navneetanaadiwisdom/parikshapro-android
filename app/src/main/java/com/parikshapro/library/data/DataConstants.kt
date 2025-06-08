package com.parikshapro.library.data


/**
 * Created by Niraj on 8/06/2025
 */
object DataConstants {

    object Pagination {
        const val PAGE_SIZE = 20
    }
    object Authorization {
        const val HEADER_X_AUTH_TOKEN = "X-Auth-Token" //Token.X_AUTH_TOKEN
        const val HEADER_X_LIBRARY_TENANT = "X-Library-Tenant"// Token.X_LIBRARY_TENANT

    }
    object TokenType {
        const val AUTH_IN_TENANT = "AUTH_IN_TENANT"
        const val ONLY_TENANT = "ONLY_TENANT"
    }



}