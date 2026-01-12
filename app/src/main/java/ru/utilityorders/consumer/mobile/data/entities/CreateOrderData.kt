package ru.utilityorders.consumer.mobile.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class CreateOrderData(
    val header: String,
    val costOfWork: Long
)