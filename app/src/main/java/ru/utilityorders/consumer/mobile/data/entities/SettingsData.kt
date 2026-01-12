package ru.utilityorders.consumer.mobile.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class SettingsData(
    val accessToken: String? = null,
    val refreshToken: String? = null,
)
