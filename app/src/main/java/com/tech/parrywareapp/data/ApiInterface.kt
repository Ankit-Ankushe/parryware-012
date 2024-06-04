package com.tech.parrywareapp.data

import com.tech.parrywareapp.models.apiResponse.*
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*
import javax.inject.Singleton


@Singleton
public interface ApiInterface {
    @GET("/api/StoreServiceDetails/GetProductCategory")
    suspend fun getProductCategories(): Response<FetchProductCategoryApiResponse>

    @GET("/api/MyProfile/GetProfileNew/{mobileNo}/{language}")
    suspend fun validateMobileNo(
        @Path("mobileNo") mobileNo: Long,
        @Path("language") language: String
    ): Response<ValidateMobileNumberApiResponse>

    @GET("/api/MyProfile/SendOTP/{mobileNo}")
    suspend fun getOTP(@Path("mobileNo") mobileNo: Long): Response<FetchOTPApiResponse>

    @GET("/api/MyProfile/ValidateOTP/{mobileNo}/{otp}")
    suspend fun validateOTP(
        @Path("mobileNo") mobileNo: Long,
        @Path("otp") otp: String
    ): Response<ValidateOTPApiResponse>

    @GET("/api/MyProfile/GetProfileNew/{mobileNo}/{language}")
    suspend fun getProfileDetails(
        @Path("mobileNo") mobileNo: Long,
        @Path("language") language: String
    ): Response<ValidateMobileNumberApiResponse>

    @POST("/api/Calls/Post")
    suspend fun getAllocatedAndRevisitCalls(
        @Body requestBody: GetAllocatedAndRevisitCallsRequest
    ): Response<GetAllocatedAndRevisitCallsApiResponse>
    @GET("/api/DefectRepair/GetData")
    suspend fun getDefectAndRepairCodes(): Response<FetchDefectAndRepairCodesApiResponse>
    @GET("/api/ComplaintDetails/GetComplaintDetailNew/{complaintId}/{language}")
    suspend fun getComplaintDetails(
        @Path("complaintId") complaintId: Long,
        @Path("language") language: String
    ):Response<FetchComplaintDetailsApiResponse>
    @POST("/api/StoreServiceDetails/StoreService")
    suspend fun postRevisitCall(
        @Body requestBody: PostRevisitCallRequest
    ): Response<String>
    @POST("/api/StoreServiceDetails/StoreServiceCancelled")
    suspend fun postCancelledCall(
        @Body requestBody: PostCancelledCallRequest
    ): Response<String>
    @POST("/api/StoreServiceDetails/StoreServiceClosedNew")
    suspend fun postClosedCall(
        @Body requestBody: PostClosedCallRequestBody
    ): Response<String>

    @POST("/api/StoreServiceDetails/StoreServiceClosed")
    suspend fun postRescheduledCall(
        @Body requestBody: ReschedulingRequestBody
    ): Response<String>
    @GET("/api/ComplaintDetails/GetClosedComplaintDetailNew/{complaintId}/{language}")
    suspend fun getClosedCallDetails(
        @Path("complaintId") complaintId: Long,
        @Path("language") language : String
    ):Response<FetchClosedComplaintDetailsApiResponse>

    @POST("/api/ClosedCalls/getNewClosedCalls")
    suspend fun getClosedCalls(
        @Body requestBody: GetAllocatedAndRevisitCallsRequest
    ):Response<FetchClosedCallsApiResponse>

    @GET("api/ComplaintHistory/GetCustomerComplaintHistoryNew/{complaintId}/{language}")
    suspend fun getCustomerComplaintHistory(
        @Path("complaintId") complaintId: Long,
        @Path("language") language :String
    ):Response<FetchCustomerComplaintHistoryApiResponse>

    @Multipart
    @POST("/api/StoreUploadImages/UploadFile")
    suspend fun uploadFile(
        @Part file: MultipartBody.Part?,
        @Part("ComplaintId") complaintId: RequestBody?,
        @Part("plumberId") plumberId: RequestBody?,
        @Part("fileFrom") fileFrom: RequestBody?
    ): Response<String>
}

object ApiInterfaceFactory {
    //Plumber App Api //
    val instance: ApiInterface by lazy {
        RetrofitHttpClient.instance.create(ApiInterface::class.java)
    }
}
