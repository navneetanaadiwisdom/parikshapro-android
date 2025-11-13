package com.parikshapro.library.data.remote

import com.parikshapro.library.types.instructions.InstructionLM
import java.util.UUID


/**
 * Created by Niraj on 13-08-2025
 */
object DataHelpBook {

    val INSTRUCTIONS: List<InstructionLM> = listOf(

        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Demo video",
            bgColorHex = "#16cdc7",
            timing = "0:20 min",
            header = "Basic Features ParikshaPro Library software Mobile App.",
            content = "",
            videoUrl = "https://youtu.be/QODMDDJcvu8"
        ),

        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Office",
            bgColorHex = "#635bff",
            timing = "0:57 min",
            header = "How to create Office?",
            content = "Office creation is required before creating shift",
            videoUrl = "https://youtube.com/shorts/pWVUaVkYCII"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Shift",
            bgColorHex = "#ff6692",
            timing = "0:40 min",
            header = "How to create shift?",
            content = "Create shift(s) to allocate a seat to student.",
            videoUrl = "https://youtube.com/shorts/eKgtRU47hEI"
        ),
        /*InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Registration, Locker Fee",
            bgColorHex = "#f8c20a",
            timing = "0:48 min",
            header = "How to set registration, locker fee?",
            content = "Set registration, locker fee demo video.",
            videoUrl = "https://youtu.be/EdpKrVOlvpA?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),*/
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Student",
            bgColorHex = "#16cdc7",
            timing = "1:44 min",
            header = "How to add student ?",
            content = "Manage student entry here!",
            videoUrl = "https://youtube.com/shorts/a2v8debqlgY"
        ),


        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Search Student",
            bgColorHex = "#16cdc7",
            timing = "1:44 min",
            header = "How to search student?",
            content = "Search student by status",
            videoUrl = "https://youtube.com/shorts/_r9Ue2CHUpI"
        ),


        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Remove",
            bgColorHex = "#635bff",
            timing = "0:21 min",
            header = "How to remove student ?",
            content = "Remove student once the student left the library",
            videoUrl = "https://youtube.com/shorts/oR-omCXai-g"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Rejoin",
            bgColorHex = "#ff6692",
            timing = "0:53 min",
            header = "How to rejoin student ?",
            content = "Rejoin student when the student come back",
            videoUrl = "https://youtube.com/shorts/BYzxksA5WyY"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#f8c20a",
            timing = "1:04 min",
            header = "How to track students payment?",
            content = "Search students payment",
            videoUrl = "https://youtube.com/shorts/GUzoWDFA1RA"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Library Info",
            bgColorHex = "#16cdc7",
            timing = "1:07 min",
            header = "How to update library info?",
            content = "Update library info",
            videoUrl = "https://youtube.com/shorts/SZfoKZMNbZw"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Locker",
            bgColorHex = "#635bff",
            timing = "0:32 min",
            header = "How to allocate locker number?",
            content = "Allocate locker number",
            videoUrl = "https://youtube.com/shorts/jAjvNoSqT0w"
        ),
        /*InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Locker",
            bgColorHex = "#ff6692",
            timing = "0:39 min",
            header = "How to allocate locker number with payment?",
            content = "Allocate locker number with payment",
            videoUrl = "https://youtu.be/Bn5bVRnYgp8?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),*/

        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Locker Payment",
            bgColorHex = "#16cdc7",
            timing = "0:39 min",
            header = "How to make a locker fee payment?",
            content = "Locker fee payment",
            videoUrl = "https://youtube.com/shorts/PAvl8NkEQaA"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Unallocate Locker",
            bgColorHex = "#635bff",
            timing = "0:46 min",
            header = "How to unallocate locker number?",
            content = "Unallocate locker number",
            videoUrl = "https://youtube.com/shorts/O0wJn8RnNVI"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Reallocate Locker",
            bgColorHex = "#ff6692",
            timing = "0:53 min",
            header = "How to reallocate locker number?",
            content = "Reallocate locker number",
            videoUrl = "https://youtube.com/shorts/XeHKjb6u87A"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Allocate Seat",
            bgColorHex = "#f8c20a",
            timing = "0:34 min",
            header = "How to allocate a seat number?",
            content = "Allocate a seat number",
            videoUrl = "https://youtube.com/shorts/9RCx9lp9Xqg"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Unallocate Seat",
            bgColorHex = "#635bff",
            timing = "0:43 min",
            header = "How to unallocate a seat number?",
            content = "Unallocate a seat number",
            videoUrl = "https://youtube.com/shorts/nNxKWgnrpsI"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Reallocate Seat",
            bgColorHex = "#ff6692",
            timing = "0:57 min",
            header = "How to reallocate a seat number?",
            content = "Reallocate a seat number",
            videoUrl = "https://youtube.com/shorts/i7jW_2GHcNo"
        ),

        /*InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#16cdc7",
            timing = "0:34 min",
            header = "How to allocate seat number with payment?",
            content = "Allocate a seat number payment",
            videoUrl = "https://youtu.be/tq534InW_t4?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),*/
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#f8c20a",
            timing = "0:36 min",
            header = "How to make monthly fee payment?",
            content = "Monthly fee payment",
            videoUrl = "https://youtube.com/shorts/Yfv5ZINIllo"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#16cdc7",
            timing = "0:20 min",
            header = "How to make a registration fee payment?",
            content = "Registration fee payment",
            videoUrl = "https://youtube.com/shorts/RNCFEv1S9iQ"
        ),

        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#16cdc7",
            timing = "0:20 min",
            header = "How to view & share monthly fee or locker fee payment receipt via WhatsApp?",
            content = "View or Share payment receipt",
            videoUrl = "https://youtube.com/shorts/uspmBdjadw0"
        ),

        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Due Reminder",
            bgColorHex = "#16cdc7",
            timing = "0:20 min",
            header = "How to share locker fee due reminder via WhatsApp?",
            content = "Share locker fee due reminder",
            videoUrl = "https://youtube.com/shorts/Gk57VtqTLQY"
        ),

        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Due Reminder",
            bgColorHex = "#16cdc7",
            timing = "0:20 min",
            header = "How to share monthly fee due reminder via WhatsApp?",
            content = "Share monthly fee due reminder",
            videoUrl = "https://youtube.com/shorts/A0h-sl8BcHs"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Analytics",
            bgColorHex = "#16cdc7",
            timing = "0:20 min",
            header = "How to View the Seat Allocation Analytics & Student Joined/Left Analytics?",
            content = "Seat allocation analytics & students left/joined analytics",
            videoUrl = "https://youtube.com/shorts/AxZmROQoWeg"
        ),

        /*InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#16cdc7",
            timing = "0:20 min",
            header = "How to view registration fee payment receipt?",
            content = "View registration fee payment receipt",
            videoUrl = "https://youtu.be/2ZmDnb4Ae4Y?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#635bff",
            timing = "0:34 min",
            header = "How to view monthly fee or locker fee payment?",
            content = "View monthly fee or locker fee payment",
            videoUrl = "https://youtu.be/YLHcEQusVKI?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        )*/
    )
}