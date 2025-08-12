package com.example.project12rma.user

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserProfileViewModel @Inject constructor(
    private val repository: UserRepo
) : ViewModel() {
    private val _state = MutableStateFlow(UserProfileState())
    val state: StateFlow<UserProfileState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.userProfileFlow.collectLatest { profile ->
                val pro = profile != null
                _state.update { it.copy(userProfile = profile, isProfileCreated = pro) }
            }
        }
    }
    fun onFullNameChange(newValue: String) {
        _state.update { it.copy(fullName = newValue) }
    }

    fun onNicknameChange(newValue: String) {
        _state.update { it.copy(nickname = newValue) }
    }

    fun onEmailChange(newValue: String) {
        _state.update { it.copy(email = newValue) }
    }
    fun saveProfile() {
        if (!isValidInput()) return
        viewModelScope.launch {
            val profile = UserProfile(state.value.fullName, state.value.nickname, state.value.email)
            repository.saveUserProfile(profile)
        }
    }
    private fun isValidInput(): Boolean {
        val s = state.value
        return s.nickname.matches(Regex("^[a-zA-Z0-9_]+$")) &&
                Patterns.EMAIL_ADDRESS.matcher(s.email).matches()
    }
    fun logout() {
        viewModelScope.launch {
            repository.clearUserProfile()
        }
    }
}



data class UserProfileState(
    val fullName: String = "",
    val nickname: String = "",
    val email: String = "",
    val userProfile: UserProfile? = null,
    val isProfileCreated: Boolean = false
)