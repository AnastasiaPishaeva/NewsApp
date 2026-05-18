package com.example.newsclient.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsclient.data.model.Article
import com.example.newsclient.data.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    private val repository = NewsRepository()

    var articles by mutableStateOf<List<Article>>(emptyList())
        private set

    init {
        loadNews()
    }

    private fun loadNews() {

        viewModelScope.launch {

            try {
                articles = repository.getNews(
                    "6d46460fbc424513984e668439481fc2"
                )

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}