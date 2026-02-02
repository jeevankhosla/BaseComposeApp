package com.autodemo.basecomposeapp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ItemDto(
    val id: Int,
    val title: String,
    val body: String, // Simulating API field name difference
    val image: String // Simulating API field name difference
)
