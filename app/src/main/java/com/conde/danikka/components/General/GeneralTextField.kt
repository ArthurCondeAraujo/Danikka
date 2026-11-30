package com.conde.danikka.components.General

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape

@Composable
fun GeneralTextField (state: TextFieldState, placeholder: String, shape: Shape, color: TextFieldColors) {
    OutlinedTextField(
        state = state,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(placeholder) },
        shape = shape,
        colors = color
    )
}