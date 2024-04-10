package com.technician.parrywareapp.models.apiResponse

import com.technician.parrywareapp.models.ProductCategory

data class FetchProductCategoryApiResponse(
    val status:Int,
    val ProductCategory:List<ProductCategory>
    )