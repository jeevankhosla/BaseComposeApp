package com.autodemo.basecomposeapp.di

import com.autodemo.basecomposeapp.data.repository.AuthRepositoryImpl
import com.autodemo.basecomposeapp.domain.repository.AuthRepository
import com.autodemo.basecomposeapp.domain.usecase.auth.LoginUseCase
import com.autodemo.basecomposeapp.domain.usecase.auth.RegisterUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AuthModule {

    @Provides
    @Singleton
    fun provideAuthRepository(
        // api: AuthApi // Add API dependency here
    ): AuthRepository {
        return AuthRepositoryImpl()
    }

    @Provides
    @Singleton
    fun provideLoginUseCase(repository: AuthRepository): LoginUseCase {
        return LoginUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideRegisterUseCase(repository: AuthRepository): RegisterUseCase {
        return RegisterUseCase(repository)
    }
}
