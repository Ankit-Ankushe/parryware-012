package com.example.parrywareapp.models

data class Call(
    val ComplaintNo: String = "",
    val CustomerName: String= "",
    val CustomerID: String ="",
    val cccid: String ="",
    val Mobile: String ="",
    val TelephoneNo: String="",
    val Area: String="",
    val BrandType: String="",
    val Pincode: String="",
    val ComplaintDate: String="",
    val Status: String="",
    val MemberName: String="",
    val ComplaintID: String="",
    val appointmentdate: String="",
    val appointmentslot: String="",
    val pwplus: String="",
    val ComplaintNature: String="",
    val Customer_Location_Flag:String = "",
    val Customer_Latitude:String = "",
    val Customer_Longitude:String = "",
    val Total: String=""
)
data class CallGroup(
    val RecentCalls: List<Call>,
    val OpenCalls: List<Call>
)

