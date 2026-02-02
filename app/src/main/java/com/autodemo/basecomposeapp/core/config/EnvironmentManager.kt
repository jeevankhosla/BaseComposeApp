package com.autodemo.basecomposeapp.core.config

import com.autodemo.basecomposeapp.BuildConfig
import javax.inject.Inject
import javax.inject.Singleton


data class AppEnvironment(
    val baseUrl: String,
    val envName: String,
    val enableLogging: Boolean
)

@Singleton
class EnvironmentManager @Inject constructor() {

    val environment: AppEnvironment by lazy {
        AppEnvironment(
            baseUrl = BuildConfig.BASE_URL,
            envName = BuildConfig.ENV_NAME,
            enableLogging = BuildConfig.ENABLE_LOGGING
        )
    }

    fun baseUrl() = environment.baseUrl
    fun isLoggingEnabled() = environment.enableLogging
    fun envName() = environment.envName
}