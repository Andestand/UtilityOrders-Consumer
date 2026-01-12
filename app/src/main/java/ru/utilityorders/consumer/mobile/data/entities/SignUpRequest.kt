package ru.utilityorders.consumer.mobile.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class SignUpRequest(
    val firstName: String,
    val email: String,
    val password: String
)