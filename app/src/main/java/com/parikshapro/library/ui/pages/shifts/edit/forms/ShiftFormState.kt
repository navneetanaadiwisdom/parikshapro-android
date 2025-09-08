package com.parikshapro.library.ui.pages.shifts.edit.forms

import com.parikshapro.library.data.remote.api.parts.shifts.dto.ShiftEditDto
import com.parikshapro.library.types.datetime.DateTimeEntity
import com.parikshapro.library.types.shifts.ShiftRM
import com.parikshapro.library.ui.pages.offices.edit.forms.OfficeInfoFormState
import com.parikshapro.library.utils.isEqualTo
import timber.log.Timber


/**
 * Created by Niraj on 7/07/2025
 */
data class ShiftFormState(
    val shiftName: String ="", // "off1",
    val amountPerMonth: Double? = null,
    val startTime: DateTimeEntity? =null,
    val endTime: DateTimeEntity? =null,
    val shift: ShiftRM? = null,
    val otherShiftTimings: List<Pair<DateTimeEntity, DateTimeEntity>> = emptyList(),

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

        Timber.d("isModified endTime: ${startTime?.toFormattedDtoTime()},  ${shift?.startTime} ")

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
            shift = shift,
            shiftName = shift.shiftName ?: "",
            amountPerMonth = shift.amountPerMonth,
            startTime = DateTimeEntity.fromDto(shift.startTime),
            endTime = DateTimeEntity.fromDto(shift.endTime)
        )
    }

    fun bindOtherShifts(shifts: List<ShiftRM>): ShiftFormState {
        val otherShifts = shifts
            .filter { it.id != shift?.id } // exclude the current shift
            .mapNotNull { s ->
                val start = DateTimeEntity.fromDto(s.startTime)
                val end = DateTimeEntity.fromDto(s.endTime)
                if (start != null && end != null) start to end else null
            }

        return copy(otherShiftTimings = otherShifts)
    }

 /*   fun canSetTime(time: DateTimeEntity):  Boolean{

        // TODO return true if time is not between the timing of any other shift
        return otherShiftTimings.none { (start, end) ->
            // Handle overnight shifts (e.g. start=22:00, end=06:00)
            if (start < end) {
                // Normal range: time must not lie between start and end
                time >= start && time < end
            } else {
                // Overnight range: valid if time is NOT between start–24 or 0–end
                time >= start || time < end
            }
        }

    }*/

    fun canSetTime(startTime: DateTimeEntity?, endTime: DateTimeEntity?): Boolean {

        if (startTime == null && endTime == null) return true

        return otherShiftTimings.none { (otherStart, otherEnd) ->
            when {
                startTime != null && endTime != null -> {
                    shiftsExactSame(startTime, endTime, otherStart, otherEnd)
                }
                else -> false
            }
//            shiftsOverlap(startTime, endTime, otherStart, otherEnd)
        }
    }



    fun canSetTimeCheckOverlap(startTime: DateTimeEntity?, endTime: DateTimeEntity?): Boolean {

        if (startTime == null && endTime == null) return true

        return otherShiftTimings.none { (otherStart, otherEnd) ->
            when {
                startTime != null && endTime != null -> {
                    shiftsOverlap(startTime, endTime, otherStart, otherEnd)
                }
                startTime != null -> {
                    isTimeInShift(startTime, otherStart, otherEnd)
                }
                endTime != null -> {
                    isTimeInShift(endTime, otherStart, otherEnd)
                }
                else -> false
            }
//            shiftsOverlap(startTime, endTime, otherStart, otherEnd)
        }
    }

    fun toDto(): ShiftEditDto {

        return ShiftEditDto(
            shiftName = shiftName.trimEnd(),
            amountPerMonth = amountPerMonth,
            startTime = startTime?.toFormattedDtoTime(),
            endTime = endTime?.toFormattedDtoTime()
        )
    }

    fun resetDto(): ShiftFormState {

        return if (this.shift != null) {
            bind(this.shift)
        } else {
            ShiftFormState()
        }
    }

    private fun shiftsExactSame(
        start1: DateTimeEntity, end1: DateTimeEntity,
        start2: DateTimeEntity, end2: DateTimeEntity
    ): Boolean {
        val (s1, e1) = normalizeShift(start1, end1)
        val (s2, e2) = normalizeShift(start2, end2)

        return s1 == s2 && e1 == e2
    }

    private fun shiftsOverlap(
        start1: DateTimeEntity, end1: DateTimeEntity,
        start2: DateTimeEntity, end2: DateTimeEntity
    ): Boolean {
        val (s1, e1) = normalizeShift(start1, end1)
        val (s2, e2) = normalizeShift(start2, end2)

        return s1 < e2 && s2 < e1
    }

    private fun isTimeInShift(time: DateTimeEntity, shiftStart: DateTimeEntity, shiftEnd: DateTimeEntity): Boolean {
        val t = time.toSeconds()
        val s = shiftStart.toSeconds()
        val e = shiftEnd.toSeconds()

        return if (s < e) {
            t in s until e
        } else {
            t >= s || t < e // overnight
        }
    }

    private fun normalizeShift(start: DateTimeEntity, end: DateTimeEntity): Pair<Int, Int> {
        val startSec = start.toSeconds()
        var endSec = end.toSeconds()
        if (endSec <= startSec) endSec += 24 * 3600 // Overnight shift

        return startSec to endSec
    }

    private fun normalizeShiftMinute(start: DateTimeEntity, end: DateTimeEntity): Pair<Int, Int> {
        val startMin = start.toMinutes()
        var endMin = end.toMinutes()
        if (endMin <= startMin) endMin += 24 * 60 // Overnight shift

        return startMin to endMin
    }
}