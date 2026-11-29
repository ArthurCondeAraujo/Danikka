package com.conde.danikka.components.General

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.conde.danikka.ui.theme.DarkRegisterButton
import com.conde.danikka.ui.theme.DarkText

@Composable
fun GeneralButton(onClick: () -> Unit, width: Int, content: @Composable () -> Unit) {
    Button(
        onClick = { onClick() }, Modifier.width(width.dp),
        colors = ButtonColors(
            containerColor = DarkRegisterButton,
            contentColor = DarkText,
            disabledContainerColor = DarkRegisterButton,
            disabledContentColor = DarkText
        )
    ) { content() }
}