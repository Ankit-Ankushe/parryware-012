package com.example.parrywareapp.models

data class ServiceCallWorkDetails(
  val productChange : String ="",
  val defectCode : Int = 0,
  val repairCode : Int = 0,
  val visitStatus:String ="",
  val remarks : String = ""
)
