package com.example.parrywareapp.models.apiResponse

import com.example.parrywareapp.models.Complaint

data class ApiResponse(
    val status: Int,
    val totalPFRCalls: Int,
    val totalWCCNCalls: Int,
    val totalClosedCalls: Int,
    val calls: List<Calls>
)

data class Calls(
    val pfrCalls: List<Any>,
    val wccnCalls: List<Any>,
    val closedCalls: List<Complaint>
)
