package com.conde.danikka.components.General

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.CardColors
import androidx.compose.material3.OutlinedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun GeneralCard(colors: CardColors, borderWidth: Int, borderColor: Color, content: @Composable () -> Unit) {
    OutlinedCard(
    colors = colors,
    border = BorderStroke(borderWidth.dp, borderColor),
    content = {content()}
    )
}