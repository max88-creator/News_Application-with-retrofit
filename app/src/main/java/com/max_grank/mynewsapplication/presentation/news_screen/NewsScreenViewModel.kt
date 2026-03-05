package com.max_grank.mynewsapplication.presentation.news_screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.max_grank.mynewsapplication.domain.model.Article
import com.max_grank.mynewsapplication.domain.repository.NewsRepository
import com.max_grank.mynewsapplication.utils.Resources
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewsScreenViewModel @Inject constructor(
    private val newsRepository: NewsRepository
): ViewModel() {
    var articles by mutableStateOf<List<Article>>(emptyList())

    init {
        getNewsArticles(category = "general")
    }

    private fun getNewsArticles(category: String) {
        viewModelScope.launch {
            val result = newsRepository.getTopHeadLines(category = category)
            when(result) {
                is Resources.Success -> {
                    articles = result.data ?: emptyList()
                }
                is Resources.Error -> {

                }
            }
        }
    }
}