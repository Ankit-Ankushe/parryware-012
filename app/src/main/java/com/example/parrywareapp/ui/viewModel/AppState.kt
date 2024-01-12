package com.example.parrywareapp.ui.viewModel

import com.example.parrywareapp.models.Plumber
import com.example.parrywareapp.models.ProductCategory

data class AppState(
    val productCategories: List<ProductCategory> = listOf(),
    val mobileNo: Int = 0,
    val mobileNoValidation: Boolean = false,
    val mobileNoValidationMessage: String = "",
    val profileDetails: Plumber = Plumber()
)
