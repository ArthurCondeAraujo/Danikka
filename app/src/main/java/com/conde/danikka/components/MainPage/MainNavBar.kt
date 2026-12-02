package com.conde.danikka.components.MainPage

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import com.conde.danikka.components.General.GeneralIcon
import com.conde.danikka.R
import com.conde.danikka.ui.theme.DarkText

@Composable

fun MainNavBar () {
    NavigationBar() {
        NavigationBarItem(
            icon = {GeneralIcon(R.drawable.bg_wave, 45, DarkText)},
            selected = false,
            onClick = {}

        )
    }
}