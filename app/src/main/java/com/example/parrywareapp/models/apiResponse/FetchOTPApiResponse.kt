package com.example.parrywareapp.models.apiResponse

import com.example.parrywareapp.models.OTP

data class FetchOTPApiResponse(
    val status:Int,
    val ViewOTP:List<OTP>
)