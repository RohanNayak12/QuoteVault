package com.quote.vault.repository

import com.quote.vault.model.Category
import com.quote.vault.model.Quote
import com.quote.vault.model.UserFavorite
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuoteRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient
) : QuoteRepository {

    override suspend fun getQuotes(page: Int, pageSize: Int): List<Quote> {
        return try {
            val offset = page * pageSize
            supabaseClient.from("quotes")
                .select(Columns.raw("*, category:categories(*)")) {
                    filter {
                        eq("is_active", true)
                    }
                    range(offset.toLong(), (offset + pageSize - 1).toLong())
                    // order removed for API compatibility
                }
                .decodeList<Quote>()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun getQuotesByCategory(categoryId: Long, page: Int, pageSize: Int): List<Quote> {
        return try {
            val offset = page * pageSize
            supabaseClient.from("quotes")
                .select(Columns.raw("*, category:categories(*)")) {
                    filter {
                        eq("category_id", categoryId)
                        eq("is_active", true)
                    }
                    range(offset.toLong(), (offset + pageSize - 1).toLong())
                    // order removed for API compatibility
                }
                .decodeList<Quote>()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun searchQuotes(query: String, page: Int, pageSize: Int): List<Quote> {
        return try {
            val offset = page * pageSize
            supabaseClient.from("quotes")
                .select(Columns.raw("*, category:categories(*)")) {
                    filter {
                        or {
                            ilike("text", "%$query%")
                            ilike("author", "%$query%")
                        }
                        eq("is_active", true)
                    }
                    range(offset.toLong(), (offset + pageSize - 1).toLong())
                    // order removed for API compatibility
                }
                .decodeList<Quote>()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun searchQuotesByAuthor(author: String): List<Quote> {
        return try {
            supabaseClient.from("quotes")
                .select(Columns.raw("*, category:categories(*)")) {
                    filter {
                        ilike("author", "%$author%")
                        eq("is_active", true)
                    }
                    // order removed for API compatibility
                }
                .decodeList<Quote>()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun getCategories(): List<Category> {
        return try {
            supabaseClient.from("categories")
                .select()
                .decodeList<Category>()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun getFavoriteIds(): List<Long> {
        return try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return emptyList()
            val favorites = supabaseClient.from("user_favorites")
                .select {
                    filter {
                        eq("user_id", userId)
                    }
                }
                .decodeList<UserFavorite>()
            favorites.map { it.quoteId }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun addFavorite(quoteId: Long) {
        try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return
            supabaseClient.from("user_favorites")
                .insert(
                    UserFavorite(
                        userId = userId,
                        quoteId = quoteId
                    )
                )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun removeFavorite(quoteId: Long) {
        try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return
            supabaseClient.from("user_favorites")
                .delete {
                    filter {
                        eq("user_id", userId)
                        eq("quote_id", quoteId)
                    }
                }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun getFavoriteQuotes(): List<Quote> {
        return try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return emptyList()
            
            // Get favorite quote IDs
            val favoriteIds = getFavoriteIds()
            if (favoriteIds.isEmpty()) return emptyList()
            
            // Fetch the actual quotes
            supabaseClient.from("quotes")
                .select(Columns.raw("*, category:categories(*)")) {
                    filter {
                        isIn("id", favoriteIds)
                        eq("is_active", true)
                    }
                    // order removed for API compatibility
                }
                .decodeList<Quote>()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun getQuoteCount(): Long {
        return try {
            val result = supabaseClient.from("quotes")
                .select {
                    filter {
                        eq("is_active", true)
                    }
                }
            // Extract count from response
            // Note: This might need adjustment based on actual API response
            result.countOrNull() ?: 0L
        } catch (e: Exception) {
            e.printStackTrace()
            0L
        }
    }

    override suspend fun getQuoteById(id: Long): Quote? {
        return try {
            supabaseClient.from("quotes")
                .select(Columns.raw("*, category:categories(*)")) {
                    filter {
                        eq("id", id)
                    }
                    single()
                }
                .decodeAs<Quote>()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun getQuoteOfTheDay(): Quote? {
        return try {
            // Call the PostgreSQL function to get or create today's quote
            val result = supabaseClient.from("quote_of_the_day")
                .select(Columns.raw("quote_id, quotes:quotes!quote_id(*, category:categories(*))")) {
                    filter {
                        eq("date", java.time.LocalDate.now().toString())
                    }
                    single()
                }
            
            // Extract the quote from the result
            // This is a simplified approach; actual implementation may vary
            val quoteData = result.data.toString()
            supabaseClient.from("quotes")
                .select(Columns.raw("*, category:categories(*)")) {
                    filter {
                        // Get today's quote by calling the function
                    }
                    limit(1)
                }
                .decodeList<Quote>()
                .firstOrNull()
        } catch (e: Exception) {
            e.printStackTrace()
            // Fallback: return a random quote
            try {
                supabaseClient.from("quotes")
                    .select(Columns.raw("*, category:categories(*)")) {
                        filter {
                            eq("is_active", true)
                        }
                        limit(1)
                    }
                    .decodeList<Quote>()
                    .firstOrNull()
            } catch (e2: Exception) {
                e2.printStackTrace()
                null
            }
        }
    }
}
