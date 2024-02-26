package com.example.parrywareapp.models

data class ServiceCallWorkDetails(
  val productChange: String = "",
  val defectCode: String = "",
  val repairCode: String = "",
  val visitStatus: String = "",
  val remarks: String = "",
  val travelledKm: String = ""
)
