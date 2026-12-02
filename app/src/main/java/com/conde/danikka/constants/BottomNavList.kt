package com.conde.danikka.constants

import com.conde.danikka.R
import com.conde.danikka.models.BottomNavItem
import com.conde.danikka.ui.theme.DarkText
import com.conde.danikka.ui.theme.DecorativeIcons

object BottomNavList {
    val BottomNavItems = listOf(
        BottomNavItem(
            label = "Home",
            icon =  R.drawable.home_icon,
            route = "main_screen",
            size = 20,
            tint = DarkText
        ),
        BottomNavItem(
            label = "Explorer",
            icon =  R.drawable.compass_icon,
            route = "main_screen",
            size = 20,
            tint = DarkText
        ),
        BottomNavItem(
            label = "Publish",
            icon =  R.drawable.add_icon,
            route = "main_screen",
            size = 50,
            tint = DecorativeIcons
        ),
        BottomNavItem(
            label = "Chat",
            icon =  R.drawable.chat_bubble,
            route = "chat",
            size = 20,
            tint = DarkText
        ),
        BottomNavItem(
            label = "Profile",
            icon =  R.drawable.profile_icon,
            route = "main_screen",
            size = 20,
            tint = DarkText
        ),
    )
}