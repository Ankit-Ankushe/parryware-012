package com.example.parrywareapp.ui.components
import android.app.AlertDialog
import android.content.Context
import androidx.compose.runtime.Composable

@Composable
fun ShowAlertDialog(message: String, context: Context, onDismiss: () -> Unit, title: String? = null){

    AlertDialog.Builder(context)
        .setTitle(title?:"ALERT")
        .setMessage(message)
        .setPositiveButton("DISMISS") { dialog, which ->
            onDismiss()
            dialog.dismiss()
        }
        .setCancelable(false)
        .show()
}
