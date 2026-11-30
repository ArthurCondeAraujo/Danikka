package com.conde.danikka.components.General

import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.conde.danikka.ui.theme.DarkBackground

@Composable
fun GeneralDivider () {
    HorizontalDivider (
        modifier = Modifier.absolutePadding(0.dp, 300.dp, 0.dp, 15.dp),
        thickness = 3.dp,
        color = DarkBackground
    )
}