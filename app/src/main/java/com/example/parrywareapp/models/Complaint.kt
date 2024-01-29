package com.example.parrywareapp.models

data class Complaint (
    val Id:Int,
    val ComplaintNo: String,
    val CustomerName: String,
    val PhoneNumber: String,
    val Area: String,
    val CccName: String,
    val Status: String,
    val ComplaintDate: String,
    val CompletedDate: String
)