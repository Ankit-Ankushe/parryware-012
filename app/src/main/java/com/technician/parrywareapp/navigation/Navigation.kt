package com.technician.parrywareapp.navigation

import Help
import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color.rgb
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.technician.parrywareapp.R
import com.technician.parrywareapp.readFromCache
import com.technician.parrywareapp.ui.screens.*
import com.technician.parrywareapp.ui.theme.Blue100
import com.technician.parrywareapp.ui.viewModel.CustomViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import kotlinx.coroutines.launch


@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("UnusedMaterialScaffoldPaddingParameter", "UnrememberedMutableState")
@Composable
fun Navigation(
  navController: NavHostController,
  currentRoute: String?,
  context: Context,
  customViewModel: CustomViewModel,
  fusedLocationClient: FusedLocationProviderClient,
  locationCallback: LocationCallback
) {
  DisposableEffect(currentRoute) {
    if (currentRoute == "login") {
      navController.navigate(ParrywareTechnicianRouteItems.Login.route) {
        popUpTo(navController.graph.startDestinationId)
        launchSingleTop = true
      }
    }
    onDispose { }
  }
  var loggedIn by remember { mutableStateOf(false) }
  if(readFromCache(context,"mobNo.txt") !== "file not exist" &&
    readFromCache(context, "mobNo.txt").isNotEmpty()){
    loggedIn = true
    customViewModel.setMobileNo(readFromCache(context,"mobNo.txt").toLong())
  }


  val scaffoldState = rememberScaffoldState()
  val scope = rememberCoroutineScope()
  val appState by customViewModel._stateFlow.collectAsState()

  var appTitle by remember { mutableStateOf("") }

  val items = listOf(
    ParrywareTechnicianNavItems.Profile,
    ParrywareTechnicianNavItems.History,
    ParrywareTechnicianNavItems.Dashboard,
    ParrywareTechnicianNavItems.Help,
    ParrywareTechnicianNavItems.Notification
  )
  var navigationIcon = "Menu"


  Scaffold(
    scaffoldState = scaffoldState,
    topBar = {
      Log.d("CurrentRouteToSetAppTile", "$currentRoute")

      if (currentRoute == "profile") {
        appTitle = "Profile"
      } else if (currentRoute == "login") {
        appTitle = "Login"
      }else if (currentRoute == "dashboard") {
        appTitle = "Dashboard"
      }else if (currentRoute == "help") {
        appTitle = "Help"
      }else if (currentRoute == "notification") {
        appTitle = "Notification"
      }else if (currentRoute == "serviceCallForm1") {
        appTitle = "Service Call"
        navigationIcon = "Back"
      }else if (currentRoute == "serviceCallForm2") {
        appTitle = "Service Call"
        navigationIcon = "Back"
      }else if(currentRoute == "serviceDetails"){
        appTitle = "Service Details"
        navigationIcon = "Back"
      }else if(currentRoute == "history"){
        appTitle = "History"
      }else if(currentRoute == "rescheduleCall"){
        appTitle = "Reschedule Appointment"
        navigationIcon = "Back"
      }else if(currentRoute == "complaintHistory"){
        appTitle = "Customer Complaint History"
        navigationIcon = "Back"
      }else if(currentRoute == "cancelCall"){
        appTitle = "Cancel Call"
        navigationIcon = "Back"
      }
      AppBar(
        navController = navController,
        navigationIcon = navigationIcon,
        onNavigationIconClick = {
          scope.launch {
            scaffoldState.drawerState.open()
          }
        },
        appTitle
      )
    },
    drawerGesturesEnabled = scaffoldState.drawerState.isOpen,
    drawerContent = {
      DrawerHeader()
      DrawerBody(
        items = listOf(
          DrawerItem(
            id = "dashboard",
            title = R.string.dashboard,
            icon = Icons.Default.Dashboard,
            route = "dashboard"
          ),
          DrawerItem(
            id = "profile",
            title = R.string.profile,
            icon = Icons.Default.Person,
            route = "profile"
          ),
          DrawerItem(
            id = "history",
            title = R.string.history,
            icon = Icons.Default.History,
            route = "history"
          ),
        ),
        onItemClick = {
            navController.navigate(it.route) {
              popUpTo(navController.graph.startDestinationId)
              launchSingleTop = true
          }
          scope.launch {
            scaffoldState.drawerState.close()
          }
          appTitle = it.title.toString()
        },
        context,
        navController,
        scaffoldState,
        scope
      )
    },
    bottomBar = {
      Log.d("current route", "$currentRoute")
      if (currentRoute == "profile" || currentRoute == "history" || currentRoute == "dashboard" || currentRoute == "help" || currentRoute == "notification") {
        BottomNavigation(
          backgroundColor = Color(rgb(22, 36, 48)),
          modifier = Modifier
            .height(70.dp)
//            .padding(top = 4.dp)
        ) {
          val navBarItems: List<NavigationItem> = items

          navBarItems.forEach {
            BottomNavigationItem(selected = currentRoute == it.route,
              modifier = Modifier
                .weight(if (currentRoute == "notification") 1f else 0.7f)
                .background(
                  if (currentRoute == it.route) Color(
                    rgb(
                      33,
                      53,
                      71
                    )
                  ) else Color.Transparent
                )
              ,
              icon = {
                Column(
                  horizontalAlignment = Alignment.CenterHorizontally
                ) {
                  Icon(
                    imageVector = it.icons, contentDescription = null,
                    tint = if (currentRoute == it.route) Color.White else Color(rgb(139,146,152)),
                    modifier = Modifier
                      .background(
                        if (currentRoute == it.route) Blue100 else Color.Transparent,
                        RoundedCornerShape(10.dp)
                      )
                      .padding(4.dp)
                  )
                  Text(
                    text = stringResource(id = it.label),
                    fontSize = 12.sp,
                    fontWeight = if(currentRoute == it.route) FontWeight.Bold else FontWeight.Normal,
                    color = if (currentRoute == it.route) Color.White else Color(rgb(139,146,152)),
                    maxLines = 1, // Set max lines to 1
                    overflow = TextOverflow.Ellipsis, // Add ellipsis for long texts
                    modifier = Modifier.padding(top = 10.dp)
                  )
                }
              },
              onClick = {
                navController.navigate(it.route) {
                  popUpTo(navController.graph.startDestinationId)
                  launchSingleTop = true
                }
                appTitle = it.label.toString()
              }
            )
          }
        }
      } else {
        Column(Modifier.height(0.dp)) {

        }
      }
    }) {
    NavigationController(navController = navController, context, customViewModel,loggedIn,fusedLocationClient,locationCallback)
  }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NavigationController(
  navController: NavHostController,
  context: Context,
  customViewModel: CustomViewModel,
  loggedIn: Boolean,
  fusedLocationClient: FusedLocationProviderClient,
  locationCallback: LocationCallback
) {

  NavHost(
    navController = navController,
    startDestination =if (loggedIn) {
      ParrywareTechnicianNavItems.Dashboard.route
    } else {
      ParrywareTechnicianRouteItems.Login.route
    }
  ) {

    composable(ParrywareTechnicianNavItems.Profile.route) {
      Profile(customViewModel, navController)
    }
    composable(ParrywareTechnicianNavItems.History.route) {
      History(customViewModel, navController)
    }
    composable(ParrywareTechnicianNavItems.Dashboard.route) {
      Dashboard(customViewModel, navController,context,fusedLocationClient,locationCallback)
    }
    composable(ParrywareTechnicianNavItems.Help.route) {
      Help(customViewModel = customViewModel, navController = navController)
    }
    composable(ParrywareTechnicianNavItems.Notification.route) {
      Notification(customViewModel, navController)
    }
    composable(ParrywareTechnicianRouteItems.Login.route) {
      Login(customViewModel, navController,context)
    }
    composable(ParrywareTechnicianRouteItems.Otp.route) {
      Otp(customViewModel, navController,context)
    }
    composable(ParrywareTechnicianRouteItems.ServiceCallForm1.route) {
      ServiceCallForm1(customViewModel, navController,context,fusedLocationClient,locationCallback)
    }
    composable(ParrywareTechnicianRouteItems.ServiceCallForm2.route) {
      ServiceCallForm2(customViewModel, navController,context,fusedLocationClient,locationCallback)
    }
    composable(ParrywareTechnicianNavItems.ServiceDetails.route){
      ServiceDetails(customViewModel, navController,context)
    }
    composable(ParrywareTechnicianRouteItems.RescheduleCall.route){
      RescheduleCall(customViewModel,navController,context)
    }
    composable(ParrywareTechnicianRouteItems.CallHistory.route){
      CustomerComplaintHistory(customViewModel,navController,context)
    }
    composable(ParrywareTechnicianRouteItems.CancelCall.route){
      CancelCall(customViewModel,navController,context)
    }
  }
}
