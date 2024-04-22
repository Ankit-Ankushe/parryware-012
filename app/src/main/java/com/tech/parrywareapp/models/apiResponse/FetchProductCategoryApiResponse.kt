package com.tech.parrywareapp.models.apiResponse

import com.tech.parrywareapp.models.ProductCategory

data class FetchProductCategoryApiResponse(
    val status:Int,
    val ProductCategory:List<ProductCategory>
    )