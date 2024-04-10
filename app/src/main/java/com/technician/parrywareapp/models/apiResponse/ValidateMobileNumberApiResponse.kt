package com.technician.parrywareapp.models.apiResponse

import com.technician.parrywareapp.models.Plumber

data class ValidateMobileNumberApiResponse(
    val status:Int,
    val Plumber:List<Plumber>
)