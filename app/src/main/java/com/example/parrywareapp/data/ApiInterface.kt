package com.example.parrywareapp.data

import com.example.parrywareapp.models.apiResponse.*
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import javax.inject.Singleton


@Singleton
public interface ApiInterface {
    @GET("/api/StoreServiceDetails/GetProductCategory")
    suspend fun getProductCategories(): Response<FetchProductCategoryApiResponse>

    @GET("/api/MyProfile/GetProfile/{mobileNo}")
    suspend fun validateMobileNo(@Path("mobileNo") mobileNo: Long): Response<ValidateMobileNumberApiResponse>

    @GET("/api/Common/ViewOTP/{mobileNo}")
    suspend fun getOTP(@Path("mobileNo") mobileNo: Long): Response<FetchOTPApiResponse>

    @GET("/api/MyProfile/ValidateOTP/{mobileNo}/{otp}")
    suspend fun validateOTP(
        @Path("mobileNo") mobileNo: Long,
        @Path("otp") otp: String
    ): Response<ValidateOTPApiResponse>

    @GET("/api/MyProfile/GetProfile/{mobileNo}")
    suspend fun getProfileDetails(@Path("mobileNo") mobileNo: Long): Response<ValidateMobileNumberApiResponse>

    @POST("/api/Calls/Post")
    suspend fun getAllocatedAndRevisitCalls(
        @Body requestBody: GetAllocatedAndRevisitCallsRequest
    ): Response<GetAllocatedAndRevisitCallsApiResponse>
    @GET("/api/DefectRepair/GetData")
    suspend fun getDefectAndRepairCodes(): Response<FetchDefectAndRepairCodesApiResponse>
}

object ApiInterfaceFactory {
    //Plumber App Api //
    val instance: ApiInterface by lazy {
        RetrofitHttpClient.instance.create(ApiInterface::class.java)
    }
}
