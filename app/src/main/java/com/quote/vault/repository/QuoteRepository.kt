package com.quote.vault.repository

import com.quote.vault.model.Category
import com.quote.vault.model.Quote

interface QuoteRepository {

    suspend fun getQuotes(page: Int, pageSize: Int = 20): List<Quote>

    suspend fun getQuotesByCategory(categoryId: Long, page: Int, pageSize: Int = 20): List<Quote>

    suspend fun searchQuotes(query: String, page: Int, pageSize: Int = 20): List<Quote>

    suspend fun searchQuotesByAuthor(author: String): List<Quote>

    suspend fun getCategories(): List<Category>

    suspend fun getFavoriteIds(): List<Long>

    suspend fun addFavorite(quoteId: Long)

    suspend fun removeFavorite(quoteId: Long)

    suspend fun getFavoriteQuotes(): List<Quote>

    suspend fun getQuoteCount(): Long

    suspend fun getQuoteById(id: Long): Quote?

    suspend fun getQuoteOfTheDay(): Quote?
}
