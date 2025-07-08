package com.parikshapro.library.ui.pages.shifts.edit.forms

import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.utils.isEqualTo


/**
 * Created by Niraj on 7/07/2025
 */
data class ShiftFormState(
    val shiftName: String ="", // "off1",
    val amountPerMonth: Double? = null,
    val startTime: DateTimeEntity? =null,
    val endTime: DateTimeEntity? =null,
    val shift: ShiftRM? = null,

    val usernameError: String? = null,
    val isEnabled: Boolean = false,
    val submissionSuccess: Boolean = false
) {

    /*
    {"id":204,"officeId":92,"shiftName":"dsds","startTime":"09:53","endTime":"04:53","amountPerMonth":400,"isActive":true}

     */

    fun isValid(): Boolean {
        return shiftName.isNotBlank() && amountPerMonth!=null && amountPerMonth>0.0f && startTime!=null &&
                endTime !=null
    }

    fun isModified(shift: ShiftRM?): Boolean {

        return shift?.let { it ->
            shiftName != (it.shiftName ?: "") ||
                    startTime?.toFormattedDtoTime() != it.startTime ||
                    endTime?.toFormattedDtoTime() != it.endTime ||
                    amountPerMonth==null && it.amountPerMonth!=null ||
                    amountPerMonth?.isEqualTo(it.amountPerMonth)!=true


//                                ||
//                                state.selectedShiftIds != office.shiftIds.toSet()
        } ?: true
    }

    fun bind(shift: ShiftRM): ShiftFormState {
        return copy(
            shiftName = shift.shiftName ?: "",
            amountPerMonth = shift.amountPerMonth,
            startTime = DateTimeEntity.fromDto(shift.startTime),
            endTime = DateTimeEntity.fromDto(shift.endTime)
        )
    }

    fun toDto(): ShiftEditDto {

        return ShiftEditDto(
            shiftName = shiftName,
            amountPerMonth = amountPerMonth,
            startTime = startTime?.toFormattedDtoTime(),
            endTime = endTime?.toFormattedDtoTime()
        )
    }
}