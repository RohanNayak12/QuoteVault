package com.quote.vault.repository

import com.quote.vault.model.Collection
import com.quote.vault.model.Quote

interface CollectionRepository {
    /**
     * Fetches all collections for the current user.
     */
    suspend fun getCollections(): List<Collection>

    /**
     * Fetches a single collection by ID.
     */
    suspend fun getCollectionById(collectionId: Long): Collection?

    /**
     * Creates a new collection for the current user.
     */
    suspend fun createCollection(name: String, description: String? = null): Collection?

    /**
     * Updates an existing collection.
     */
    suspend fun updateCollection(collectionId: Long, name: String, description: String?)

    /**
     * Deletes a collection.
     */
    suspend fun deleteCollection(collectionId: Long)

    /**
     * Adds a quote to a specific collection.
     */
    suspend fun addQuoteToCollection(collectionId: Long, quoteId: Long)

    /**
     * Removes a quote from a collection.
     */
    suspend fun removeQuoteFromCollection(collectionId: Long, quoteId: Long)

    /**
     * Fetches all quotes within a specific collection.
     */
    suspend fun getQuotesForCollection(collectionId: Long): List<Quote>
}
