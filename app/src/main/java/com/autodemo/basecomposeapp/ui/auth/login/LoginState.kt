package com.autodemo.basecomposeapp.ui.auth.login

import com.autodemo.basecomposeapp.core.ui.UiState

data class LoginState(
    val email: String = "",
    val  password: String = "",
    val uiState: UiState = UiState.Success
)
