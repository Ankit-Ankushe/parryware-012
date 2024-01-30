package com.example.parrywareapp.navigation

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color.rgb
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.parrywareapp.readFromCache
import com.example.parrywareapp.ui.screens.*
import com.example.parrywareapp.ui.theme.Blue100
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("UnusedMaterialScaffoldPaddingParameter", "UnrememberedMutableState")
@Composable
fun Navigation(
    navController: NavHostController,
    currentRoute: String?,
    context: Context,
    customViewModel: CustomViewModel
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
    var languageSelect by remember { mutableStateOf(false) }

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
            }else if (currentRoute == "serviceCallForm1") {
                appTitle = "Service Call"
                navigationIcon = "Back"
            }else if (currentRoute == "serviceCallForm2") {
                appTitle = "Service Call"
                navigationIcon = "Back"
            }else if(currentRoute == "serviceDetails/{itemId}"){
                appTitle = "Service Details"
                navigationIcon = "BackArrow"
            }else if(currentRoute == "history"){
                appTitle = "History"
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
                        title = "Dashboard",
                        icon = Icons.Default.Home,
                        route = "dashboard"
                    ),
                    DrawerItem(
                        id = "profile",
                        title = "Profile",
                        icon = Icons.Default.Person,
                        route = "profile"
                    ),
                    DrawerItem(
                        id = "history",
                        title = "History",
                        icon = Icons.Default.List,
                        route = "history"
                    ),
                    DrawerItem(
                        id = "logout",
                        title = "Logout",
                        icon = Icons.Default.Warning,
                        route = "login"
                    ),
                ),
                onItemClick = {
                    if(it.route == "language"){
                        languageSelect = true
                    }
                    else{
                        navController.navigate(it.route) {
                            popUpTo(navController.graph.startDestinationId)
                            launchSingleTop = true
                        }
                        scope.launch {
                            scaffoldState.drawerState.close()
                        }
                        appTitle = it.title
                    }
                },
                context
            )
        },
        bottomBar = {
            Log.d("current route", "$currentRoute")
            if (currentRoute == "profile" || currentRoute == "history" || currentRoute == "dashboard" || currentRoute == "help" || currentRoute == "notification") {
                BottomNavigation(
                    backgroundColor = Color(rgb(22, 36, 48)),
                    modifier = Modifier
                        .height(70.dp)
                        .padding(top = 4.dp)
                ) {
                    val navBarItems: List<NavigationItem> = items

                    navBarItems.forEach {
                        BottomNavigationItem(selected = currentRoute == it.route,
                            modifier = Modifier.background(if(currentRoute == it.route) Color(rgb(33,53,71)) else Color.Transparent),
                            label = {
                                    Text(
                                        text = it.label,
                                        color = if (currentRoute == it.route) Color.White else Color(rgb(139,146,152)),
                                        maxLines = 1, // Set max lines to 1
                                        overflow = TextOverflow.Ellipsis, // Add ellipsis for long texts
                                        modifier = Modifier.padding(top = 10.dp)
                                    )
                            },
                            icon = {
                                Icon(
                                    imageVector = it.icons, contentDescription = null,
                                    tint = if (currentRoute == it.route) Color.White else Color(rgb(139,146,152)),
                                    modifier = Modifier
                                        .padding(bottom = 5.dp)
                                        .background(
                                            if (currentRoute == it.route) Blue100 else Color.Transparent,
                                            RoundedCornerShape(10.dp)
                                        )
                                        .padding(4.dp)
                                )
                            },
                            onClick = {
                                navController.navigate(it.route) {
                                    popUpTo(navController.graph.startDestinationId)
                                    launchSingleTop = true
                                }
                                appTitle = it.label
                            }
                        )
                    }
                }
            } else {
                Column(Modifier.height(0.dp)) {

                }
            }
        }) {
        NavigationController(navController = navController, context, customViewModel,loggedIn)
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NavigationController(
    navController: NavHostController,
    context: Context,
    customViewModel: CustomViewModel,
    loggedIn: Boolean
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
            Dashboard(customViewModel, navController)
        }
        composable(ParrywareTechnicianNavItems.Help.route) {
            Help(customViewModel, navController)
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
            ServiceCallForm1(customViewModel, navController)
        }
        composable(ParrywareTechnicianRouteItems.ServiceCallForm2.route) {
            ServiceCallForm2(customViewModel, navController)
        }

        composable(
            ParrywareTechnicianNavItems.ServiceDetails.route,
            arguments = listOf(navArgument("itemId") { type = NavType.StringType })
        ){
            val itemId = it.arguments?.getString("itemId")
            ServiceDetails(customViewModel, navController,itemId = itemId)
        }
    }
}
