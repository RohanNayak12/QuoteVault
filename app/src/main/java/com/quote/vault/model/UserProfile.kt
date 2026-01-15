package com.quote.vault.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserProfile(
    val id: String,
    @SerialName("display_name")
    val displayName: String? = null,
    @SerialName("avatar_url")
    val avatarUrl: String? = null,
    val bio: String? = null,
    @SerialName("theme_preference")
    val themePreference: String = "system", // 'light', 'dark', 'system'
    @SerialName("font_size")
    val fontSize: String = "medium", // 'small', 'medium', 'large'
    @SerialName("notification_time")
    val notificationTime: String = "09:00:00",
    @SerialName("notifications_enabled")
    val notificationsEnabled: Boolean = true,
    @SerialName("created_at")
    val createdAt: String? = null,
    @SerialName("updated_at")
    val updatedAt: String? = null
)

@Serializable
data class UserFavorite(
    val id: Long? = null,
    @SerialName("user_id")
    val userId: String,
    @SerialName("quote_id")
    val quoteId: Long,
    @SerialName("created_at")
    val createdAt: String? = null
)
