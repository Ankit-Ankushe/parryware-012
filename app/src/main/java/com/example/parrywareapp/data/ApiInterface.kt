package com.example.parrywareapp.data

import com.example.parrywareapp.models.ComplaintDetails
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
    @GET("/api/ComplaintDetails/GetComplaintDetail/{complaintId}")
    suspend fun getComplaintDetails(@Path("complaintId") complaintId: Long):Response<ComplaintDetails>
    @POST("/api/StoreServiceDetails/StoreService")
    suspend fun postRevisitCall(
        @Body requestBody: PostRevisitCallRequest
    ): Response<String>
    @POST("/api/StoreServiceDetails/StoreServiceCancelled")
    suspend fun postCancelledCall(
        @Body requestBody: PostCancelledCallRequest
    ): Response<String>
    @POST("/api/StoreServiceDetails/StoreServiceClosed")
    suspend fun postClosedCall(
        @Body requestBody: PostClosedCallRequestBody
    ): Response<String>
    @POST("/api/StoreServiceDetails/StoreServiceClosed")
    suspend fun postRescheduledCall(
        @Body requestBody: ReschedulingRequestBody
    ): Response<String>
    @GET("/api/ComplaintDetails/GetComplaintDetail/{complaintId}")
    suspend fun getClosedCallDetails(@Path("complaintId") complaintId: Long):Response<FetchClosedComplaintDetailsApiResponse>

    @POST("/api/ClosedCalls/getNewClosedCalls")
    suspend fun getClosedCalls(
        @Body requestBody: GetAllocatedAndRevisitCallsRequest
    ):Response<FetchClosedCallsApiResponse>

    @GET("/api/ComplaintHistory/GetCustomerComplaintHistory/{complaintId}")
    suspend fun getCustomerComplaintHistory(@Path("complaintId") complaintId: Long):Response<FetchCustomerComplaintHistoryApiResponse>

}

object ApiInterfaceFactory {
    //Plumber App Api //
    val instance: ApiInterface by lazy {
        RetrofitHttpClient.instance.create(ApiInterface::class.java)
    }
}
