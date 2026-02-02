package com.autodemo.basecomposeapp.domain.usecase

import com.autodemo.basecomposeapp.core.network.ApiResult
import com.autodemo.basecomposeapp.domain.model.Item
import com.autodemo.basecomposeapp.domain.repository.ItemRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetItemsUseCase @Inject constructor(
    private val repository: ItemRepository
) {
    operator fun invoke(): Flow<ApiResult<List<Item>>> {
        return repository.getItems()
    }
}
