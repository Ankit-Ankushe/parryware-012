package com.example.parrywareapp.models.apiResponse

import com.example.parrywareapp.models.CallGroup

data class GetAllocatedAndRevisitCallsApiResponse(
    val Status: Int ,
    val Calls: List<CallGroup>
)