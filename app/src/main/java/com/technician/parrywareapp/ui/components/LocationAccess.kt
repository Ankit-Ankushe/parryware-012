package com.technician.parrywareapp.ui.components

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.LocationManager
import android.os.Looper
import android.provider.Settings
import androidx.compose.runtime.*
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.technician.parrywareapp.ui.viewModel.CustomViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback


fun GetLocation(
    fusedLocationClient: FusedLocationProviderClient,
    customViewModel: CustomViewModel,
    context: Context,
    locationCallback: LocationCallback,
    callback: (Boolean) -> Unit
) {

    // Check if location permissions are granted
    val locationPermissionGranted = ContextCompat.checkSelfPermission(
        context,
        Manifest.permission.ACCESS_FINE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED

    // Request location permissions if not already granted
    if (!locationPermissionGranted) {
        ActivityCompat.requestPermissions(
            context as Activity,
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
            REQUEST_LOCATION_PERMISSIONS
        )
//        submitClicked.value = false
        callback(false)
    } else {
        // check user location service is on or not
        val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val isLocationEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)

        if (!isLocationEnabled) {
//            submitClicked.value = false
            // Prompt the user to enable location services
            val settingsIntent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
            context.startActivity(settingsIntent)
        }else{
            // Get the user's location
            fusedLocationClient.requestLocationUpdates(com.google.android.gms.location.LocationRequest(), locationCallback, Looper.getMainLooper())
            callback(true)
        }

    }
    callback(false)
}

private const val REQUEST_LOCATION_PERMISSIONS = 1