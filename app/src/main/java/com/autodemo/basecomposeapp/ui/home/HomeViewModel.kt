package com.autodemo.basecomposeapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autodemo.basecomposeapp.core.dispatchers.DispatcherProvider
import com.autodemo.basecomposeapp.core.network.ApiResult
import com.autodemo.basecomposeapp.core.ui.UiState
import com.autodemo.basecomposeapp.domain.usecase.GetItemsUseCase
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
class HomeViewModel @Inject constructor(
    private val getItemsUseCase: GetItemsUseCase,
    private val dispatchers: DispatcherProvider
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    init {
        getItems()
    }

    fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.Retry -> getItems()
            is HomeEvent.OnItemClick -> {
                // Handle item click
            }
        }
    }

    private fun getItems() {
        getItemsUseCase()
            .onEach { result ->
                when (result) {
                    is ApiResult.Error -> {
                        _state.update {
                            it.copy(
                                uiState = UiState.Error(result.exception.message ?: "Unknown Error")
                            )
                        }
                    }
                    ApiResult.Loading -> {
                        _state.update { it.copy(uiState = UiState.Loading) }
                    }
                    is ApiResult.Success -> {
                        _state.update {
                            it.copy(
                                uiState = UiState.Success,
                                items = result.data
                            )
                        }
                    }
                }
            }
            .flowOn(dispatchers.main)
            .launchIn(viewModelScope)
    }
}
