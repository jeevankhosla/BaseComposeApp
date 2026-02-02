package com.autodemo.basecomposeapp.data.repository

import com.autodemo.basecomposeapp.core.dispatchers.DispatcherProvider
import com.autodemo.basecomposeapp.core.network.ApiResult
import com.autodemo.basecomposeapp.data.mapper.toDomain
import com.autodemo.basecomposeapp.data.remote.dto.ItemDto
import com.autodemo.basecomposeapp.domain.model.Item
import com.autodemo.basecomposeapp.domain.repository.ItemRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class ItemRepositoryImpl @Inject constructor(
    private val dispatchers: DispatcherProvider
) : ItemRepository {

    override fun getItems(): Flow<ApiResult<List<Item>>> = flow {
        emit(ApiResult.Loading)
        try {
            // Simulate network delay
            delay(2000)
            
            // Fake data source
            val fakeData = listOf(
                ItemDto(1, "Item 1", "Description for Item 1", "https://via.placeholder.com/150"),
                ItemDto(2, "Item 2", "Description for Item 2", "https://via.placeholder.com/150"),
                ItemDto(3, "Item 3", "Description for Item 3", "https://via.placeholder.com/150"),
                ItemDto(4, "Item 4", "Description for Item 4", "https://via.placeholder.com/150"),
            )
            
            emit(ApiResult.Success(fakeData.map { it.toDomain() }))
        } catch (e: Exception) {
            emit(ApiResult.Error(e))
        }
    }.flowOn(dispatchers.io)
}
