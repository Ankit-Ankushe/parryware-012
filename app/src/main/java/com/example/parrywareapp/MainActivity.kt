package com.example.parrywareapp

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.parrywareapp.ui.components.ShowLoader
import com.example.parrywareapp.ui.screens.AppScreen
import com.example.parrywareapp.ui.theme.ParrywareAppTheme
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import kotlinx.coroutines.flow.collect
import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.*

class MainActivity : ComponentActivity() {
    val loading : () -> MutableState<Boolean> =  { mutableStateOf(false) }
    @RequiresApi(Build.VERSION_CODES.O)
    override fun attachBaseContext(newBase: Context) {
        if(readFromCache(newBase,"lang.txt") == "Hindi"){
            super.attachBaseContext(updateBaseContextLocale(newBase,"hi"))
        }else{
            writeToCache(newBase,"lang.txt","English")
            super.attachBaseContext(updateBaseContextLocale(newBase,"en"))
        }
    }

    private fun updateBaseContextLocale(context: Context,lang : String): Context {
        val locale = Locale(lang) // Set your desired locale
        Locale.setDefault(locale)
        val configuration = Configuration()
        configuration.setLocale(locale)
        return context.createConfigurationContext(configuration)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ParrywareAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    AppScreen(this@MainActivity)
                }
            }
        }
    }
}

fun writeToCache(context:Context,fileName:String,content:String){
    val f = File(context.cacheDir,fileName)
    if(!f.exists()){
        f.createNewFile()
    }
    val fileWriter = BufferedWriter(FileOutputStream(f).bufferedWriter())
    fileWriter.write(content)
    fileWriter.close()
}
fun readFromCache(context: Context,fileName: String):String{
    val data:StringBuffer = StringBuffer()
    val f = File(context.cacheDir,fileName)
    if(f.exists()){
        val fileReader = BufferedReader(FileInputStream(f).bufferedReader())
        var line = fileReader.readLine()
        while (line !== null){
            data.append(line)
            line = fileReader.readLine()
        }
        fileReader.close()
    }else{
        return "file not exist"
    }
    return data.toString()
}
