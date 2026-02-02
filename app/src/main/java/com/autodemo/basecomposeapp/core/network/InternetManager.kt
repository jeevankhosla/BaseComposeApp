package com.autodemo.basecomposeapp.core.network

import android.Manifest
import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import androidx.annotation.RequiresPermission
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class InternetManager @Inject constructor(
    @ApplicationContext context: Context
) {

    private val connectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    private val _networkState =
        MutableStateFlow<InternetState>(InternetState.Unavailable)
    val networkState: StateFlow<InternetState> = _networkState

    private var callback: ConnectivityManager.NetworkCallback? = null
    private var enabled = false

    fun enable() {
        if (enabled) return
        enabled = true

        // ✅ INITIAL CHECK (VERY IMPORTANT)
        updateCurrentState()

        val request = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build()

        callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                _networkState.value = InternetState.Available
            }

            override fun onLost(network: Network) {
                _networkState.value = InternetState.Unavailable
            }
        }

        connectivityManager.registerNetworkCallback(request, callback!!)
    }

    fun disable() {
        if (!enabled) return
        callback?.let { connectivityManager.unregisterNetworkCallback(it) }
        enabled = false
    }

    fun isEnabled() = enabled

    private fun updateCurrentState() {
        val network = connectivityManager.activeNetwork
        val capabilities = connectivityManager.getNetworkCapabilities(network)
        _networkState.value =
            if (capabilities?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true)
                InternetState.Available
            else
                InternetState.Unavailable
    }
}