package com.max_grank.mynewsapplication.data.remote

import com.max_grank.mynewsapplication.domain.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {


    //https://newsapi.org/v2/top-headlines?country=us&apiKey=a1cd0a9ec19b48f59932e2518131684a

    @GET("top-headlines")
    suspend fun getBreakingNews(
        @Query("category") category: String,
        @Query("country") country: String = "us",
        @Query("apiKey") apiKey: String = API_KEY
    ): NewsResponse

    companion object {
        const val BASE_URL = "https://newsapi.org/v2/"
        const val API_KEY = "a1cd0a9ec19b48f59932e2518131684a"
    }
}