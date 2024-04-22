package com.tech.parrywareapp.models.apiResponse

import com.tech.parrywareapp.models.OTP

data class FetchOTPApiResponse(
    val status:Int,
    val ViewOTP:List<OTP>
)