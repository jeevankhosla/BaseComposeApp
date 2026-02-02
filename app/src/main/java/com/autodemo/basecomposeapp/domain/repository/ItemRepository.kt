package com.autodemo.basecomposeapp.domain.repository

import com.autodemo.basecomposeapp.core.network.ApiResult
import com.autodemo.basecomposeapp.domain.model.Item
import kotlinx.coroutines.flow.Flow

interface ItemRepository {
    fun getItems(): Flow<ApiResult<List<Item>>>
}
