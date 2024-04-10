package com.technician.parrywareapp.models.apiResponse

import com.technician.parrywareapp.models.CallGroup

data class GetAllocatedAndRevisitCallsApiResponse(
    val Status: Int ,
    val Calls: List<CallGroup>
)