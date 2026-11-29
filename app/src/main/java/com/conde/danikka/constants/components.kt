package com.conde.danikka.constants

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import com.conde.danikka.ui.theme.DarkRegisterButton
import com.conde.danikka.ui.theme.DarkText

val TextFieldShape = RoundedCornerShape(50)

val DefaultButtonColors =  ButtonColors(
    containerColor = DarkRegisterButton,
    contentColor = DarkText,
    disabledContainerColor = DarkRegisterButton,
    disabledContentColor = DarkText
)