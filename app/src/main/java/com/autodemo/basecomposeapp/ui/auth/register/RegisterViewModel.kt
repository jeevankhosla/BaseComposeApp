package com.autodemo.basecomposeapp.ui.auth.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autodemo.basecomposeapp.core.dispatchers.DispatcherProvider
import com.autodemo.basecomposeapp.core.network.ApiResult
import com.autodemo.basecomposeapp.core.ui.UiState
import com.autodemo.basecomposeapp.domain.usecase.auth.RegisterUseCase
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
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val dispatchers: DispatcherProvider
) : ViewModel() {

    private val _state = MutableStateFlow(RegisterState())
    val state: StateFlow<RegisterState> = _state.asStateFlow()

    fun onEvent(event: RegisterEvent) {
        when (event) {
             is RegisterEvent.OnNameChanged -> {
                _state.update { it.copy(name = event.name) }
            }
            is RegisterEvent.OnEmailChanged -> {
                _state.update { it.copy(email = event.email) }
            }
            is RegisterEvent.OnPasswordChanged -> {
                _state.update { it.copy(password = event.password) }
            }
            RegisterEvent.OnRegisterClick -> {
                register()
            }
             RegisterEvent.OnLoginClick -> {
                // Navigate to login screen
            }
        }
    }

    private fun register() {
         val name = _state.value.name
        val email = _state.value.email
        val password = _state.value.password

        // Basic validation
        if (name.isBlank() || email.isBlank() || password.isBlank()) {
            _state.update { it.copy(uiState = UiState.Error("All fields are required")) }
            return
        }

        registerUseCase(email, password, name)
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
                                uiState = UiState.Error(result.exception.message ?: "Registration Failed")
                            )
                        }
                    }
                }
            }
            .flowOn(dispatchers.io)
            .launchIn(viewModelScope)
    }
}
