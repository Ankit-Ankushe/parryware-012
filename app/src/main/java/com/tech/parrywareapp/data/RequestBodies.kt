package com.tech.parrywareapp.data

import com.google.gson.annotations.SerializedName

data class GetAllocatedAndRevisitCallsRequest(
    @SerializedName("plumberID") val plumberID: Int,
    @SerializedName("status") val status: String,
    @SerializedName("fromdate") val fromDate: String,
    @SerializedName("todate") val toDate: String
)

data class PostRevisitCallRequest(
    @SerializedName("complaintid") val complaintID: Int,
    @SerializedName("plumberid") val plumberID: Int,
    @SerializedName("WarrantyStatus") val warrantyStatus: String,
    @SerializedName("NoofProducts") val noOfProducts: Int,
    @SerializedName("BrandType") val brandType: String,
    @SerializedName("PurchaseDetails") val purchaseDetails: String,
    @SerializedName("VisitDate") val visitDate: String, // Assuming Datetime is represented as String
    @SerializedName("productChange") val productChange: String,
    @SerializedName("defect") val defect: Int,
    @SerializedName("repair") val repair: Int,
    @SerializedName("Imgurl") val imgUrl: String,
    @SerializedName("visitStatus") val visitStatus: String,
    @SerializedName("promoCode") val promoCode: String,
    @SerializedName("remarks") val remarks: String,
    @SerializedName("travelledKm") val travelledKm: Int,
    @SerializedName("imagenames") val imageNames: Array<String>, // Assuming Array<String> for imagenames
    @SerializedName("imagenamesproduct") val imageNamesProduct: Array<String> // Assuming Array<String> for imagenamesproduct
)

data class PostCancelledCallRequest(
    @SerializedName("Plumberid") val plumberid: Int,
    @SerializedName("complaintid") val complaintid: Int,
    @SerializedName("visitStatus") val visitStatus: String,
    @SerializedName("remarks") val remarks: String,
    @SerializedName("travelledKm") val travelledKm: Int
    )
data class PostClosedCallRequestBody(
    @SerializedName("complaintid") val complaintId: Int,
    @SerializedName("plumberid") val plumberId: Int,
    @SerializedName("WarrantyStatus") val warrantyStatus: String,
    @SerializedName("NoofProducts") val noOfProducts: Int,
    @SerializedName("BrandType") val brandType: String,
    @SerializedName("PurchaseDetails") val purchaseDetails: String,
    @SerializedName("VisitDate") val visitDate: String, // Assuming Datetime is represented as a string
    @SerializedName("productChange") val productChange: String,
    @SerializedName("defect") val defect: Int,
    @SerializedName("repair") val repair: Int,
    @SerializedName("imgurl") val imageUrl: String,  // Using more descriptive naming
    @SerializedName("visitStatus") val visitStatus: String,
    @SerializedName("promoCode") val promoCode: String,
    @SerializedName("remarks") val remarks: String,
    @SerializedName("travelledKm") val travelledKm: Int,
    @SerializedName("labourbillno") val labourBillNo: String,  // Using consistent naming conventions
    @SerializedName("labouramt") val labourAmount: Int,
    @SerializedName("Productbillno") val productBillNo: String,
    @SerializedName("productamt") val productAmount: Int,
    @SerializedName("sparebillno") val spareBillNo: String,
    @SerializedName("spareamount") val spareAmount: Int,
    @SerializedName("ccbillno") val ccBillNo: String,
    @SerializedName("ccamount") val ccAmount: Int,
    @SerializedName("otherbillno") val otherBillNo: String,
    @SerializedName("otheramount") val otherAmount: Int,
    @SerializedName("qty1") val qty1: Int,
    @SerializedName("pcremarks1") val pcRemarks1: String,
    @SerializedName("qty2") val qty2: Int,
    @SerializedName("pcremarks2") val pcRemarks2: String,// Using consistent camelCase naming
    @SerializedName("qty3") val qty3: Int,
    @SerializedName("pcremarks") val pcRemarks3: String,
    @SerializedName("qty4") val qty4: Int,
    @SerializedName("pcremarks4") val pcRemarks4: String,
    @SerializedName("qty5") val qty5: Int,
    @SerializedName("pcremarks5") val pcRemarks5: String,
    @SerializedName("qty6") val qty6: Int,
    @SerializedName("pcremarks6") val pcRemarks6: String,
    @SerializedName("qty7") val qty7: Int,
    @SerializedName("pcremarks7") val pcRemarks7: String,
    @SerializedName("qty8") val qty8: Int,
    @SerializedName("pcremarks8") val pcRemarks8: String,
    @SerializedName("qty9") val qty9: Int,
    @SerializedName("pcremarks9") val pcRemarks9: String,
    @SerializedName("qty10") val qty10: Int,
    @SerializedName("pcremarks10") val pcRemarks10: String,
    @SerializedName("replacementdetails") val replacementDetails: String,
    @SerializedName("otpcode") val otpCode: String,
    @SerializedName("close_complaint_latitude") val close_complaint_latitude: String,
    @SerializedName("close_complaint_longitude") val close_complaint_longitude: String,
    @SerializedName("close_pincode") val close_pincode: String,
    @SerializedName("closeremarks") val closeRemarks: String,
    @SerializedName("imagenames") val imageNames: List<String>,  // Using List for clarity
    @SerializedName("imagenamesproduct") val imageNamesProduct: List<String>,
    @SerializedName("Standardexemptionremarks") val Standardexemptionremarks: String
)

data class ReschedulingRequestBody(
    @SerializedName("complaintid") val complaintId: Int,
    @SerializedName("plumberid") val plumberId: Int,
    @SerializedName("WarrantyStatus") val warrantyStatus: String? = null, // Optional, set if known
    @SerializedName("PurchaseDetails") val purchaseDetails: String? = null, // Optional, set if known
    @SerializedName("VisitDate") val visitDate: String, // Assuming Datetime is represented as a string
    @SerializedName("productChange") val productChange: String? = null, // Optional, set if applicable
    @SerializedName("defect") val defect: String? = "0", // Optional, override if needed
    @SerializedName("repair") val repair: String? = "0", // Optional, override if needed
    @SerializedName("Imgurl") val imageUrl: String? = null, // Optional, set if available
    @SerializedName("visitStatus") val visitStatus: String = "REAPPOINTMENT", // Fixed to required value
    @SerializedName("remarks") val remarks: String
)

data class GetClosedCallsRequest(
    @SerializedName("plumberID") val plumberID: Int,
    @SerializedName("status") val status: String,
    @SerializedName("fromdate") val fromDate: String,
    @SerializedName("todate") val toDate: String
)

