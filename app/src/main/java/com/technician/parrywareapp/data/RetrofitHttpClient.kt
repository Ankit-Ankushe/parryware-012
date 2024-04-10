package com.technician.parrywareapp.data

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

class AuthInterceptor(private val token: String, private val userId: String) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .addHeader("Authentication-Token", "$token")
            .addHeader("userId","$userId")
            .build()
        return chain.proceed(request)
    }
}

object RetrofitHttpClient{


    val instance : Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("http://appapi.parrywareccc.com//")
//            .baseUrl("https://3.110.3.72/maintenanceapi//")
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
            .build()
    }
    val fileUploadInstance : Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("http://appapi.parrywareccc.com/api/StoreUploadImages/UploadFile")
            .build()
            .create()
    }
}