package com.quote.vault.repository

import io.github.jan.supabase.auth.status.SessionStatus
import io.github.jan.supabase.auth.user.UserInfo
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    /**
     * A flow that emits the current user's session status.
     */
    val sessionStatus: Flow<SessionStatus>

    /**
     * Gets the current user info if authenticated.
     */
    suspend fun getCurrentUser(): UserInfo?

    /**
     * Signs up a new user with the given email and password.
     */
    suspend fun signUp(email: String, password: String): Result<Unit>

    /**
     * Signs in an existing user with the given email and password.
     */
    suspend fun signIn(email: String, password: String): Result<Unit>

    /**
     * Signs out the current user.
     */
    suspend fun signOut()

    /**
     * Sends a password reset email.
     */
    suspend fun resetPassword(email: String): Result<Unit>

    /**
     * Checks if a user is currently authenticated.
     */
    fun isAuthenticated(): Boolean
}