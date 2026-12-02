package com.conde.danikka.models

import androidx.compose.ui.graphics.Color


data class BottomNavItem (
    val label: String,
    val icon: Int,
    val route: String,
    val size: Int,
    val tint: Color
)