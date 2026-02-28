package com.autodemo.basecomposeapp.ui.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autodemo.basecomposeapp.core.dispatchers.DispatcherProvider
import com.autodemo.basecomposeapp.core.network.ApiResult
import com.autodemo.basecomposeapp.core.ui.UiState
import com.autodemo.basecomposeapp.domain.usecase.auth.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val dispatchers: DispatcherProvider
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.OnEmailChanged -> {
                _state.update { it.copy(email = event.email) }
            }
            is LoginEvent.OnPasswordChanged -> {
                _state.update { it.copy(password = event.password) }
            }
            LoginEvent.OnLoginClick -> {
                login()
            }
        }
    }

    private fun login() {
        val email = _state.value.email
        val password = _state.value.password

        // Basic validation
        if (email.isBlank() || password.isBlank()) {
            _state.update { it.copy(uiState = UiState.Error("Email and Password cannot be empty")) }
            return
        }

        loginUseCase(email, password)
            .onEach { result ->
                when (result) {
                    is ApiResult.Loading -> {
                        _state.update { it.copy(uiState = UiState.Loading) }
                    }
                    is ApiResult.Success -> {
                        _state.update { it.copy(uiState = UiState.Success) }
                        // Handle navigation to Home or dashboard
                    }
                    is ApiResult.Error -> {
                         _state.update {
                            it.copy(
                                uiState = UiState.Error(result.exception.message ?: "Login Failed")
                            )
                        }
                    }
                }
            }
            .flowOn(dispatchers.io)
            .launchIn(viewModelScope)
    }
}
