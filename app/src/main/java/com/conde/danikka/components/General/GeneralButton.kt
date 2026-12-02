package com.conde.danikka.components.General

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GeneralButton(onClick: () -> Unit, width: Int, height: Int, content: @Composable () -> Unit, colors: ButtonColors) {
    Button(
        onClick = { onClick() }, Modifier.width(width.dp).height(height.dp),
        colors = colors
    ) { content() }
}