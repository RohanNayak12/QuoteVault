package com.quote.vault.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Collection(
    val id: Long? = null,
    @SerialName("user_id")
    val userId: String,
    val name: String,
    val description: String? = null,
    @SerialName("created_at")
    val createdAt: String? = null,
    @SerialName("updated_at")
    val updatedAt: String? = null
)

@Serializable
data class CollectionQuote(
    val id: Long? = null,
    @SerialName("collection_id")
    val collectionId: Long,
    @SerialName("quote_id")
    val quoteId: Long,
    @SerialName("added_at")
    val addedAt: String? = null
)
