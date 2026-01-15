package com.quote.vault.repository

import com.quote.vault.model.UserProfile
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserProfileRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient
) : UserProfileRepository {

    override suspend fun getUserProfile(): UserProfile? {
        return try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return null
            supabaseClient.from("user_profiles")
                .select {
                    filter {
                        eq("id", userId)
                    }
                    single()
                }
                .decodeAs<UserProfile>()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun updateUserProfile(
        displayName: String?,
        avatarUrl: String?,
        bio: String?,
        themePreference: String?,
        fontSize: String?,
        notificationTime: String?,
        notificationsEnabled: Boolean?
    ) {
        try {
            val userId = supabaseClient.auth.currentUserOrNull()?.id ?: return
            
            val updates = mutableMapOf<String, Any?>()
            displayName?.let { updates["display_name"] = it }
            avatarUrl?.let { updates["avatar_url"] = it }
            bio?.let { updates["bio"] = it }
            themePreference?.let { updates["theme_preference"] = it }
            fontSize?.let { updates["font_size"] = it }
            notificationTime?.let { updates["notification_time"] = it }
            notificationsEnabled?.let { updates["notifications_enabled"] = it }

            if (updates.isNotEmpty()) {
                supabaseClient.from("user_profiles")
                    .update(updates) {
                        filter {
                            eq("id", userId)
                        }
                    }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun createUserProfile(userId: String, displayName: String?, avatarUrl: String?) {
        try {
            val profile = UserProfile(
                id = userId,
                displayName = displayName,
                avatarUrl = avatarUrl
            )
            supabaseClient.from("user_profiles")
                .insert(profile)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
