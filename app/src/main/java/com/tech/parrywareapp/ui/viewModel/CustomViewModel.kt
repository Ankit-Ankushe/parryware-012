package com.tech.parrywareapp.ui.viewModel

import android.content.Context
import android.location.Location
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tech.parrywareapp.data.*
import com.tech.parrywareapp.models.*
import com.tech.parrywareapp.ui.components.deleteFileFromDataDir
import com.google.gson.GsonBuilder
import com.tech.parrywareapp.data.GetAllocatedAndRevisitCallsRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File


class CustomViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AppState())
    val _stateFlow: StateFlow<AppState> = _uiState.asStateFlow()
    private val retrofit = ApiInterfaceFactory.instance
    val gson = GsonBuilder().setPrettyPrinting().create()

    // Non API Call functions or functions specific to App State
    fun setMobileNo(mobileNo: Long) {
        _uiState.update { currentState: AppState ->
            val newState = currentState.copy(
                mobileNo = mobileNo
            )
            newState
        }
    }

    fun updateUserCurrentLocation(currentLocation: Location) {
        _uiState.update { currentState: AppState ->
            val newState = currentState.copy(
                userCurrentLocation = currentLocation
            )
            newState
        }
    }

    fun onCallSelected(call: Call) {
        _uiState.update { currentState: AppState ->
            val newState = currentState.copy(
                selectedCall = call
            )
            newState
        }
    }

    fun onImageSelected(sourceButton: String, selectedImageUris: List<Uri>) {
        if (sourceButton == "Purchase Details") {
            _uiState.update { currentState: AppState ->
                val newState = currentState.copy(
                    purchaseDetailsSelectedImageUris = selectedImageUris
                )
                newState
            }
        } else if (sourceButton == "Product Details") {
            _uiState.update { currentState: AppState ->
                val newState = currentState.copy(
                    productDetailsSelectedImageUris = selectedImageUris
                )
                newState
            }
        } else if (sourceButton == "Dashboard") {
            _uiState.update { currentState: AppState ->
                val newState = currentState.copy(
                    purchaseDetailsSelectedImageUris = listOf(),
                    productDetailsSelectedImageUris = listOf()
                )
                newState
            }
        }
    }

    fun onVideoSelected(selectedVideoUris: List<Uri>) {
        _uiState.update { currentState: AppState ->
            val newState = currentState.copy(
                productDetailsSelectedVideoUris = selectedVideoUris
            )
            newState
        }
    }

    fun onProductCategoryDetailsEdit(
        productCategory: String,
        qty: Int? = null,
        remark: String? = null
    ) {
        if (productCategory == "") {
            _uiState.update { currentState: AppState ->
                val newState = currentState.copy(
                    productCategoryDetails = ProductCategoryDetails()
                )
                newState
            }
        }
    }

    fun onServiceCallWorkDetailsEdit(
        productChange: String,
        defectCode: String,
        repairCode: String,
        visitStatus: String,
        remarks: String,
        travelledKm: String
    ) {
        _uiState.update { currentState: AppState ->
            val newState = currentState.copy(
                serviceCallWorkDetails = ServiceCallWorkDetails(
                    productChange,
                    defectCode,
                    repairCode,
                    visitStatus,
                    remarks,
                    travelledKm
                )
            )
            newState
        }
    }

    fun onServiceCallVisitDetailsEdit(
        purchaseDetails: String,
        brandType: String,
        noOfProducts: String,
        warrantyStatus: String,
        standardExemptionRemarks:String
    ) {
        _uiState.update { currentState: AppState ->
            val newState = currentState.copy(
                serviceCallVisitDetails = ServiceCallVisitDetails(
                    purchaseDetails = purchaseDetails,
                    brandType = brandType,
                    noOfProducts = noOfProducts,
                    warrantyStatus = warrantyStatus,
                    standardExemptionRemark = standardExemptionRemarks
                )
            )
            newState
        }
    }

    //API CALL FUNCTIONS
    fun getProductCategories() {
        viewModelScope.launch {
            val response = retrofit.getProductCategories()
            val gson = GsonBuilder().setPrettyPrinting().create()
            if (response.isSuccessful) {
                val productCategoriesResponse = response.body()?.ProductCategory
                if (productCategoriesResponse != null) {
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            productCategories = productCategoriesResponse
                        )
                        newState
                    }
                }
            } else {
                Log.d("error response", "${response.errorBody()}")
            }
        }
    }

    fun validateMobileNo(mobileNo: Long, callback: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            val response = retrofit.validateMobileNo(mobileNo,"English")
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response?.status == 200) {
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            mobileNoValidation = true
                        )
                        newState
                    }
                    callback(true,"")
                } else if(response?.status == 404){
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            mobileNoValidationMessage = "Error 404 : Not Found"
                        )
                        newState
                    }
                    callback(false,"Error 404 : Not Found")
                } else{
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            mobileNoValidationMessage = response!!.Plumber[0].Message!!
                        )
                        newState
                    }
                    Log.d("validation message",response!!.Plumber.toString())
                    callback(false,response!!.Plumber[0].Message)
                }
            } else {
                Log.d("error response", "${response.errorBody()}")
                callback(false,"")
            }
        }
    }

    fun getOTP(mobileNo: Long) {
        viewModelScope.launch {
            val response = retrofit.getOTP(mobileNo)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val otpResponse = response.body()?.ViewOTP?.get(0)?.OTP
                Log.d("otp response", otpResponse.toString())
                if (otpResponse != null) {
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            OTP = otpResponse
                        )
                        newState
                    }
                }
            } else {
                Log.d("OTP error response", "${response.errorBody()}")
            }
        }
    }

    fun validateOTP(mobileNo: Long, otp: String, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            val response = retrofit.validateOTP(mobileNo, otp)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response?.status == 200 && response?.Validation?.get(0)?.Message == "Successfull") {
                    callback(true)
                } else {
                    callback(false)
                }
            } else {
                Log.d("error response", "${response.errorBody()}")
                callback(false)
            }
        }
    }

    fun getPlumberId(mobileNo: Long,language: String, callback: (Int) -> Unit) {
        viewModelScope.launch {
            val response = retrofit.getProfileDetails(mobileNo,language)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                _uiState.update { currentState: AppState ->
                    val newState = currentState.copy(
                        profileDetails = response!!.Plumber[0]
                    )
                    newState
                }
                if (response?.status == 200) {
                    callback(response.Plumber[0].PlumberID.toInt())
                } else {
                    callback(0)
                }
            } else {
                Log.d("error response", "${response.errorBody()}")
                callback(0)
            }
        }
    }

    fun getProfileDetails(mobileNo: Long,language: String) {
        viewModelScope.launch {
            val response = retrofit.getProfileDetails(mobileNo,language )
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response?.status == 200) {
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            profileDetails = response.Plumber[0]
                        )
                        newState
                    }
                }
            } else {
                Log.d("error response", "${response.errorBody()}")
            }
        }
    }

    fun getAllocatedAndRevisitCalls(plumberId: Int,language:String, callback: (Boolean) -> Unit) {

        _uiState.update { currentState: AppState ->
            val newState = currentState.copy(
                showLoader = true
            )
            newState
        }

        viewModelScope.launch {
            val request = GetAllocatedAndRevisitCallsRequest(
                plumberID = plumberId,
//                plumberID = 1720,
                status = language,
                fromDate = "",
                toDate = ""
            )
            val response = retrofit.getAllocatedAndRevisitCalls(request)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response?.Status == 200) {
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            allocatedCalls = response.Calls[0].RecentCalls,
                            revisitCalls = response.Calls[0].OpenCalls,
                            showLoader = false
                        )
                        newState
                    }
                }
                callback(true)
            } else {
                callback(false)
                Log.d("error response", "${response.errorBody()}")
            }
        }
    }

    fun getHistoryCalls(plumberId: Int,fromDate:String?,toDate:String?,language:String) {
        _uiState.update { currentState: AppState ->
            val newState = currentState.copy(
                showLoader = true
            )
            newState
        }


        viewModelScope.launch {
            val request = if(fromDate == null && toDate == null){
                GetAllocatedAndRevisitCallsRequest(
                    plumberID = plumberId,
                    status = language,
                    fromDate = "",
                    toDate = ""
                )
            }else{
                GetAllocatedAndRevisitCallsRequest(
                    plumberID = plumberId,
                    status = language,
                    fromDate = fromDate!!,
                    toDate = toDate!!
                )
            }

            val response = retrofit.getClosedCalls(request)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response != null) {
                    Log.d("History Details", response.toString())
                }
                if (response?.Status == 200) {
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            pfrComplaint = response.Calls[0].PFRCalls,
                            wcCnComplaint = response.Calls[0].WCCNCalls,
                            closedComplaint = response.Calls[0].ClosedCalls,
                            showLoader = false
                        )
                        newState
                    }
                }
            } else {
                Log.d("error response", "${response.errorBody()}")
            }
        }
    }

    fun getDefectAndRepairCodes() {
        viewModelScope.launch {
            val response = retrofit.getDefectAndRepairCodes()
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response?.Status == 200) {
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            defectCodes = response.Masters[0].Defects,
                            repairCodes = response.Masters[0].Repairs,
                        )
                        newState
                    }
                }
            } else {
                Log.d("error response in defect & repair codes Api", "${response.errorBody()}")
            }
        }
    }

    fun getComplaintDetails(complaintId: Long,language:String, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            val response = retrofit.getComplaintDetails(complaintId,language)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response?.status == 200) {
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            complaintDetails = response
                        )
                        newState
                    }
                    callback(true)
                    Log.d("complaint details", response.toString())
                }
            } else {
                callback(false)
                Log.d("error response in get complaint details Api", "${response.errorBody()}")
            }
        }
    }

    fun postRevisitCall(
        postRevisitCallsRequest: PostRevisitCallRequest,
        callback: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val response = retrofit.postRevisitCall(postRevisitCallsRequest)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                if (response.body() == "Successfull") {
                    callback(true)
                } else {
                    callback(false)
                }
            } else {
                callback(false)
                Log.d("error response", "${response.errorBody()}")
            }
        }
    }

    fun postCancelledCall(
        postCancelledCall: PostCancelledCallRequest,
        callback: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val response = retrofit.postCancelledCall(postCancelledCall)
            val gson = GsonBuilder().setPrettyPrinting().create()
            if (response.isSuccessful) {
                if (response.body() == "Successfull") {
                    callback(true)
                } else {
                    callback(false)
                }
            } else {
                callback(false)
                Log.d("error response", "${response.errorBody()}")
            }
        }
    }

    fun postClosedCall(
        postClosedCallRequest: PostClosedCallRequestBody,
        callback: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val response = retrofit.postClosedCall(postClosedCallRequest)
            val gson = GsonBuilder().setPrettyPrinting().create()
            if (response.isSuccessful) {
                if (response.body() == "Successfull") {
                    Log.d("closed call res",response.body().toString())
                    callback(true)
                } else {
                    callback(false)
                }
            } else {
                callback(false)
                Log.d("error response", "${response.errorBody()}")
            }
        }
    }

    fun postRescheduledCall(
        postRescheduledCallRequest: ReschedulingRequestBody,
        callback: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val response = retrofit.postRescheduledCall(postRescheduledCallRequest)
            val gson = GsonBuilder().setPrettyPrinting().create()
            if (response.isSuccessful) {
                if (response.body() == "Successfull") {
                    callback(true)
                } else {
                    callback(false)
                }
            } else {
                callback(false)
                Log.d("error response", "${response.errorBody()}")
            }
        }
    }

    fun getCustomerLatLongValues(complaintId: Long,language:String, callback: (lat: String, long: String) -> Unit) {
        viewModelScope.launch {
            val response = retrofit.getComplaintDetails(complaintId,language)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response?.status == 200) {
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            customerLat = response.Complaint[0].Customer_Latitude,
                            customerLong = response.Complaint[0].Customer_Longitude
                        )
                        newState
                    }
                    callback(
                        response.Complaint[0].Customer_Latitude,
                        response.Complaint[0].Customer_Longitude
                    )
                }
            } else {
                callback("", "")
                Log.d("error response in get complaint details Api", "${response.errorBody()}")
            }
        }
    }

    fun getClosedCallDetails(complaintId: Long,language: String, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            val response = retrofit.getClosedCallDetails(complaintId,language)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response?.status == 200) {
                    Log.d("response Details", response.toString())
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            selectedHistoryCallDetails = response
                        )
                        newState
                    }
                    callback(true)
                }
            } else {
                callback(false)
                Log.d("error response in get complaint details Api", "${response.errorBody()}")
            }
        }
    }

    fun getCustomerComplaintHistory(complaintId: Long,language:String, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            val response = retrofit.getCustomerComplaintHistory(complaintId,language)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if (response?.Status == 200) {
                    Log.d("response Details", response.toString())
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            customerCallHistory = response.CallHistory[0]
                        )
                        newState
                    }
                    if (response.CallHistory.isEmpty()) callback(false) else callback(true)
                }
            } else {
                callback(false)
                Log.d("error response in get complaint details Api", "${response.errorBody()}")
            }
        }
    }

    fun uploadFiles(
        viewModelScope: CoroutineScope,
        filePath: String,
        complaintId: String,
        plumberId: String,
        fileFrom: String,
        context: Context,
        fileName: String
    ) {
        Log.d("file path", filePath)
        val file = File(filePath)
        val requestFile = file.asRequestBody("application/octet-stream".toMediaType())
        val body = MultipartBody.Part.createFormData("file", file.name, requestFile)
        val complaintIdBody = complaintId.toRequestBody("text/plain".toMediaType())
        val plumberIdBody = plumberId.toRequestBody("text/plain".toMediaType())
        val fileFromBody = fileFrom.toRequestBody("text/plain".toMediaType())

        viewModelScope.launch {
            try {
                val response =
                    retrofit.uploadFile(
                        body,
                        complaintIdBody,
                        plumberIdBody,
                        fileFromBody
                    )
                if (response.isSuccessful) {
                    val responseString = response.body() ?: ""
                    Log.d("Upload response 2", responseString)
                    val done = deleteFileFromDataDir(context, fileName)
                    if (done) {
                        Log.d("file deleted", "deleted successfully")
                    }
                } else {
                    Log.d("Upload response failed", "failed")
                }
            } catch (e: Exception) {
                Log.e("error", e.toString())
            }
        }
    }
}