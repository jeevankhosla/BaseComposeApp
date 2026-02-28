package com.autodemo.basecomposeapp.ui.auth.register

import com.autodemo.basecomposeapp.core.ui.UiState

data class RegisterState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val uiState: UiState = UiState.Success
)
