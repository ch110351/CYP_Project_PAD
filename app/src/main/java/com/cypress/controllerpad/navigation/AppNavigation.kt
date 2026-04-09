package com.cypress.controllerpad.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.cypress.controllerpad.data.repository.RepositoryProvider
import com.cypress.controllerpad.state.AppViewModel
import com.cypress.controllerpad.state.EditorViewModel
import com.cypress.controllerpad.state.HomeViewModel
import com.cypress.controllerpad.state.PasswordViewModel
import com.cypress.controllerpad.state.RepositoryViewModelFactory
import com.cypress.controllerpad.state.SettingsViewModel
import com.cypress.controllerpad.state.SetupViewModel
import com.cypress.controllerpad.ui.screens.editor.ButtonEditorScreen
import com.cypress.controllerpad.ui.screens.home.HomeScreen
import com.cypress.controllerpad.ui.screens.password.PasswordScreen
import com.cypress.controllerpad.ui.screens.settings.AdminScreen
import com.cypress.controllerpad.ui.screens.settings.DateTimeScreen
import com.cypress.controllerpad.ui.screens.settings.DeviceInfoScreen
import com.cypress.controllerpad.ui.screens.settings.LanguageScreen
import com.cypress.controllerpad.ui.screens.settings.NetworkScreen
import com.cypress.controllerpad.ui.screens.settings.SettingsScreen
import com.cypress.controllerpad.ui.screens.settings.ThemeScreen
import com.cypress.controllerpad.ui.screens.setup.SetupWizardScreen
import com.cypress.controllerpad.ui.screens.splash.SplashScreen
import com.cypress.controllerpad.ui.screens.standby.StandbyScreen

@Composable
fun ControllerPadApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val factory = RepositoryViewModelFactory(RepositoryProvider.demoRepository)
    val appViewModel: AppViewModel = viewModel(factory = factory)
    val settings by appViewModel.settings.collectAsState()
    val settingsViewModel: SettingsViewModel = viewModel(factory = factory)

    NavHost(
        navController = navController,
        startDestination = AppDestination.Splash.route,
        modifier = modifier
    ) {
        composable(AppDestination.Splash.route) {
            SplashScreen()
            LaunchedEffect(settings.isSetupComplete) {
                navController.navigate(
                    if (settings.isSetupComplete) AppDestination.Home.route else AppDestination.SetupWizard.route
                ) {
                    popUpTo(AppDestination.Splash.route) { inclusive = true }
                }
            }
        }
        composable(AppDestination.Home.route) {
            val homeViewModel: HomeViewModel = viewModel(factory = factory)
            HomeScreen(
                viewModel = homeViewModel,
                onOpenSettings = { navController.navigate(AppDestination.Password.create("settings")) },
                onOpenStandby = { navController.navigate(AppDestination.Standby.route) }
            )
        }
        composable(
            route = AppDestination.Password.route,
            arguments = listOf(navArgument("target") {
                type = NavType.StringType
                defaultValue = "home"
            })
        ) { backStackEntry ->
            val passwordViewModel: PasswordViewModel = viewModel(factory = factory)
            PasswordScreen(
                viewModel = passwordViewModel,
                target = backStackEntry.arguments?.getString("target") ?: "home",
                onSuccess = { target ->
                    navController.navigate(
                        when (target) {
                            "settings" -> AppDestination.Settings.route
                            else -> AppDestination.Home.route
                        }
                    ) {
                        popUpTo(AppDestination.Password.route) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(AppDestination.Settings.route) {
            SettingsScreen(
                viewModel = settingsViewModel,
                onBack = { navController.popBackStack() },
                onOpenNetwork = { navController.navigate(AppDestination.Network.route) },
                onOpenDateTime = { navController.navigate(AppDestination.DateTime.route) },
                onOpenTheme = { navController.navigate(AppDestination.Theme.route) },
                onOpenLanguage = { navController.navigate(AppDestination.Language.route) },
                onOpenAdmin = { navController.navigate(AppDestination.Admin.route) },
                onOpenDeviceInfo = { navController.navigate(AppDestination.DeviceInfo.route) },
                onOpenEditor = { navController.navigate(AppDestination.ButtonEditor.route) }
            )
        }
        composable(AppDestination.Network.route) {
            NetworkScreen(viewModel = settingsViewModel, onBack = { navController.popBackStack() })
        }
        composable(AppDestination.DateTime.route) {
            DateTimeScreen(viewModel = settingsViewModel, onBack = { navController.popBackStack() })
        }
        composable(AppDestination.Theme.route) {
            ThemeScreen(viewModel = settingsViewModel, onBack = { navController.popBackStack() })
        }
        composable(AppDestination.Language.route) {
            LanguageScreen(viewModel = settingsViewModel, onBack = { navController.popBackStack() })
        }
        composable(AppDestination.DeviceInfo.route) {
            DeviceInfoScreen(viewModel = settingsViewModel, onBack = { navController.popBackStack() })
        }
        composable(AppDestination.Admin.route) {
            AdminScreen(viewModel = settingsViewModel, onBack = { navController.popBackStack() })
        }
        composable(AppDestination.SetupWizard.route) {
            val setupViewModel: SetupViewModel = viewModel(factory = factory)
            SetupWizardScreen(
                viewModel = setupViewModel,
                onFinish = {
                    navController.navigate(AppDestination.Home.route) {
                        popUpTo(AppDestination.SetupWizard.route) { inclusive = true }
                    }
                }
            )
        }
        composable(AppDestination.Standby.route) {
            StandbyScreen(
                locked = settings.isLocked,
                use24HourTime = settings.use24HourTime,
                onWake = {
                    navController.navigate(
                        if (settings.isLocked) AppDestination.Password.create("home") else AppDestination.Home.route
                    )
                }
            )
        }
        composable(AppDestination.ButtonEditor.route) {
            val editorViewModel: EditorViewModel = viewModel(factory = factory)
            ButtonEditorScreen(viewModel = editorViewModel, onBack = { navController.popBackStack() })
        }
    }
}
