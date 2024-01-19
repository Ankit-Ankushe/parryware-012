package com.example.parrywareapp.data

import com.google.gson.annotations.SerializedName

data class GetAllocatedAndRevisitCallsRequest(
    @SerializedName("plumberID") val plumberID: Int,
    @SerializedName("status") val status: String,
    @SerializedName("fromdate") val fromDate: String,
    @SerializedName("todate") val toDate: String
)