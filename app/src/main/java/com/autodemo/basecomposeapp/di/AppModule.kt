package com.autodemo.basecomposeapp.di

import com.autodemo.basecomposeapp.core.dispatchers.DefaultDispatcherProvider
import com.autodemo.basecomposeapp.core.dispatchers.DispatcherProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindDispatcherProvider(
        defaultDispatcherProvider: DefaultDispatcherProvider
    ): DispatcherProvider
}

@Module
@InstallIn(SingletonComponent::class)
object PreferenceModule
