package com.autodemo.basecomposeapp.data.remote.dto.auth

import com.autodemo.basecomposeapp.domain.model.User
import com.google.gson.annotations.SerializedName

data class AuthResponseDto(
    @SerializedName("id") val id: String,
    @SerializedName("email") val email: String,
    @SerializedName("name") val name: String,
    @SerializedName("token") val token: String
) {
    fun toUser(): User {
        return User(
            id = id,
            email = email,
            name = name,
            token = token
        )
    }
}
