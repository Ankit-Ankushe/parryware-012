package com.tech.parrywareapp

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.location.Location
import android.os.Build
import android.os.Bundle
import android.text.style.UpdateAppearance
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.tech.parrywareapp.ui.screens.AppScreen
import com.tech.parrywareapp.ui.theme.ParrywareAppTheme
import com.tech.parrywareapp.ui.viewModel.CustomViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.install.InstallStateUpdatedListener
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.InstallStatus
import com.google.android.play.core.install.model.UpdateAvailability
import com.google.android.play.core.ktx.isFlexibleUpdateAllowed
import com.google.android.play.core.ktx.isImmediateUpdateAllowed
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.*
import java.util.*
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {
    private val viewModel: CustomViewModel by viewModels()

    // For Location
    var location:Location? =null
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private val locationCallback = object : LocationCallback() {
        override fun onLocationResult(locationResult: LocationResult) {

            location= locationResult.lastLocation
            viewModel.updateUserCurrentLocation(location!!)
            Log.d("Got location:", "Latitude: ${location!!.latitude}, Longitude: ${location!!.longitude}")

        }
    }

    //For App update feature
    private lateinit var appUpdateManager: AppUpdateManager
    private val updateType= AppUpdateType.IMMEDIATE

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

        appUpdateManager = AppUpdateManagerFactory.create(applicationContext)
        if(updateType == AppUpdateType.FLEXIBLE){
            appUpdateManager.registerListener(installStateUpdatedListener)
        }
        checkForAppUpdates()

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
    private val installStateUpdatedListener = InstallStateUpdatedListener{state ->
        if(state.installStatus() == InstallStatus.DOWNLOADED){
            Toast.makeText(applicationContext, "Download successful!! Restarting app.",Toast.LENGTH_LONG).show()
            lifecycleScope.launch{
                delay(5.seconds)
                appUpdateManager.completeUpdate()
            }
        }
    }
    private fun checkForAppUpdates(){
        appUpdateManager.appUpdateInfo.addOnSuccessListener {info ->
            val isUpdateAvailable = info.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
            val isUpdateAllowed = when(updateType){
                AppUpdateType.FLEXIBLE -> info.isFlexibleUpdateAllowed
                AppUpdateType.IMMEDIATE -> info.isImmediateUpdateAllowed
                else -> false
            }
            if(isUpdateAvailable && isUpdateAllowed){
                appUpdateManager.startUpdateFlowForResult(
                    info,
                    updateType,
                    this,
                    123
                )
            }
        }
    }

    override fun onResume(){
        super.onResume()
        if(updateType == AppUpdateType.IMMEDIATE){
            appUpdateManager.appUpdateInfo.addOnSuccessListener {info ->
                if(info.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS){
                    appUpdateManager.startUpdateFlowForResult(
                        info,
                        updateType,
                        this,
                        123
                    )
                }
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if(requestCode == 123){
            if(resultCode != RESULT_OK){
                Toast.makeText(this,"Something went wrong updating...",Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onDestroy(){
        super.onDestroy()
        if(updateType == AppUpdateType.FLEXIBLE){
            appUpdateManager.unregisterListener(installStateUpdatedListener)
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
