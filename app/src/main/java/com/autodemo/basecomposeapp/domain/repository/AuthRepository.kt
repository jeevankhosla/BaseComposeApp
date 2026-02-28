package com.autodemo.basecomposeapp.domain.repository

import com.autodemo.basecomposeapp.core.network.ApiResult
import com.autodemo.basecomposeapp.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun login(email: String, password: String): Flow<ApiResult<User>>
    fun register(email: String, password: String, name: String): Flow<ApiResult<User>>
}
