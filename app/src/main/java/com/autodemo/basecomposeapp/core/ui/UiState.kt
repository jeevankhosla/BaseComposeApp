package com.autodemo.basecomposeapp.core.ui

import androidx.compose.runtime.Immutable

@Immutable
sealed interface UiState {
    data object Loading : UiState
    data object Success : UiState
    data class Error(val message: String) : UiState
}
