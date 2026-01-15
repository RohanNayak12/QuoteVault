package com.quote.vault.ui.state

import com.quote.vault.model.Category
import com.quote.vault.model.Collection
import com.quote.vault.model.Quote

data class HomeState(
    val quotes: List<Quote> = emptyList(),
    val categories: List<Category> = emptyList(),
    val selectedCategoryId: Long? = null,
    val quoteOfTheDay: Quote? = null,
    val favoriteQuoteIds: Set<Long> = emptySet(),
    val collections: List<Collection> = emptyList(),
    val page: Int = 0,
    val isLoading: Boolean = false,
    val endOfListReached: Boolean = false,
    val error: String? = null,
    val isCollectionDialogVisible: Boolean = false,
    val selectedQuote: Quote? = null,
    val shareableQuote: Quote? = null,
    val searchQuery: String = "",
    val isSearchActive: Boolean = false
)
