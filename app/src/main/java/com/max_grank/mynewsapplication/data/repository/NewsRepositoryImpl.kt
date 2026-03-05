package com.max_grank.mynewsapplication.data.repository

import com.max_grank.mynewsapplication.data.remote.NewsApi
import com.max_grank.mynewsapplication.domain.model.Article
import com.max_grank.mynewsapplication.domain.repository.NewsRepository
import com.max_grank.mynewsapplication.utils.Resources

class NewsRepositoryImpl(
    private val newsApi: NewsApi
): NewsRepository {
    override suspend fun getTopHeadLines(category: String): Resources<List<Article>> {
return try {
    val response = newsApi.getBreakingNews(category = category)
    Resources.Success(response.articles)
}catch (e: Exception) {
    Resources.Error(message = "Failed to fetch news ${e.message}")
}
    }
}