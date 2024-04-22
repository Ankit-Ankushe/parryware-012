package com.tech.parrywareapp.models.apiResponse

import com.tech.parrywareapp.models.Plumber

data class ValidateMobileNumberApiResponse(
    val status:Int,
    val Plumber:List<Plumber>
)