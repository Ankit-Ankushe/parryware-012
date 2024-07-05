package com.tech.parrywareapp.ui.components

import android.content.Context
import android.location.Geocoder
import java.util.*

fun getPincodeFromLatLong(lat: Double, long: Double,context: Context): String {
  val geocoder = Geocoder(context, Locale.getDefault())
  var pincode = ""
  try {
    val addresses = geocoder.getFromLocation(lat, long, 1)
    if (addresses != null) {
      if (addresses.isNotEmpty()) {
        pincode = addresses[0].postalCode ?: ""
      } else {
//        pincode = "Address not found"
        pincode = ""
      }
    }
  } catch (e: Exception) {
//    pincode = "Error: ${e.message}"
    pincode = ""
  }
  return pincode
}