package com.technician.parrywareapp.ui.screens

import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.technician.parrywareapp.navigation.Navigation
import com.technician.parrywareapp.ui.components.GetLocation
import com.technician.parrywareapp.ui.viewModel.CustomViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun  AppScreen(
  context: Context,
  customViewModel: CustomViewModel = viewModel(),
  fusedLocationClient: FusedLocationProviderClient,
  locationCallback: LocationCallback
){
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    Log.d("CurrentRouteInAppScreen","$currentRoute")


    // Location access
    GetLocation(fusedLocationClient = fusedLocationClient, customViewModel = customViewModel,context,locationCallback){
      it
    }
    Navigation(navController, currentRoute, context, customViewModel,fusedLocationClient,locationCallback)

  }

