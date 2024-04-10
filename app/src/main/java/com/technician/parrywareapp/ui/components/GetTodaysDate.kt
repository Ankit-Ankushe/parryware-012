package com.technician.parrywareapp.ui.components

import java.text.SimpleDateFormat
import java.util.*

fun getTodaysDate(): String {
  val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
  val currentDate = Date()
  return dateFormat.format(currentDate)
}