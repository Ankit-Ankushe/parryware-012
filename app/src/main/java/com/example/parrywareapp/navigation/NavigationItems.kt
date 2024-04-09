package com.example.parrywareapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.core.content.ContentProviderCompat.requireContext
import com.example.parrywareapp.R


sealed class NavigationItem(val route: String, val label:  Int, val icons: ImageVector)
sealed class ParrywareTechnicianNavItems(val route: String, val label: String, val icons: ImageVector) {
    object Profile : NavigationItem("profile",R.string.profile,Icons.Default.Person)
    object History : NavigationItem("history", R.string.history, Icons.Default.History)
    object ServiceDetails: NavigationItem("serviceDetails", R.string.service_details, Icons.Default.Details)
    object Dashboard : NavigationItem("dashboard", R.string.dashboard, Icons.Default.Dashboard)
    object Help: NavigationItem("help",R.string.help,Icons.Default.Info)
    object Notification: NavigationItem("notification",R.string.notification,Icons.Default.Notifications)

}
sealed class ParrywareTechnicianRouteItems(val route: String, val label: String, val icons: ImageVector){
    object Login : NavigationItem("login",R.string.login,Icons.Default.DateRange)
    object Otp : NavigationItem("otp",R.string.otp,Icons.Default.DateRange)
    object ServiceCallForm1 : NavigationItem("serviceCallForm1",R.string.service_call,Icons.Default.DateRange)
    object ServiceCallForm2 : NavigationItem("serviceCallForm2",R.string.service_call,Icons.Default.DateRange)
    object RescheduleCall : NavigationItem("rescheduleCall",R.string.reschedule_appointment,Icons.Default.DateRange)
    object CallHistory : NavigationItem("complaintHistory",R.string.customer_complaint_history,Icons.Default.DateRange)
    object CancelCall : NavigationItem("cancelCall",R.string.cancel_call,Icons.Default.DateRange)
}