package com.autodemo.basecomposeapp.ui.auth.register

sealed class RegisterEvent {
    data class OnNameChanged(val name: String) : RegisterEvent()
    data class OnEmailChanged(val email: String) : RegisterEvent()
    data class OnPasswordChanged(val password: String) : RegisterEvent()
    data object OnRegisterClick : RegisterEvent()
    data object OnLoginClick : RegisterEvent()
}
