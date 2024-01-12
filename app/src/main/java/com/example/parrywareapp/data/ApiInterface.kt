package com.example.parrywareapp.data

import com.example.parrywareapp.models.apiResponse.FetchOTPApiResponse
import com.example.parrywareapp.models.apiResponse.FetchProductCategoryApiResponse
import com.example.parrywareapp.models.apiResponse.ValidateMobileNumberApiResponse
import com.example.parrywareapp.models.apiResponse.ValidateOTPApiResponse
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
    suspend fun validateMobileNo(@Path("mobileNo") mobileNo: Long) : Response<ValidateMobileNumberApiResponse>

    @GET("http://appapi.parrywareccc.com/api/Common/ViewOTP/{mobileNo}")
    suspend fun getOTP(@Path("mobileNo") mobileNo: Long):Response<FetchOTPApiResponse>

    @GET("http://appapi.parrywareccc.com/api/MyProfile/ValidateOTP/{mobileNo}/{otp}")
    suspend fun validateOTP(
        @Path("mobileNo") mobileNo: Long,
        @Path("otp") otp: String
    ):Response<ValidateOTPApiResponse>

    @GET("/api/MyProfile/GetProfile/{mobileNo}")
    suspend fun getProfileDetails(@Path("mobileNo") mobileNo: Long) : Response<ValidateMobileNumberApiResponse>
}

object ApiInterfaceFactory {
    //Plumber App Api //
    val instance: ApiInterface by lazy {
        RetrofitHttpClient.instance.create(ApiInterface::class.java)
    }
}
