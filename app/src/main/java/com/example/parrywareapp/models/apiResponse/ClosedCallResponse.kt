package com.example.parrywareapp.models.apiResponse

import com.example.parrywareapp.models.Complaint

data class ClosedCallsApiResponse(
    val Status: Int,
    val totalPFRCalls: Int,
    val totalWCCNCalls: Int,
    val totalClosedCalls: Int,
    val calls: List<Calls>
)

data class Calls(
    val PFRCalls: List<Complaint>,
    val WCCNCalls: List<Complaint>,
    val ClosedCalls: List<Complaint>
)
