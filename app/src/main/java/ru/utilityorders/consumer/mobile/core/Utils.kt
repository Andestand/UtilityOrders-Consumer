package ru.utilityorders.consumer.mobile.core

import io.ktor.client.plugins.HttpRequestTimeoutException
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException
import ru.utilityorders.mobile.core.Response
import ru.utilityorders.mobile.core.Response.Error.*

suspend inline fun <S : Any, I : Any> networkExceptionWrapper(body: suspend () -> Response<S, I>) =
    try {
        body()
    }
    catch (e: HttpRequestTimeoutException) {
        Timeout(e.message)
    } catch (e: IOException) {
        IO(e.message)
    } catch (e: SerializationException) {
        Serialization(e.message)
    }