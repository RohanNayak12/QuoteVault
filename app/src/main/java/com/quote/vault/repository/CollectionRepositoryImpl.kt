package com.quote.vault.repository

import com.quote.vault.model.Collection
import com.quote.vault.model.CollectionQuote
import com.quote.vault.model.Quote
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CollectionRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient
) : CollectionRepository {

    override suspend fun getCollections(): List<Collection> {
        return try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return emptyList()
            supabaseClient.from("collections")
                .select {
                    filter {
                        eq("user_id", userId)
                    }
                    // order removed for API compatibility
                }
                .decodeList<Collection>()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun getCollectionById(collectionId: Long): Collection? {
        return try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return null
            supabaseClient.from("collections")
                .select {
                    filter {
                        eq("id", collectionId)
                        eq("user_id", userId)
                    }
                    single()
                }
                .decodeAs<Collection>()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun createCollection(name: String, description: String?): Collection? {
        return try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return null
            val newCollection = Collection(
                userId = userId,
                name = name,
                description = description
            )
            supabaseClient.from("collections")
                .insert(newCollection) {
                    select()
                }
                .decodeSingle<Collection>()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun updateCollection(collectionId: Long, name: String, description: String?) {
        try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return
            supabaseClient.from("collections")
                .update({
                    set("name", name)
                    set("description", description)
                }) {
                    filter {
                        eq("id", collectionId)
                        eq("user_id", userId)
                    }
                }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun deleteCollection(collectionId: Long) {
        try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return
            supabaseClient.from("collections")
                .delete {
                    filter {
                        eq("id", collectionId)
                        eq("user_id", userId)
                    }
                }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun addQuoteToCollection(collectionId: Long, quoteId: Long) {
        try {
            val collectionQuote = CollectionQuote(
                collectionId = collectionId,
                quoteId = quoteId
            )
            supabaseClient.from("collection_quotes")
                .insert(collectionQuote)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun removeQuoteFromCollection(collectionId: Long, quoteId: Long) {
        try {
            supabaseClient.from("collection_quotes")
                .delete {
                    filter {
                        eq("collection_id", collectionId)
                        eq("quote_id", quoteId)
                    }
                }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun getQuotesForCollection(collectionId: Long): List<Quote> {
        return try {
            // First get the quote IDs in this collection
            val collectionQuotes = supabaseClient.from("collection_quotes")
                .select {
                    filter {
                        eq("collection_id", collectionId)
                    }
                    // order removed for API compatibility
                }
                .decodeList<CollectionQuote>()

            val quoteIds = collectionQuotes.map { it.quoteId }
            if (quoteIds.isEmpty()) return emptyList()

            // Then fetch the actual quotes
            supabaseClient.from("quotes")
                .select(Columns.raw("*, category:categories(*)")) {
                    filter {
                        isIn("id", quoteIds)
                    }
                }
                .decodeList<Quote>()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
