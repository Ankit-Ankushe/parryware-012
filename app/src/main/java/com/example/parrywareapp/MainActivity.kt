package com.example.parrywareapp

import android.content.Context
import android.content.res.Configuration
import android.location.Location
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.parrywareapp.ui.components.GetLocation
import com.example.parrywareapp.ui.screens.AppScreen
import com.example.parrywareapp.ui.theme.ParrywareAppTheme
import com.example.parrywareapp.ui.viewModel.CustomViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.*
class MainActivity : ComponentActivity() {
    private val viewModel: CustomViewModel by viewModels()

    var location:Location? =null
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private val locationCallback = object : LocationCallback() {
        override fun onLocationResult(locationResult: LocationResult) {

            location= locationResult.lastLocation
            viewModel.updateUserCurrentLocation(location!!)
            Log.d("Got location:", "Latitude: ${location!!.latitude}, Longitude: ${location!!.longitude}")

        }
    }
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
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        setContent {
            ParrywareAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {

                    AppScreen(this@MainActivity, fusedLocationClient = fusedLocationClient,
                        locationCallback = locationCallback
                    )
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
