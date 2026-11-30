package com.conde.danikka.components.General

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable

@Composable
fun GeneralTextField (state: TextFieldState) {
    OutlinedTextField(
        state = state
    )
}