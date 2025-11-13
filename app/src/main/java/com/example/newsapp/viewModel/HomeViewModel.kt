package com.example.newsapp.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.newsapp.pojo.Article
import com.example.newsapp.pojo.NewsResponse
import com.example.newsapp.retrofit.NewsApi
import com.example.newsapp.retrofit.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeViewModel(): ViewModel() {
    private val newsLiveData = MutableLiveData<NewsResponse>()

    fun getNews(type: String) {
        RetrofitInstance.api.getNews(
            q=type,
//            sortBy = "publishedAt",
//            from = "2025-07-19",
            apiKey = "dc85555bb5d14e48b9145dd3f798a5fd").enqueue(object: Callback<NewsResponse>{
            override fun onResponse(call: Call<NewsResponse>, response: Response<NewsResponse>) {
                if (response.body() != null) {
                    newsLiveData.value = response.body()
                    Log.d("not empty" , response.toString())
                }
                else {
                    Log.d("empty" , response.toString())
                    return
                }
            }

            override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
              Log.d("HomeViewModel", t.message.toString())
            }
        })


    }
    fun observeNewsLiveData(): LiveData<NewsResponse>{
        return newsLiveData
    }
//    getNews("tesla")
}