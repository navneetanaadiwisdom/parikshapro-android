package com.parikshapro.library.data.remote.api.parts.students.dto

import com.parikshapro.library.data.remote.api.parts.offices.dto.OfficeEditDto
import com.parikshapro.library.types.students.StudentRM
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody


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


    val govtIdPath: String? =  null,
    val signaturePath : String? = null,

    val address: String? =null, // "Patna city",
    val city: String? =null, // "patna",
    val state: String? =null, // "Bihar",
    val zipcode: String? =null, // "800008",
    val country: String? =null, // "India",


    @Transient
    val exClearEmail: Boolean = false,
    @Transient
    val exClearExam: Boolean = false

) {

    companion object {
        fun fromStudent(student: StudentRM?)  : StudentEditDto{
            return if (student == null) {
                StudentEditDto()
            } else {
                StudentEditDto(
                    firstName = student.firstName,
                    middleName = student.middleName,
                    lastName = student.lastName,
                    emailId = student.emailId,
                    contact = student.contact,
                    whatsAppContact = student.whatsAppContact,
                    gender = student.gender,
                    bloodGroup = student.bloodGroup,
                    registrationDate = student.registrationDate, // already in String ISO format
                    exam = student.exam,
                    educationalQualification = student.educationalQualification,
                    photoPath = student.photoPath,

                    govtIdPath = student.govtIdPath,
                    signaturePath = student.signaturePath,


                    address = student.address,
                    city = student.city,
                    state = student.state,
                    zipcode = student.zipcode,
                    country = student.country
                )
            }
        }
    }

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

    fun toRequestBody(moshi: Moshi): RequestBody {
        val adapter = moshi.adapter(StudentEditDto::class.java).serializeNulls()
        val jsonMap = adapter.toJsonValue(this) as MutableMap<String, Any?>

//        // apply your explicit-null logic
//        if (exClearEmail) {
//            jsonMap["emailId"] = null
//        }
//
//        if (exClearExam) {
//            jsonMap["exam"] = null
//        }


        // serialize with nulls included
        val json = moshi.adapter(Map::class.java).serializeNulls().toJson(jsonMap)
        return json.toRequestBody("application/json; charset=utf-8".toMediaType())
    }
}