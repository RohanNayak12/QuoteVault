package com.quote.vault.viewmodel

import androidx.lifecycle.ViewModel
import com.quote.vault.model.Quote
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.jan.supabase.SupabaseClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class QuoteViewModel @Inject constructor(
    private val supabaseClient: SupabaseClient
) : ViewModel() {

    private val _quote = MutableStateFlow(Quote(
        id = 1L,
        text = "The only thing we have to fear is fear itself.",
        author = "Franklin D. Roosevelt"
    ))
    val quote: StateFlow<Quote> = _quote

}
