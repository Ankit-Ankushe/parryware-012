package com.example.parrywareapp.data

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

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
    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor("eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiIyIiwiaWF0IjoxNjc3OTA0NzI5LCJleHAiOjE2ODY5MDQ3Mjl9.Fa7mqb-psXKsArlLBjCWZaD35VoqU0pxgQvQY7mlHaU", "2"))
        .build()

    val instance : Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("http://appapi.parrywareccc.com/")
//            .baseUrl("https://3.110.3.72/maintenanceapi//")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}