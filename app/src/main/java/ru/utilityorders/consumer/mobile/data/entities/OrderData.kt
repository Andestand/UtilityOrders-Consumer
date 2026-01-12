package ru.utilityorders.consumer.mobile.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class OrderData(
    val id: String,
    val header: String,
    val workerID: String,
    val consumerID: String,
    val costOfWork: Long,
    val address: String,
    val atWork: Boolean,
    val dateOfAdded: String
)