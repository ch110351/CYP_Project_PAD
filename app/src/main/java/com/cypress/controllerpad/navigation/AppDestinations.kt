package com.cypress.controllerpad.navigation

sealed class AppDestination(val route: String) {
    data object Splash : AppDestination("splash")
    data object Home : AppDestination("home")
    data object Password : AppDestination("password?target={target}") {
        fun create(target: String) = "password?target=$target"
    }
    data object Settings : AppDestination("settings")
    data object Network : AppDestination("network")
    data object DateTime : AppDestination("date_time")
    data object Theme : AppDestination("theme")
    data object Language : AppDestination("language")
    data object DeviceInfo : AppDestination("device_info")
    data object Admin : AppDestination("admin")
    data object SetupWizard : AppDestination("setup")
    data object Standby : AppDestination("standby")
    data object ButtonEditor : AppDestination("button_editor")
}
