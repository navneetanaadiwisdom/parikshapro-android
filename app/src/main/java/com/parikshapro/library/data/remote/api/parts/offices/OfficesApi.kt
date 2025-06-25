package com.parikshapro.library.data.remote.api.parts.offices

import com.parikshapro.library.data.remote.base.handleApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * Created by Niraj on 24/06/2025
 */
class OfficesApi @Inject constructor(
    val apiPoint: OfficesApiPoint

) {


    suspend fun getAll() = withContext(Dispatchers.IO) {
        return@withContext handleApi(

        ) { apiPoint.getAll() }
    }

    suspend fun  getById( id: String) = withContext(Dispatchers.IO) {
        return@withContext handleApi {  apiPoint.byId(id)  }
    }


}