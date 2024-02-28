package com.example.parrywareapp.ui.components

import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

@SuppressLint("SimpleDateFormat")
fun convertToFormattedDate(originalDate: String): String {
    if (originalDate.isEmpty()) {
        return ""
    }
    val inputFormat = SimpleDateFormat("M/d/yyyy hh:mm:ss a")
    val outputFormat = SimpleDateFormat("dd/MM/yyyy")

    val date: Date = inputFormat.parse(originalDate) as Date
    return outputFormat.format(date)
}

fun convertDateToMMDDYYYY(originalDate: String): String {
    if (originalDate.isEmpty()) {
        return ""
    }
    val inputFormat = SimpleDateFormat("dd/MM/yyyy")
    val outputFormat = SimpleDateFormat("MM/dd/yyyy")

    val date: Date = inputFormat.parse(originalDate) as Date
    return outputFormat.format(date)
}
@SuppressLint("SimpleDateFormat")
fun calendarDateFormatter(originalDate: String):String {
    if (originalDate.isEmpty()) {
        return ""
    }
    val inputFormat = SimpleDateFormat("yyyy-MM-dd")
    val outputFormat = SimpleDateFormat("dd-MMM-yyyy")

    val date: Date = inputFormat.parse(originalDate) as Date
    return outputFormat.format(date)
}
@SuppressLint("SimpleDateFormat")
fun calendarDateToApiDateFormat(originalDate: String):String{
    if (originalDate.isEmpty()) {
        return ""
    }
    val inputFormat = SimpleDateFormat("yyyy-MM-dd")
    val outputFormat = SimpleDateFormat("MM/dd/yyyy")

    val date: Date = inputFormat.parse(originalDate) as Date
    return outputFormat.format(date)
}