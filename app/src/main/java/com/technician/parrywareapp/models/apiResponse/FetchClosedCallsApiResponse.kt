package com.technician.parrywareapp.models.apiResponse


data class HistoryCall(
    val ComplaintNo: String,
    val CustomerName: String,
    val CustomerID: String,
    val cccid: String,
    val Mobile: String,
    val TelephoneNo: String,
    val Area: String,
    val ComplaintDate: String,
    val Status: String,
    val MemberName: String,
    val CompletedDate: String,
    val ComplaintID: String
)

data class HistoryCalls(
    val PFRCalls: List<HistoryCall>,
    val WCCNCalls: List<HistoryCall>,
    val ClosedCalls: List<HistoryCall>
)

data class FetchClosedCallsApiResponse(
    val Status: Int,
    val TotalPFRCalls: Int,
    val TotalWCCNCalls: Int,
    val TotalClosedCalls: Int,
    val Calls: List<HistoryCalls>
)
