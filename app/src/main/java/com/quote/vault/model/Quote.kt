package com.quote.vault.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Quote(
    val id: Long,
    val text: String,
    val author: String? = null,
    @SerialName("category_id")
    val categoryId: Long? = null,
    // This field will be populated by Supabase based on the foreign key relationship
    val category: Category? = null,
    @SerialName("created_at")
    val createdAt: String? = null,
    @SerialName("is_active")
    val isActive: Boolean = true
)

@Serializable
data class Category(
    val id: Long,
    val name: String,
    val description: String? = null,
    val icon: String? = null
)
