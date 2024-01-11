package com.example.parrywareapp.models.apiResponse

import com.example.parrywareapp.models.Plumber

data class ValidateMobileNumberApiResponse(
    val status:Int,
    val Plumber:List<Plumber>
)