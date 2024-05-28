package com.tech.parrywareapp.ui.components.dialogs

import android.app.AlertDialog
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.tech.parrywareapp.R

@Composable
fun ShowAlertDialog(message: String, context: Context, onDismiss: () -> Unit, title: String? = null){
    val newMessage = when (message) {
        "Mobile Number is not registered with Parryware" -> stringResource(id = R.string.m_no_not_register)
        "Invalid Mobile Number" -> stringResource(id = R.string.invalid_m_no)
        "Invalid OTP" -> stringResource(id = R.string.invalid_otp)
        "Customer doesn't have call history" -> stringResource(id = R.string.customer_doesnt_have_call_history)
        "You are not under 1000meter from the customer location" -> stringResource(id = R.string.not_under_1000m)
        "Don't have customer's location" -> stringResource(id = R.string.dont_have_customer_location)
        "Add purchase details" -> stringResource(id = R.string.add_purchase_details)
        "Add travelled KM" -> stringResource(id = R.string.add_travelled_km)
        "Add travelled KM and it can't be ZERO" -> stringResource(id = R.string.travelled_km_cannot_be_zero)
        "Add At Least 1 Product Category" -> stringResource(id = R.string.atleast_one_product_category)
        "Add reason for rescheduling" -> stringResource(id = R.string.add_reason_for_rescheduling)
        "Add remark for standard exemption" -> stringResource(id = R.string.add_remark_standard_exemption)
        "Distance message 2" -> stringResource(id = R.string.location_general_alert)
        else -> message
    }
    AlertDialog.Builder(context)
        .setTitle(title?: stringResource(id = R.string.alert))
        .setMessage(newMessage)
        .setPositiveButton(stringResource(id = R.string.dismiss)) { dialog, which ->
            onDismiss()
            dialog.dismiss()
        }
        .setCancelable(false)
        .show()
}
