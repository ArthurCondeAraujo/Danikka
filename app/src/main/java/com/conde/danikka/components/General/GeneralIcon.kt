package com.conde.danikka.components.General

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun GeneralIcon (drawableRes: Int, size: Int, tintColor: Color) {
    Icon(
        painter = painterResource(id = drawableRes),
        contentDescription = (null),
        modifier = Modifier.size(size.dp),
        tint = tintColor
    )
}