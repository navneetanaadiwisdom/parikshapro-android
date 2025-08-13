package com.parikshapro.library.types.instructions


/**
 * Created by Niraj on 13-08-2025
 */
data class InstructionLM( val id: String,
                     val title: String,        // grouping key e.g. "Office", "Shift"
                     val bgColorHex: String?,  // e.g. "#ff6692"
                     val timing: String?,      // e.g. "0:40 min"
                     val header: String,       // visible on card
                     val content: String,
                     val videoUrl: String? = null
) {

}