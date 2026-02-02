package com.autodemo.basecomposeapp.ui.home

import com.autodemo.basecomposeapp.core.ui.UiEvent

sealed interface HomeEvent : UiEvent {
    data object Retry : HomeEvent
    data class OnItemClick(val itemId: Int) : HomeEvent
}
