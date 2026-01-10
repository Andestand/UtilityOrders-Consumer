package ru.utilityorders.consumer.mobile.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.utilityorders.consumer.mobile.data.sources.JwtStorageLocalSource
import ru.utilityorders.consumer.mobile.data.sources.UserRemoteSource
import ru.utilityorders.consumer.mobile.data.sources.local.JwtStorageLocalSourceImpl
import ru.utilityorders.consumer.mobile.data.sources.remote.UserRemoteSourceImpl

val SourceModule = module {
    singleOf(::UserRemoteSourceImpl) bind UserRemoteSource::class
    singleOf(::JwtStorageLocalSourceImpl) bind JwtStorageLocalSource::class
}