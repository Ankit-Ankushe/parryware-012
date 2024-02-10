package com.example.parrywareapp.models.apiResponse

import com.example.parrywareapp.models.Complaint

data class ClosedCallsApiResponse(
    val Status: Int,
    val TotalPFRCalls: Int,
    val TotalWCCNCalls: Int,
    val TotalClosedCalls: Int,
    val Calls: List<Calls>
)

data class Calls(
    val PFRCalls: List<Complaint>,
    val WCCNCalls: List<Complaint>,
    val ClosedCalls: List<Complaint>
)
