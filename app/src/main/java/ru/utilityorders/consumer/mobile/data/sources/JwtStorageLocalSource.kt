package ru.utilityorders.consumer.mobile.data.sources

import kotlinx.coroutines.flow.Flow
import ru.utilityorders.consumer.mobile.data.entities.SettingsData

interface JwtStorageLocalSource {
    fun fetchProperty(): Flow<SettingsData>

    suspend fun addProperty(value: SettingsData): SettingsData
}