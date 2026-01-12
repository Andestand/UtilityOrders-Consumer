package ru.utilityorders.consumer.mobile.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class ProfileResponseData(
    val id: String,
    val firstName: String,
    val email: String,
    val dateOfRegistration: String
)