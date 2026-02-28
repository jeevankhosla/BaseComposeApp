package com.autodemo.basecomposeapp.data.repository

import com.autodemo.basecomposeapp.core.network.ApiResult
import com.autodemo.basecomposeapp.data.remote.dto.auth.AuthResponseDto
import com.autodemo.basecomposeapp.domain.model.User
import com.autodemo.basecomposeapp.domain.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    // private val api: AuthApi // Inject API here when available
) : AuthRepository {

    override fun login(email: String, password: String): Flow<ApiResult<User>> = flow {
        emit(ApiResult.Loading)
        delay(1000) // Simulate network delay
        if (email == "error@test.com") {
             emit(ApiResult.Error(Exception("Invalid Credentials")))
        } else {
             val mockUser = AuthResponseDto(
                id = "1",
                email = email,
                name = "Test User",
                token = "mock_token"
            ).toUser()
            emit(ApiResult.Success(mockUser))
        }
    }

    override fun register(email: String, password: String, name: String): Flow<ApiResult<User>> = flow {
         emit(ApiResult.Loading)
        delay(1000) // Simulate network delay
         if (email == "error@test.com") {
             emit(ApiResult.Error(Exception("Email already exists")))
        } else {
             val mockUser = AuthResponseDto(
                id = "1",
                email = email,
                name = name,
                token = "mock_token"
            ).toUser()
            emit(ApiResult.Success(mockUser))
        }
    }
}
