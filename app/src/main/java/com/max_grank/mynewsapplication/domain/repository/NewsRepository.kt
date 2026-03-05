package com.max_grank.mynewsapplication.domain.repository

import com.max_grank.mynewsapplication.domain.model.Article
import com.max_grank.mynewsapplication.utils.Resources

interface NewsRepository {

    suspend fun getTopHeadLines(
        category: String
    ): Resources<List<Article>>
}