package com.autodemo.basecomposeapp.domain.usecase.auth

import com.autodemo.basecomposeapp.core.network.ApiResult
import com.autodemo.basecomposeapp.domain.model.User
import com.autodemo.basecomposeapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(email: String, password: String, name: String): Flow<ApiResult<User>> {
        return repository.register(email, password, name)
    }
}
