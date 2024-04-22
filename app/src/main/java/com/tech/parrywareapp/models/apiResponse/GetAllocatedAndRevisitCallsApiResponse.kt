package com.tech.parrywareapp.models.apiResponse

import com.tech.parrywareapp.models.CallGroup

data class GetAllocatedAndRevisitCallsApiResponse(
    val Status: Int ,
    val Calls: List<CallGroup>
)