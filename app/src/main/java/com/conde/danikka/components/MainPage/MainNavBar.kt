package com.conde.danikka.components.MainPage

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.conde.danikka.components.General.GeneralIcon
import com.conde.danikka.constants.BottomNavList
import com.conde.danikka.ui.theme.DarkBackground
import com.conde.danikka.ui.theme.DarkInputBorder
import com.conde.danikka.ui.theme.DarkText
import com.conde.danikka.ui.theme.DecorativeIcons

@Composable

fun MainNavBar (navController: NavHostController) {
    Column() {
        HorizontalDivider(thickness = 4.dp, color = DarkInputBorder)
        NavigationBar(
            containerColor = DarkBackground,
        ) {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route
            BottomNavList.BottomNavItems.forEach { navItem ->
                NavigationBarItem(
                    selected = currentRoute == navItem.route,
                    onClick = {
                        navController.navigate(navItem.route)
                    },
                    icon = {
                        GeneralIcon(navItem.icon, navItem.size, navItem.tint)
                    },

                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = DecorativeIcons,
                        unselectedIconColor = DarkText,
                        indicatorColor = Color.Transparent
                    )
                )
            }

        }
    }
}