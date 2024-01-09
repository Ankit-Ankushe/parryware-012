package com.example.parrywareapp.data

import com.example.parrywareapp.models.apiResponse.FetchProductCategoryApiResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import javax.inject.Singleton


@Singleton
public interface ApiInterface{
    @GET("/api/StoreServiceDetails/GetProductCategory")
    suspend fun getProductCategories(): Response<FetchProductCategoryApiResponse>
}

object ApiInterfaceFactory {
    //Plumber App Api //
    val instance: ApiInterface by lazy {
        RetrofitHttpClient.instance.create(ApiInterface::class.java)
    }
}
