package com.technician.parrywareapp.models

data class ProductCategoryDetails(
  val smart_flush_500 :Detail = Detail(),
  val smart_flush_700 :Detail= Detail(),
  val gloss_tile_descaler :Detail= Detail(),
  val swipne_shine_kitchen_cleaner :Detail= Detail(),
  val glow : Detail= Detail(),
  val health_faucet : Detail= Detail(),
  val shower : Detail= Detail(),
  val seat_cover : Detail= Detail(),
  val products : Detail= Detail(),
  val others : Detail= Detail(),
)
data class Detail(
  val qty : Int = 0,
  val remark : String = ""
)