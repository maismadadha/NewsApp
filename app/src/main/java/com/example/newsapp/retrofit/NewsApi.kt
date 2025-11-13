package com.example.newsapp.retrofit

import com.example.newsapp.pojo.NewsResponse
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query

interface NewsApi {

    @GET("everything")
    fun getNews(
        @Query("q") q: String,
        @Query("apiKey") apiKey: String
    ): Call<NewsResponse>

//    @Multipart
//    @POST("app/login-user")
//    fun login(
//        @Part("phone") phone: RequestBody,
//    ): Call<>
}