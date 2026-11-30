package com.conde.danikka.components.General

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.conde.danikka.ui.theme.DarkBackground

@Composable
fun GeneralDivider () {
    HorizontalDivider (
        modifier = Modifier.fillMaxWidth(),
        thickness = 3.dp,
        color = DarkBackground
    )
}