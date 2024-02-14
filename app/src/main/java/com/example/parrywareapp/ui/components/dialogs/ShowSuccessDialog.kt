package com.example.parrywareapp.ui.components.dialogs

import android.app.AlertDialog
import android.content.Context
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.runtime.Composable
import com.example.parrywareapp.R

@Composable
fun ShowSuccessDialog(message: String, context: Context, onDismiss: () -> Unit, title: String? = null){

  AlertDialog.Builder(context)
    .setTitle(title?:"SUCCESS")
    .setMessage(message)
    .setPositiveButton("OK") { dialog, which ->
      onDismiss()
      dialog.dismiss()
    }
    .setCancelable(false)
    .show()
}
