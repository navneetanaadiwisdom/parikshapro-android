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
            title = "Office",
            bgColorHex = "#635bff",
            timing = "0:57 min",
            header = "How to create Office?",
            content = "Create a office to allocate a seat to student",
            videoUrl = "https://youtu.be/V0NQa3EPiuw?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Shift",
            bgColorHex = "#ff6692",
            timing = "0:40 min",
            header = "How to create shift?",
            content = "Shift creation is required before creating office",
            videoUrl = "https://youtu.be/spkxjwjsz6E?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Registration, Locker Fee",
            bgColorHex = "#f8c20a",
            timing = "0:48 min",
            header = "How to set registration, locker fee?",
            content = "Set registration, locker fee demo video.",
            videoUrl = "https://youtu.be/EdpKrVOlvpA?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Student",
            bgColorHex = "#16cdc7",
            timing = "1:44 min",
            header = "How to add student ?",
            content = "Manage student entry here!",
            videoUrl = "https://youtu.be/katJ5qXoxl0?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Remove",
            bgColorHex = "#635bff",
            timing = "0:21 min",
            header = "How to remove student ?",
            content = "Remove student once the student left the library",
            videoUrl = "https://youtu.be/iOGvIH713Fk?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Rejoin",
            bgColorHex = "#ff6692",
            timing = "0:53 min",
            header = "How to rejoin student ?",
            content = "Rejoin student when the student come back",
            videoUrl = "https://youtu.be/0vsBqW68Jus?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#f8c20a",
            timing = "1:04 min",
            header = "How to track students payment?",
            content = "Search students payment",
            videoUrl = "https://youtu.be/BeAIYg5Rok0?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Library Info",
            bgColorHex = "#16cdc7",
            timing = "1:07 min",
            header = "How to update library info?",
            content = "Update library info",
            videoUrl = "https://youtu.be/kZLcxwkBGSU?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Locker",
            bgColorHex = "#635bff",
            timing = "0:32 min",
            header = "How to allocate locker number?",
            content = "Allocate locker number",
            videoUrl = "https://youtu.be/Bt4PNQSGup8?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Locker",
            bgColorHex = "#ff6692",
            timing = "0:39 min",
            header = "How to allocate locker number with payment?",
            content = "Allocate locker number with payment",
            videoUrl = "https://youtu.be/Bn5bVRnYgp8?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Locker",
            bgColorHex = "#f8c20a",
            timing = "0:39 min",
            header = "How to allocate locker number with payment?",
            content = "Allocate locker number with payment",
            videoUrl = "https://youtu.be/Bn5bVRnYgp8?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Locker Payment",
            bgColorHex = "#16cdc7",
            timing = "0:39 min",
            header = "How to make a locker fee payment?",
            content = "Locker fee payment",
            videoUrl = "https://youtu.be/wuUj0e7XV1w?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Unallocate Locker",
            bgColorHex = "#635bff",
            timing = "0:46 min",
            header = "How to unallocate locker number?",
            content = "Unallocate locker number",
            videoUrl = "https://youtu.be/p9ZQx1FbC6k?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Reallocate Locker",
            bgColorHex = "#ff6692",
            timing = "0:53 min",
            header = "How to reallocate locker number?",
            content = "Reallocate locker number",
            videoUrl = "https://youtu.be/lSZhzvgT6Xk?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Allocate Seat",
            bgColorHex = "#f8c20a",
            timing = "0:34 min",
            header = "How to allocate a seat number?",
            content = "Allocate a seat number",
            videoUrl = "https://youtu.be/lKxdzy3Agaw?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#16cdc7",
            timing = "0:34 min",
            header = "How to allocate seat number with payment?",
            content = "Allocate a seat number payment",
            videoUrl = "https://youtu.be/tq534InW_t4?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Unallocate Seat",
            bgColorHex = "#635bff",
            timing = "0:43 min",
            header = "How to unallocate a seat number?",
            content = "Unallocate a seat number",
            videoUrl = "https://youtu.be/_DaEDtvNBwc?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Reallocate Seat",
            bgColorHex = "#ff6692",
            timing = "0:57 min",
            header = "How to reallocate a seat number?",
            content = "Reallocate a seat number",
            videoUrl = "https://youtu.be/4kHPIHngVjc?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
            id = UUID.randomUUID().toString(),
            title = "Payment",
            bgColorHex = "#f8c20a",
            timing = "0:36 min",
            header = "How to make monthly fee payment?",
            content = "Monthly fee payment",
            videoUrl = "https://youtu.be/hpQWy5E6Soc?list=PLdMJNZbVtbQxaKKdGcLgonuMTjxlQLjYU"
        ),
        InstructionLM(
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
        )
    )
}