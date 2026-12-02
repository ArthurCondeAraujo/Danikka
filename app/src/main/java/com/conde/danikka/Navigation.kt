package com.conde.danikka

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.conde.danikka.models.SampleViewModel

@Composable
fun NavigationSetup () {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "auth") {
        navigation(
            startDestination = "login",
            route = "auth"
        ) {
            composable ("login") {
                val viewModel = it.sharedViewModel<SampleViewModel>(navController)
                LoginPage(
                    viewModel = viewModel,
                    onNavRegister = {
                        navController.navigate("register")
                    },
                    onLogin = {
                        navController.navigate("main") {
                        popUpTo("auth") {inclusive = true}
                        }

                    },
                    onRecover = {
                        navController.navigate("forgot_password")
                    }
                )

            }
            composable ("register") {
                val viewModel = it.sharedViewModel<SampleViewModel>(navController)
                RegisterPage(
                    viewModel = viewModel,
                    onRegister = {
                        navController.navigate("main") {
                            popUpTo("auth") {inclusive = true}
                        }
                    },
                    onNavEula = {
                        navController.navigate("eula")
                    },
                    onNavLogin = {
                        navController.navigate("login")
                    }
                )
            }
            composable ("forgot_password") {
                val viewModel = it.sharedViewModel<SampleViewModel>(navController)
                RecoveryPage(
                    onSendCode = {
                        navController.navigate("recovery_code")
                    },
                    onReturn = {
                        navController.navigate("login")
                    }
                )
            }
            composable ("recovery_code") {
                val viewModel = it.sharedViewModel<SampleViewModel>(navController)
                RecoverPassword(
                    onRecover = {
                        navController.navigate("main")
                    },
                    onReturn = {
                        navController.navigate("login")
                    }
                )
            }
            composable ("eula") {
                val viewModel = it.sharedViewModel<SampleViewModel>(navController)
                EulaPage(
                    onReturn = {
                        navController.navigate("register")
                    }
                )
            }
        }
        navigation(
            startDestination = "main_screen",
            route = "main"
        ) {
            composable ("main_screen") {
                val viewModel = it.sharedViewModel<SampleViewModel>(navController)
                MainPage(
                    onLogout = {
                        navController.navigate("auth")
                    },
                    NavHostController = navController
                )
            }
            composable ("chat") {
                val viewModel = it.sharedViewModel<SampleViewModel>(navController)
                ChatPage(
                    NavHostController = navController
                )
            }
        }
    }
}

@Composable
inline fun <reified T : ViewModel> NavBackStackEntry.sharedViewModel(navController: NavController): T {
    val navGraphRoute = destination.parent?.route ?: return viewModel()
    val  parentEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return viewModel(parentEntry)
}