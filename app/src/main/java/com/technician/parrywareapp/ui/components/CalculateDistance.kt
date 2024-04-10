package com.technician.parrywareapp.ui.components

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

fun calculateDistance(
    lat1: Double, lon1: Double, // Latitude and Longitude of first location
    lat2: Double, lon2: Double  // Latitude and Longitude of second location
  ): Double {
    val R = 6371 // Radius of the Earth in kilometers
    val latDistance = Math.toRadians(lat2 - lat1)
    val lonDistance = Math.toRadians(lon2 - lon1)
    val a = sin(latDistance / 2) * sin(latDistance / 2) + (cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2))
            * sin(lonDistance / 2) * sin(lonDistance / 2))
    val c = 2 * atan2(sqrt(a), sqrt(1 - a))
    return R * c * 1000 // convert to meters
  }
