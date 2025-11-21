package com.example.foro.viewmodel

import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foro.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.foro.App
import com.example.foro.database.AppDatabase
import kotlinx.coroutines.flow.map



class AuthViewModel : ViewModel() {

    // Crear repositorio dentro del ViewModel
    private val repository: UserRepository by lazy {
        UserRepository(AppDatabase.getInstance(App.context).userDao())
    }

    private val Context.dataStore by preferencesDataStore(name = "user_prefs")

    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState

    private val USER_ID_KEY = stringPreferencesKey("user_id")
    private val USER_EMAIL_KEY = stringPreferencesKey("user_email")

    fun getCurrentUser(context: Context) = context.dataStore.data
        .map { prefs ->
            val id = prefs[USER_ID_KEY]
            val email = prefs[USER_EMAIL_KEY]
            id to email
        }

    fun getUsernameById(userId: Int, onResult: (String?) -> Unit) {
        viewModelScope.launch {
            val user = repository.getUserById(userId)
            onResult(user?.username)
        }
    }

    suspend fun saveUser(context: Context, userId: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[USER_ID_KEY] = userId
            prefs[USER_EMAIL_KEY] = email
        }
    }

    suspend fun clearUser(context: Context) {
        context.dataStore.edit { it.clear() }
    }

    fun register(username: String, email: String, password: String, isA: Boolean) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, errorMessage = null)
            val result = repository.registerUser(username, email, password, isA)
            result.onSuccess {
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    isLoggedIn = true
                )
            }.onFailure { e ->
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                )
            }
        }
    }

    fun login(context: Context, email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState(isLoading = true)
            try {
                val result = repository.loginUser(email, password)
                result.onSuccess { user ->
                    saveUser(context, user.id.toString(), user.email)
                    _authState.value = AuthState(isLoggedIn = true)
                }.onFailure { e ->
                    _authState.value = AuthState(errorMessage = e.message)
                }
            } catch (e: Exception) {
                _authState.value = AuthState(errorMessage = e.message)
            }
        }
    }

    fun logout() {
        _authState.value = AuthState()
    }

    fun clearError() {
        _authState.value = _authState.value.copy(errorMessage = null)
    }
}
