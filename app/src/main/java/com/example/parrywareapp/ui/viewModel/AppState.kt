package com.example.parrywareapp.ui.viewModel

import com.example.parrywareapp.models.Call
import com.example.parrywareapp.models.Complaint
import com.example.parrywareapp.models.Plumber
import com.example.parrywareapp.models.ProductCategory
import java.math.BigInteger

data class AppState(
    val productCategories: List<ProductCategory> = listOf(),
    val mobileNo: Long = 0,
    val mobileNoValidation: Boolean = false,
    val mobileNoValidationMessage: String = "",
    val OTP : String = "",
    val otpValidationMessage:String= "",
    val profileDetails:Plumber = Plumber(),
    val allocatedCalls: List<Call> = listOf(),
    val revisitCalls:List<Call> = listOf(),
    val showLoader:Boolean = true,
    val language : String = "en",
    val pfrComplaint: List<Complaint> = listOf(),
    val wcCnComplaint:List<Complaint> = listOf(),
    val closedComplaint: List<Complaint> = listOf(),
)
