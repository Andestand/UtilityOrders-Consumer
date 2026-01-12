package ru.utilityorders.consumer.mobile.data.sources.local

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import ru.utilityorders.consumer.mobile.data.entities.SettingsData
import java.io.InputStream
import java.io.OutputStream

object SettingsSerializer: Serializer<SettingsData> {
    override suspend fun readFrom(input: InputStream) =
        try {
            Json.decodeFromString<SettingsData>(
                input.readBytes().decodeToString()
            )
        } catch (serialization: SerializationException) {
            throw CorruptionException("Unable to read Settings", serialization)
        }

    override suspend fun writeTo(t: SettingsData, output: OutputStream) =
        output.write(Json.encodeToString(t).encodeToByteArray())

    override val defaultValue get() = SettingsData()
}