package com.conde.danikka.components.MainPage

import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.conde.danikka.ui.theme.DecorativeIcons

@Composable

fun SeeAllText(onClick: () -> Unit) {
    Text(text = " Ver todos ->", Modifier.clickable { onClick() }, color = DecorativeIcons, fontWeight = FontWeight.Bold)
}