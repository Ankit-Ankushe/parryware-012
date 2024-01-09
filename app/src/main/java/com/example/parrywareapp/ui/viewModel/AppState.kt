package com.example.parrywareapp.ui.viewModel

import com.example.parrywareapp.models.ProductCategory

data class AppState(
    val productCategories: List<ProductCategory> = listOf()
)
