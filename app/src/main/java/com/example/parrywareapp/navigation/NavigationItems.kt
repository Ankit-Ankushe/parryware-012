package com.example.parrywareapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class NavigationItem(val route: String, val label: String, val icons: ImageVector)
sealed class ParrywareTechnicianNavItems(val route: String, val label: String, val icons: ImageVector) {
    object Profile : NavigationItem("profile","Profile",Icons.Default.Person)
    object History : NavigationItem("history", "History", Icons.Default.List)
    object Dashboard : NavigationItem("dashboard", "Dashboard", Icons.Default.Home)
    object Help: NavigationItem("help","Help",Icons.Default.Info)
    object Notification: NavigationItem("notification","Notification",Icons.Default.Notifications)

}
sealed class ParrywareTechnicianRouteItems(val route: String, val label: String, val icons: ImageVector){
    object Login : NavigationItem("login","Login",Icons.Default.DateRange)
    object Otp : NavigationItem("otp","Otp",Icons.Default.DateRange)
}