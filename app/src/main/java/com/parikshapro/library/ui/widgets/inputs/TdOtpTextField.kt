package com.parikshapro.library.ui.widgets.inputs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.data.dummy.DummyDataShift
import com.parikshapro.library.ui.pages.shifts.edit.forms.ShiftFormWidget
import com.parikshapro.library.ui.resources.drawable.TdResDrawable
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


/**
 * Created by Niraj on 06-08-2025
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TdOtpTextField(
    modifier: Modifier = Modifier,
    otpText: String,
    otpCount: Int = 6,
    onOtpTextChange: (String, Boolean) -> Unit,
    onOtpSubmit: () -> Unit = {}
) {

    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
//    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) {
        if (otpText.length > otpCount) {
            throw IllegalArgumentException("Otp text value must not have more than otpCount: $otpCount characters")
        }
    }


    BasicTextField(
        modifier = modifier,//.focusRequester(focusRequester).then(Modifier),
        value = TextFieldValue(otpText, selection = TextRange(otpText.length)),
        cursorBrush = if (isFocused)
            SolidColor(MaterialTheme.colorScheme.primary)
        else
            SolidColor(Color.Transparent),
        interactionSource = interactionSource,

        textStyle = TdResTextStyles.h4.copy(shadow = TdResDrawable.textShadowNormal),
        singleLine = true,
        onValueChange = {
            if (it.text.length <= otpCount) {
                onOtpTextChange.invoke(it.text, it.text.length == otpCount)
            }
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        keyboardActions = KeyboardActions(onDone = {
            if (otpText.length == otpCount) {
                onOtpSubmit()
            }
        }),
        decorationBox = {
            Row(
//                Modifier
//                    .clickable(
//                        interactionSource = interactionSource,
//                        indication = null
//                    ) {
//                        // request focus on click/tap
//                        focusRequester.requestFocus()
//                    },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(otpCount) { index ->
                    CharView(
                        index = index,
                        text = otpText,
                        parentHasFocus = isFocused,
                                otpCount
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
        }
    )
}

@Composable
private fun CharView(
    index: Int,
    text: String,
    parentHasFocus: Boolean = true,
    otpCount: Int = 6

) {
//    val isFocused = text.length == index
    val isEmpty = text.length < index
    val char = when {
        index == text.length -> ""
        index > text.length -> ""
        else -> text[index].toString()
    }
    val isCellFocused = parentHasFocus && (index == text.length) && (text.length < otpCount)

    // Blink state
    var showCursor by remember { mutableStateOf(true) }
    LaunchedEffect(isCellFocused) {
        if (!isCellFocused) {
            showCursor = false
            return@LaunchedEffect
        }
        while (isCellFocused) {
            showCursor = !showCursor
            delay(350)
        }
    }


    /*val scope = rememberCoroutineScope()
    val (cursorSymbol, setCursorSymbol) = remember { mutableStateOf("") }

    LaunchedEffect(key1 = cursorSymbol, isFocused) {
        if (isFocused) {
            scope.launch {
                delay(350)
                setCursorSymbol(if (cursorSymbol.isEmpty()) "|" else "")
            }
        }
    }*/

    Text(
        modifier = Modifier
            .border(
                2.dp,
                if (!isEmpty && parentHasFocus) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurface.copy(
                    alpha = 0.3f
                ),
                shape = RoundedCornerShape(12.dp)
            )

            .width(48.dp)
            .heightIn(min = 48.dp)

            .wrapContentHeight(align = Alignment.CenterVertically),
//            .padding(bottom = 10.dp, top = 4.dp, )
//            .padding(2.dp)
        text = when {
            isCellFocused && showCursor -> "|"       // blink only when parent has focus
            else -> char
        },
//        if (isFocused) cursorSymbol else char,

        style = TdResTextStyles.h4,
        color = if (isCellFocused) {
            MaterialTheme.colorScheme.onSurface
        } else {
            MaterialTheme.colorScheme.onSurface
        },
        textAlign = TextAlign.Center,

        )
}

@Preview(showBackground = true)
@Composable
fun TdOtpTextFieldPreview() {
    var state = remember {
        mutableStateOf(DummyDataShift.FORM_EDIT)
    }
    ParikshaProLibraryTheme(
        darkTheme = true
    ) {
        Column(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface
                ),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            CharView(
                index = 1,
                text = "",
                parentHasFocus = false,
                6
            )
            TdOtpTextField(
                otpText = "23",
                onOtpTextChange = { value, otpInputFilled ->
//                    phoneOtpState.value = phoneOtpState.value.copy(otpCode = value)
                },
                onOtpSubmit = { /*onSubmitVerify()*/ })

            TdOtpTextField(

                modifier = Modifier.focusProperties { canFocus = false },
                otpText = "",
                onOtpTextChange = { value, otpInputFilled ->
//                    phoneOtpState.value = phoneOtpState.value.copy(otpCode = value)
                },
                onOtpSubmit = { /*onSubmitVerify()*/ })
        }

    }
}