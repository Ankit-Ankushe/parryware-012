package com.example.parrywareapp.models.apiResponse

import com.example.parrywareapp.models.ProductCategory

data class FetchProductCategoryApiResponse(
    val status:Int,
    val ProductCategory:List<ProductCategory>
    )