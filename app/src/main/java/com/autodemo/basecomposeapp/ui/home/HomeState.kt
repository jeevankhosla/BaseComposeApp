package com.autodemo.basecomposeapp.ui.home

import com.autodemo.basecomposeapp.core.ui.UiState
import com.autodemo.basecomposeapp.domain.model.Item
import javax.annotation.concurrent.Immutable

@Immutable
data class HomeState(
    val uiState: UiState = UiState.Loading,
    val items: List<Item> = emptyList()
)
