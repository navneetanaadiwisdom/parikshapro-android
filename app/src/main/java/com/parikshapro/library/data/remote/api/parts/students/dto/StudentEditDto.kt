package com.parikshapro.library.data.remote.api.parts.students.dto

import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi


/**
 * Created by Niraj on 15/07/2025
 */
@JsonClass(generateAdapter = true)
data class StudentEditDto(
    val firstName: String? = null,
    val middleName: String? = null,
    val lastName: String? = null,
    val emailId: String? = null,
    val contact: String? = null,
    val whatsAppContact: String? = null,
    val gender: String? = null,
    val bloodGroup:  String?  =null,
    val registrationDate: String? = null, // Keep as String if backend expects ISO format
    val exam: String? =  null,
    val educationalQualification: String? =  null,
    val photoPath: String? =  null,

    val address: String? =null, // "Patna city",
    val city: String? =null, // "patna",
    val state: String? =null, // "Bihar",
    val zipcode: String? =null, // "800008",
    val country: String? =null, // "India",
) {

    fun toJsonMap(moshi: Moshi): Map<String, Any?>? {
        val adapter = moshi.adapter(StudentEditDto::class.java)
        val jsonMap = adapter.toJsonValue(this) as? MutableMap<String, Any?>


        if(jsonMap==null)return null;



//        if (exClearTotalLocker) {
//            jsonMap["totalLocker"] = null
//            jsonMap["lockerFee"] = null
//        }

        return jsonMap
    }
}