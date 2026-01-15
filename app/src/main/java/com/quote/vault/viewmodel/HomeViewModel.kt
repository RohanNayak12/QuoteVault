package com.quote.vault.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.quote.vault.model.Quote
import com.quote.vault.repository.CollectionRepository
import com.quote.vault.repository.QuoteRepository
import com.quote.vault.ui.state.HomeState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val quoteRepository: QuoteRepository,
    private val collectionRepository: CollectionRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                // Load categories
                val categories = quoteRepository.getCategories()
                
                // Fetch quote of the day
                val qotd = quoteRepository.getQuoteOfTheDay()
                
                // Load favorites
                val favorites = quoteRepository.getFavoriteIds().toSet()
                
                // Load collections
                val collections = collectionRepository.getCollections()
                
                // Load initial quotes
                val initialQuotes = quoteRepository.getQuotes(page = 0)

                _state.value = _state.value.copy(
                    categories = categories,
                    quoteOfTheDay = qotd,
                    quotes = initialQuotes,
                    favoriteQuoteIds = favorites,
                    collections = collections,
                    page = 1,
                    isLoading = false,
                    endOfListReached = initialQuotes.isEmpty()
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message, isLoading = false)
            }
        }
    }

    fun onCategorySelected(categoryId: Long?) {
        viewModelScope.launch {
            _state.value = _state.value.copy(
                selectedCategoryId = categoryId,
                quotes = emptyList(),
                page = 0,
                endOfListReached = false,
                isLoading = true
            )
            try {
                val quotes = if (categoryId == null) {
                    quoteRepository.getQuotes(page = 0)
                } else {
                    quoteRepository.getQuotesByCategory(categoryId, page = 0)
                }
                _state.value = _state.value.copy(
                    quotes = quotes,
                    page = 1,
                    isLoading = false,
                    endOfListReached = quotes.isEmpty()
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message, isLoading = false)
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _state.value = _state.value.copy(searchQuery = query)
        
        // Debounce search
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300) // Wait for user to stop typing
            performSearch(query)
        }
    }

    private suspend fun performSearch(query: String) {
        if (query.isBlank()) {
            // Reset to all quotes or category filtered
            onCategorySelected(_state.value.selectedCategoryId)
            return
        }

        _state.value = _state.value.copy(isLoading = true, quotes = emptyList())
        try {
            val searchResults = quoteRepository.searchQuotes(query, page = 0)
            _state.value = _state.value.copy(
                quotes = searchResults,
                page = 1,
                isLoading = false,
                endOfListReached = searchResults.isEmpty(),
                isSearchActive = true
            )
        } catch (e: Exception) {
            _state.value = _state.value.copy(error = e.message, isLoading = false)
        }
    }

    fun clearSearch() {
        _state.value = _state.value.copy(
            searchQuery = "",
            isSearchActive = false
        )
        onCategorySelected(_state.value.selectedCategoryId)
    }

    fun refreshQuotes() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                // Refresh favorites
                val favorites = quoteRepository.getFavoriteIds().toSet()
                
                // Refresh collections
                val collections = collectionRepository.getCollections()
                
                // Reload quotes based on current filter
                val quotes = when {
                    _state.value.searchQuery.isNotBlank() -> {
                        quoteRepository.searchQuotes(_state.value.searchQuery, page = 0)
                    }
                    _state.value.selectedCategoryId != null -> {
                        quoteRepository.getQuotesByCategory(_state.value.selectedCategoryId!!, page = 0)
                    }
                    else -> {
                        quoteRepository.getQuotes(page = 0)
                    }
                }

                _state.value = _state.value.copy(
                    quotes = quotes,
                    favoriteQuoteIds = favorites,
                    collections = collections,
                    page = 1,
                    isLoading = false,
                    endOfListReached = quotes.isEmpty()
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message, isLoading = false)
            }
        }
    }

    fun onAddQuoteToCollectionClicked(quote: Quote) {
        _state.value = _state.value.copy(isCollectionDialogVisible = true, selectedQuote = quote)
    }

    fun dismissCollectionDialog() {
        _state.value = _state.value.copy(isCollectionDialogVisible = false, selectedQuote = null)
    }

    fun addSelectedQuoteToCollection(collectionId: Long) {
        viewModelScope.launch {
            val quoteId = _state.value.selectedQuote?.id ?: return@launch
            try {
                collectionRepository.addQuoteToCollection(collectionId, quoteId)
                dismissCollectionDialog()
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message)
            }
        }
    }

    fun onShareClicked(quote: Quote) {
        _state.value = _state.value.copy(shareableQuote = quote)
    }

    fun dismissShareDialog() {
        _state.value = _state.value.copy(shareableQuote = null)
    }

    fun loadNextItems() {
        viewModelScope.launch {
            if (_state.value.isLoading || _state.value.endOfListReached) {
                return@launch
            }
            _state.value = _state.value.copy(isLoading = true)
            try {
                val newQuotes = when {
                    _state.value.searchQuery.isNotBlank() -> {
                        quoteRepository.searchQuotes(_state.value.searchQuery, page = _state.value.page)
                    }
                    _state.value.selectedCategoryId != null -> {
                        quoteRepository.getQuotesByCategory(
                            _state.value.selectedCategoryId!!,
                            page = _state.value.page
                        )
                    }
                    else -> {
                        quoteRepository.getQuotes(page = _state.value.page)
                    }
                }
                
                _state.value = _state.value.copy(
                    quotes = _state.value.quotes + newQuotes,
                    page = _state.value.page + 1,
                    isLoading = false,
                    endOfListReached = newQuotes.isEmpty()
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message, isLoading = false)
            }
        }
    }

    fun toggleFavorite(quoteId: Long) {
        viewModelScope.launch {
            val currentFavorites = _state.value.favoriteQuoteIds
            val isCurrentlyFavorite = quoteId in currentFavorites

            val newFavorites = if (isCurrentlyFavorite) {
                currentFavorites - quoteId
            } else {
                currentFavorites + quoteId
            }
            _state.value = _state.value.copy(favoriteQuoteIds = newFavorites)

            try {
                if (isCurrentlyFavorite) {
                    quoteRepository.removeFavorite(quoteId)
                } else {
                    quoteRepository.addFavorite(quoteId)
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(favoriteQuoteIds = currentFavorites, error = e.message)
            }
        }
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }
}
