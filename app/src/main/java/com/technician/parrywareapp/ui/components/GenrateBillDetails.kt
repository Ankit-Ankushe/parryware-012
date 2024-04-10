package com.technician.parrywareapp.ui.components

fun generateDetails(billTypes: List<String>, billNos: List<String>, amounts: List<String>,type:String): MutableMap<String, Map<String, String>> {
  val billDetails = mutableMapOf<String, Map<String, String>>()

  for (i in billTypes.indices) {
    val billType = billTypes[i]
    val billNo = billNos.getOrNull(i) ?: "" // Handle index out of bounds
    val amount = amounts.getOrNull(i) ?: "" // Handle index out of bounds

    if(type == "Bill"){
      billDetails[billType] = mapOf("billNo" to billNo, "amount" to amount)
    }else{
      billDetails[billType] = mapOf("qty" to billNo, "remark" to amount)
    }
  }

  return billDetails
}



