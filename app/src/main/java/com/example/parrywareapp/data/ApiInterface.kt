package com.example.parrywareapp.data

import com.example.parrywareapp.models.apiResponse.FetchProductCategoryApiResponse
import com.example.parrywareapp.models.apiResponse.ValidateMobileNumberApiResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import javax.inject.Singleton


@Singleton
public interface ApiInterface{
    @GET("/api/StoreServiceDetails/GetProductCategory")
    suspend fun getProductCategories(): Response<FetchProductCategoryApiResponse>

    @GET("http://appapi.parrywareccc.com/api/MyProfile/GetProfile/{mobileNo}")
    suspend fun validateMobileNo(@Path("mobileNo") mobileNo: Int) : Response<ValidateMobileNumberApiResponse>

    @GET("/api/MyProfile/GetProfile/{mobileNo}")
    suspend fun getProfileDetails(@Path("mobileNo") mobileNo: Long) : Response<ValidateMobileNumberApiResponse>
}

object ApiInterfaceFactory {
    //Plumber App Api //
    val instance: ApiInterface by lazy {
        RetrofitHttpClient.instance.create(ApiInterface::class.java)
    }
}
