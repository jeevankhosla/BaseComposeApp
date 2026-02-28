package com.autodemo.basecomposeapp.navigation

import kotlinx.serialization.Serializable

sealed interface Destinations {
    @Serializable
    data object Home : Destinations
    
    @Serializable
    data class Detail(val itemId: Int) : Destinations

    @Serializable
    data object Login : Destinations

    @Serializable
    data object Register : Destinations
}
