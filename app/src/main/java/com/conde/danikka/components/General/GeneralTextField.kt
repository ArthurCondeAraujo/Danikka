package com.conde.danikka.components.General

import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Composable
fun GeneralTextField (state: TextFieldState,width: Int, placeholder: String, shape: Shape, color: TextFieldColors) {
    OutlinedTextField(
        state = state,
        modifier = Modifier.width(width.dp),
        placeholder = { Text(placeholder) },
        shape = shape,
        colors = color
    )
}