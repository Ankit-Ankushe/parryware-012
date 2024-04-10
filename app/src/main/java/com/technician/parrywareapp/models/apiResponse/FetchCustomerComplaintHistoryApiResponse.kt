package com.technician.parrywareapp.models.apiResponse

data class FetchCustomerComplaintHistoryApiResponse(
  val Status: Int,
  val CallHistory: List<CustomerCallHistoryItem>
)
data class CustomerCallHistoryItem(
  val CustomerDetails: List<CustomerDetail> = listOf(),
  val ComplaintDetails: List<ComplaintDetail> = listOf()
)

data class CustomerDetail(
  val CustomerName: String,
  val CustomerID: String,
  val Mobile: String,
  val TelephoneNo: String,
  val Area: String
)

data class ComplaintDetail(
  val ComplaintNo: String,
  val ComplaintDate: String,
  val VisitDate: String,
  val CompletedDate: String,
  val Status: String,
  val VisitRemarks: String,
  val PlumberName: String,
  val ComplaintID: String
)
