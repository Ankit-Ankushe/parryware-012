package com.tech.parrywareapp.models

data class Call(
    val ComplaintNo: String = "",
    val CustomerName: String= "",
    val CustomerID: String ="",
    val cccid: String ="",
    val Mobile: String ="",
    val TelephoneNo: String="",
    val Area: String="",
    val Address: String="",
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
    val Customer_Restrict_Radius:String="",
    val Total: String="",
    val Products: List<Product> = listOf()
)
data class Product(
    val category: String,
    val pdtname: String,
    val price: String,
    val quantity: String
)
data class CallGroup(
    val RecentCalls: List<Call>,
    val OpenCalls: List<Call>
)

