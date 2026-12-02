package com.conde.danikka.components.General

import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun GeneralIconButton (iconId: Int, iconSize: Int, iconTint: Color, onPress: () -> Unit , buttonSize: Int) {
    IconButton(

        onClick = { onPress() },
        modifier = Modifier.size(buttonSize.dp)
    ) {
        GeneralIcon(iconId, iconSize, iconTint)
    }
}