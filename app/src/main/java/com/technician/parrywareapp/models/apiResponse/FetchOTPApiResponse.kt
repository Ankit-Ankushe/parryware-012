package com.technician.parrywareapp.models.apiResponse

import com.technician.parrywareapp.models.OTP

data class FetchOTPApiResponse(
    val status:Int,
    val ViewOTP:List<OTP>
)