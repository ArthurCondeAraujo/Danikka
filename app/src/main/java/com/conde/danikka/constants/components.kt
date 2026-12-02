package com.conde.danikka.constants

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import com.conde.danikka.ui.theme.DarkInputBackground
import com.conde.danikka.ui.theme.DarkInputBorder
import com.conde.danikka.ui.theme.DarkInputText
import com.conde.danikka.ui.theme.DarkRegisterButton
import com.conde.danikka.ui.theme.DarkText

val TextFieldShape = RoundedCornerShape(50)

val DefaultButtonColors =  ButtonColors(
    containerColor = DarkRegisterButton,
    contentColor = DarkText,
    disabledContainerColor = DarkRegisterButton,
    disabledContentColor = DarkText
)

val DarkButtonColors =  ButtonColors(
    containerColor = DarkInputBackground,
    contentColor = DarkText,
    disabledContainerColor = DarkInputBackground,
    disabledContentColor = DarkText
)

@Composable
fun GeneralTextFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = DarkInputBackground,
    unfocusedContainerColor = DarkInputBackground,
    focusedTextColor = DarkInputText,
    focusedBorderColor = DarkInputBorder,
    unfocusedBorderColor = DarkInputBorder,
    unfocusedTextColor = DarkInputText
)

@Composable
fun DarkCardColors(): CardColors = CardDefaults.cardColors(
    containerColor = DarkInputBackground
)