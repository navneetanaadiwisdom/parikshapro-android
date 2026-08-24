package com.parikshapro.library.ui.resources.values

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.GoogleFont
import com.parikshapro.library.R
import androidx.compose.ui.text.googlefonts.Font

/**
 * Created by Niraj on 31-12-2024.
 */
object TdResTextStyles {

//    private object TextDownloadableFontsSnippet1 {
        // [START android_compose_text_df_provider]
        val provider = GoogleFont.Provider(
            providerAuthority = "com.google.android.gms.fonts",
            providerPackage = "com.google.android.gms",
            certificates = R.array.com_google_android_gms_fonts_certs
        )
        // [END android_compose_text_df_provider]
//    }


    val fontNameAlbert = GoogleFont("Albert Sans")

    val fontsAlbert = FontFamily(

        Font(googleFont= fontNameAlbert ,
            fontProvider = provider, weight =  FontWeight.Light),
        Font(googleFont= fontNameAlbert ,
            fontProvider = provider,),
        Font(googleFont= fontNameAlbert ,
            fontProvider = provider, FontWeight.Medium),
        Font(googleFont= fontNameAlbert ,
            fontProvider = provider, FontWeight.SemiBold),
        Font(googleFont= fontNameAlbert ,
            fontProvider = provider, FontWeight.Bold)
    )



    val h1 = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Medium,
        fontSize = TdResDimens.sp40
    )

    val h1SemiBold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.SemiBold,
        fontSize = TdResDimens.sp40
    )

    val h1Bold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Bold,
        fontSize = TdResDimens.sp40
    )


    val h2 = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Normal,
        fontSize = TdResDimens.sp34
    )

    val h2SemiBold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.SemiBold,
        fontSize = TdResDimens.sp36
    )

    val h3 = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Normal,
        fontSize = TdResDimens.sp28
    )
    val h3SemiBold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.SemiBold,
        fontSize = TdResDimens.sp28
    )

    val h4 = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Normal,
        fontSize = TdResDimens.sp20
    )

    val h4Medium = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Medium,
        fontSize = TdResDimens.sp20
    )

    val h4SemiBold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.SemiBold,
        fontSize = TdResDimens.sp20
    )

    val h5 = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Normal,
        fontSize = TdResDimens.sp18
    )
    val h5Medium = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Medium,
        fontSize = TdResDimens.sp18
    )
    val h5SemiBold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.SemiBold,
        fontSize = TdResDimens.sp18
    )

    val h6 = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Normal,
        fontSize = TdResDimens.sp16
    )

    val h6Medium = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Medium,
        fontSize = TdResDimens.sp16
    )

    val h6SemiBold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.SemiBold,
        fontSize = TdResDimens.sp16
    )


    val p1 = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Normal,
        fontSize = TdResDimens.sp16
    )
    val p1SemiBold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.SemiBold,
        fontSize = TdResDimens.sp16
    )

    val p2 = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Normal,
        fontSize = TdResDimens.sp14
    )
    val p2SemiBold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.SemiBold,
        fontSize = TdResDimens.sp14
    )

    val p3 = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Normal,
        fontSize = TdResDimens.sp12
    )
    val p3SemiBold = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.SemiBold,
        fontSize = TdResDimens.sp12
    )


    val button = TextStyle(
        fontFamily = fontsAlbert,
//        lineHeight =  0.4.em ,

        fontWeight = FontWeight.Medium,
                fontSize = TdResDimens.sp18
    )

    val buttonSmall = TextStyle(
        fontFamily = fontsAlbert,
//        lineHeight =  0.4.em ,

        fontWeight = FontWeight.Medium,
        fontSize = TdResDimens.sp15
    )

    val caption = TextStyle(
        fontFamily = fontsAlbert,
        fontWeight = FontWeight.Normal,
        fontSize = TdResDimens.sp12
    )

    val textDefaultShadow = Shadow(
        color = Color.Black.copy(0.26f),
        offset = Offset(0f, 4f),
        blurRadius = 3f
    )
}