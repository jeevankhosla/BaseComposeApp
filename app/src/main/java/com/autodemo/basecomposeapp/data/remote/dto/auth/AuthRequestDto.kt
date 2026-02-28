package com.autodemo.basecomposeapp.data.remote.dto.auth

import com.google.gson.annotations.SerializedName

data class AuthRequestDto(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("name") val name: String? = null
)
