package com.example.parrywareapp.ui.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parrywareapp.data.ApiInterfaceFactory
import com.google.gson.GsonBuilder
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CustomViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AppState())
    val _stateFlow: StateFlow<AppState> = _uiState.asStateFlow()
    private val retrofit = ApiInterfaceFactory.instance
    val gson = GsonBuilder().setPrettyPrinting().create()

    fun setMobileNo(mobileNo: Int) {
        _uiState.update { currentState: AppState ->
            val newState = currentState.copy(
                mobileNo = mobileNo
            )
            newState
        }
    }

    fun getProductCategories() {
        viewModelScope.launch {
            val response = retrofit.getProductCategories()
            val gson = GsonBuilder().setPrettyPrinting().create()
            Log.d("response for product categories", "$response")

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

    fun validateMobileNo(mobileNo:Int){
        viewModelScope.launch {
            val response = retrofit.validateMobileNo(mobileNo)
            val gson = GsonBuilder().setPrettyPrinting().create()
            Log.d("response for Mobile number validation", "$response")

            if (response.isSuccessful) {
                val response = response.body()
                if(response?.status == 200){
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            mobileNoValidation = true
                        )
                        newState
                    }
                }else{
                    _uiState.update { currentState: AppState ->
                        val newState = currentState.copy(
                            mobileNoValidationMessage = "Mobile Number is not registered with Parryware"
                        )
                        newState
                    }
                }
            } else {
                Log.d("error response", "${response.errorBody()}")
            }
        }
    }

    fun getProfileDetails (mobileNo: Long) {
        viewModelScope.launch {
            val response = retrofit.getProfileDetails(mobileNo)
            val gson = GsonBuilder().setPrettyPrinting().create()

            if (response.isSuccessful) {
                val response = response.body()
                if(response?.status == 200){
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

//    fun getTools() {
//        val request = ToolsFetchRequest("null")
//
//        viewModelScope.launch {
//            val response = retrofit.getTools(request)
//            val gson = GsonBuilder().setPrettyPrinting().create()
//            Log.e("Api response error", gson.toJson(request))
//            Log.d("response Update", "$response")
//            if (response.isSuccessful) {
//                val toolsResponse = response.body()?.data?.getTools?.tools
//                if (toolsResponse != null) {
//                    _uiState.update { currentState: AppState ->
//                        val newState = currentState.copy(
//                            tools = toolsResponse
//                        )
//                        newState
//                    }
//                }
//            } else {
//                Log.d("error response", "${response.errorBody()}")
//            }
//        }
//    }
}