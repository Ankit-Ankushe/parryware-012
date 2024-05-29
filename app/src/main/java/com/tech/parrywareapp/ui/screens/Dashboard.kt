package com.tech.parrywareapp.ui.screens

import TabViewModel
import TabbedScreen
import android.Manifest
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.tech.parrywareapp.readFromCache
import com.tech.parrywareapp.ui.components.GetLocation
import com.tech.parrywareapp.ui.viewModel.CustomViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun Dashboard(
  customViewModel: CustomViewModel,
  navController: NavHostController,
  context: Context,
  fusedLocationClient: FusedLocationProviderClient,
  locationCallback: LocationCallback
) {
  val tabViewModel = viewModel<TabViewModel>() // Creating TabViewModel instance
  val language = readFromCache(context, "lang.txt")


  val appState by customViewModel._stateFlow.collectAsState()

  val externalStoragePermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestMultiplePermissions(),
    onResult = { isGranted -> Log.d("permission Granted", isGranted.toString()) }
  )
  val cameraPermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestPermission(),
    onResult = { isGranted -> Log.d("permission Granted", isGranted.toString()) }
  )
  // LaunchedEffect to perform initialization tasks
  LaunchedEffect(Unit) {
    cameraPermissionLauncher.launch( Manifest.permission.CAMERA)
    externalStoragePermissionLauncher.launch(arrayOf(Manifest.permission.READ_MEDIA_IMAGES,Manifest.permission.READ_MEDIA_VIDEO,Manifest.permission.READ_EXTERNAL_STORAGE,Manifest.permission.ACCESS_COARSE_LOCATION,Manifest.permission.ACCESS_FINE_LOCATION))
    GetLocation(fusedLocationClient = fusedLocationClient, customViewModel = customViewModel,context,locationCallback){
      it
    }
   customViewModel.onImageSelected("Dashboard", listOf())
    customViewModel.onImageSelected("Dashboard", listOf())
    customViewModel.onVideoSelected(listOf())
    customViewModel.onServiceCallVisitDetailsEdit("", "", "", "","")
    customViewModel.onServiceCallWorkDetailsEdit("", "", "", "", "","")
  }

  // LaunchedEffect to fetch profile details and allocated/revisit calls if necessary
  LaunchedEffect(Unit) {
    customViewModel.getProfileDetails(appState.mobileNo,language)
    if (appState.allocatedCalls.isEmpty() || appState.revisitCalls.isEmpty()) {
      customViewModel.getPlumberId(appState.mobileNo,language) { plumberId ->
        if (plumberId != 0) {
          customViewModel.getAllocatedAndRevisitCalls(plumberId,language) {}
        }
      }
    }
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(Color.White),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      TabbedScreen(customViewModel, navController, context, tabViewModel) // Pass TabViewModel to TabbedScreen
    }
  }
}