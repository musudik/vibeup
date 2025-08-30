package dev.fkgpt.vibeup.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.fkgpt.vibeup.data.model.Person
import dev.fkgpt.vibeup.data.repository.AuthRepository
import dev.fkgpt.vibeup.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    
    private val _loginState = MutableStateFlow<Resource<Person>?>(null)
    val loginState: StateFlow<Resource<Person>?> = _loginState.asStateFlow()
    
    private val _registerState = MutableStateFlow<Resource<Person>?>(null)
    val registerState: StateFlow<Resource<Person>?> = _registerState.asStateFlow()
    
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()
    
    // Add userState property
    private val _userState = MutableStateFlow<Resource<Person>?>(null)
    val userState: StateFlow<Resource<Person>?> = _userState.asStateFlow()
    
    init {
        checkLoginStatus()
        getCurrentUser()
    }
    
    fun login(username: String, password: String) {
        viewModelScope.launch {
            authRepository.login(username, password).collect { result ->
                _loginState.value = result
                if (result is Resource.Success) {
                    _isLoggedIn.value = true
                    _userState.value = result
                }
            }
        }
    }
    
    fun register(username: String, email: String, password: String, role: String = "PARTICIPANT") {
        viewModelScope.launch {
            authRepository.register(username, email, password, role).collect { result ->
                _registerState.value = result
                if (result is Resource.Success) {
                    _isLoggedIn.value = true
                    _userState.value = result
                }
            }
        }
    }
    
    fun logout() {
        viewModelScope.launch {
            authRepository.logout().collect { result ->
                if (result is Resource.Success) {
                    _isLoggedIn.value = false
                    _loginState.value = null
                    _registerState.value = null
                    _userState.value = null
                }
            }
        }
    }
    
    private fun checkLoginStatus() {
        _isLoggedIn.value = authRepository.isLoggedIn()
    }
    
    private fun getCurrentUser() {
        if (authRepository.isLoggedIn()) {
            viewModelScope.launch {
                authRepository.getCurrentUser().collect { result ->
                    _userState.value = result
                }
            }
        }
    }
    
    fun clearLoginState() {
        _loginState.value = null
    }
    
    fun clearRegisterState() {
        _registerState.value = null
    }
}