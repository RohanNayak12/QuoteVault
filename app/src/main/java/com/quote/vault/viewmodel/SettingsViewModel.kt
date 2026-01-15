package com.quote.vault.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.quote.vault.model.UserProfile
import com.quote.vault.repository.AuthRepository
import com.quote.vault.repository.UserProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsState(
    val userProfile: UserProfile? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userProfileRepository: UserProfileRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SettingsState())
    val state = _state.asStateFlow()

    init {
        loadUserProfile()
    }

    private fun loadUserProfile() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val profile = userProfileRepository.getUserProfile()
                _state.value = _state.value.copy(
                    userProfile = profile,
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }

    fun updateTheme(theme: String) {
        viewModelScope.launch {
            try {
                userProfileRepository.updateUserProfile(themePreference = theme)
                loadUserProfile()
                _state.value = _state.value.copy(successMessage = "Theme updated")
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message)
            }
        }
    }

    fun updateFontSize(fontSize: String) {
        viewModelScope.launch {
            try {
                userProfileRepository.updateUserProfile(fontSize = fontSize)
                loadUserProfile()
                _state.value = _state.value.copy(successMessage = "Font size updated")
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message)
            }
        }
    }

    fun updateNotificationTime(time: String) {
        viewModelScope.launch {
            try {
                userProfileRepository.updateUserProfile(notificationTime = time)
                loadUserProfile()
                _state.value = _state.value.copy(successMessage = "Notification time updated")
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message)
            }
        }
    }

    fun updateNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            try {
                userProfileRepository.updateUserProfile(notificationsEnabled = enabled)
                loadUserProfile()
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message)
            }
        }
    }

    fun updateUserProfile(displayName: String, bio: String) {
        viewModelScope.launch {
            try {
                userProfileRepository.updateUserProfile(
                    displayName = displayName,
                    bio = bio
                )
                loadUserProfile()
                _state.value = _state.value.copy(successMessage = "Profile updated")
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message)
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authRepository.signOut()
        }
    }

    fun clearMessages() {
        _state.value = _state.value.copy(error = null, successMessage = null)
    }
}
