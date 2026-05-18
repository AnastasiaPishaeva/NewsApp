package com.example.newsclient.data.repository

import com.example.newsclient.data.api.RetrofitInstance
import com.example.newsclient.data.model.Article

class NewsRepository {

    suspend fun getNews(apiKey: String): List<Article> {

        return RetrofitInstance.api
            .getTopNews(apiKey = apiKey)
            .articles
    }
}