package ru.utilityorders.consumer.mobile.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.resources.Resources
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.utilityorders.consumer.mobile.BuildConfig
import ru.utilityorders.consumer.mobile.data.entities.SettingsData
import ru.utilityorders.consumer.mobile.data.sources.local.SettingsSerializer
import ru.utilityorders.consumer.mobile.core.CoreProvider
import ru.utilityorders.consumer.mobile.core.DefaultCoreProvider
import java.io.File

val KoinModule = module {
    single<HttpClient> {
        HttpClient(CIO) {
            defaultRequest {
                host = BuildConfig.HOST
                url {
                    contentType(ContentType.Application.Json)
                    protocol = URLProtocol.HTTP
                }
            }
            install(ContentNegotiation) { json() }
            install(Resources)
        }
    }
    single<DataStore<SettingsData>> {
        DataStoreFactory.create(SettingsSerializer) {
            File(get<Context>().applicationContext.filesDir, "settings.json")
        }
    }
    singleOf(::DefaultCoreProvider) bind CoreProvider::class
}