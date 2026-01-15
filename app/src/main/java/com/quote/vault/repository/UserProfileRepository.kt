package com.quote.vault.repository

import com.quote.vault.model.UserProfile

interface UserProfileRepository {
    /**
     * Gets the current user's profile.
     */
    suspend fun getUserProfile(): UserProfile?

    /**
     * Updates the user's profile.
     */
    suspend fun updateUserProfile(
        displayName: String? = null,
        avatarUrl: String? = null,
        bio: String? = null,
        themePreference: String? = null,
        fontSize: String? = null,
        notificationTime: String? = null,
        notificationsEnabled: Boolean? = null
    )

    /**
     * Creates a user profile (usually called after signup).
     */
    suspend fun createUserProfile(userId: String, displayName: String?, avatarUrl: String?)
}
