package com.technician.parrywareapp.models.apiResponse


data class ValidateOTPApiResponse(
    val status:Int,
    val Validation:List<ValidateOtpMessage>
)
data class ValidateOtpMessage(
    val Message: String
)
