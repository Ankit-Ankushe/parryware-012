package com.example.parrywareapp.models.apiResponse
import androidx.compose.runtime.Immutable

data class HistoryServiceDetailsResponse (
    val status: Int,
    val complaints: List<ServiceDetailsComplaint>,
    val replacementProducts: List<ReplacementProduct>,
    val productCategoryDetails: List<ProductCategoryDetail2>,
    val callImagesApp: List<CallImage>,
    val callImagesAppVideo: List<CallImage>,
    val callImagesCrm: List<CallImage>,
    val callImagesCrmVideos: List<CallImage>,
    val callImagesCrmBill: List<CallImage>,
    val callImagesCrmOldBill: List<CallImage>,
    val CallHistory : List<CallHistory>,
    val OldCallHistory : List<CallHistory>
)

data class ServiceDetailsComplaint (
    val ComplaintNo : Int,
    val CustomerName : String,
    val CustomerID : String,
    val cccid : String,
    val Mobile : String,
    val PromoCode : String,
    val TelephoneNo : String,
    val HouseNo : String,
    val StreetName : String,
    val Area : String,
    val City : String,
    val State : String,
    val Pincode : String,
    val LandMark : String,
    val ComplaintDate : String,
    val Status : String,
    val MemberName : String,
    val ComplaintNature : String,
    val PurchaseDetails : String,
    val PurchaseDate : String,
    val WarrantyStatus : String,
    val NoofProducts : String,
    val BrandType : String,
    val ComplaintID : String
)

data class ReplacementProductHistory(
    val message: String
)

data class CallHistoryItem(
    val VisitStatus: String,
)

data class OldCallHistory2(
    val VisitDate: String ,
    val VisitStatus: String ,
    val AllocatedDate: String,
    val Observation: String
)
data class ProductCategoryDetail2(
    val message: String
)

data class CallImage2(
    val message: String?,
    val complaintId: String?,
    val imageType: String?,
    val imageName: String?
)

data class CallHistory(
    val visitDate: String,
    val visitRemarks: String,
    val purchaseDetails: String,
    val replacement: String,
    val visitStatus: String,
    val endDate: String,
    val revisitDate: String,
    val labourBillNo: String,
    val labourBillAmt: String,
    val productsBillNo: String,
    val productsBillAmt: String,
    val sparesBillNo: String,
    val sparesBillAmt: String,
    val ccExpensesBillNo: String,
    val ccExpensesAmt: String,
    val othersBillNo: String,
    val othersBillAmt: String,
    val defectName: String,
    val repairName: String
)

data class OldCallHistoryDetail(
    val visitDate: String?,
    val visitRemarks: String?,
    val purchaseDetails: String?,
    val replacement: String?,
    val visitStatus: String?,
    val endDate: String?,
    val revisitDate: String?,
    val labourBillNo: String?,
    val labourBillAmt: String?,
    val productsBillNo: String?,
    val productsBillAmt: String?,
    val sparesBillNo: String?,
    val sparesBillAmt: String?,
    val ccExpensesBillNo: String?,
    val ccExpensesAmt: String?,
    val othersBillNo: String?,
    val othersBillAmt: String?,
    val defectName: String?,
    val repairName: String?
)
