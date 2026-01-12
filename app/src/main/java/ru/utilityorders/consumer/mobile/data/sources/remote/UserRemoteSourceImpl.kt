package ru.utilityorders.consumer.mobile.data.sources.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.resources.get
import io.ktor.client.plugins.resources.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import ru.utilityorders.consumer.mobile.core.networkExceptionWrapper
import ru.utilityorders.consumer.mobile.data.entities.CreateOrderData
import ru.utilityorders.consumer.mobile.data.entities.JwtResponse
import ru.utilityorders.consumer.mobile.data.entities.MessageResponse
import ru.utilityorders.consumer.mobile.data.entities.OrderData
import ru.utilityorders.consumer.mobile.data.entities.ProfileResponseData
import ru.utilityorders.consumer.mobile.data.entities.ResultList
import ru.utilityorders.consumer.mobile.data.entities.SignInRequest
import ru.utilityorders.consumer.mobile.data.entities.SignUpRequest
import ru.utilityorders.consumer.mobile.data.entities.resources.Consumer
import ru.utilityorders.consumer.mobile.data.entities.resources.MeRes
import ru.utilityorders.consumer.mobile.data.sources.UserRemoteSource
import ru.utilityorders.consumer.mobile.core.Response

class UserRemoteSourceImpl(private val client: HttpClient): UserRemoteSource {

    override suspend fun signUp(value: SignUpRequest) =
        networkExceptionWrapper {
            val post = client.post(Consumer.SignUp()) { setBody(value) }

            when(post.status) {
                HttpStatusCode.NoContent -> Response.Success(post.body<JwtResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun signIn(value: SignInRequest) =
        networkExceptionWrapper {
            val post = client.post(Consumer.SignIn()) { setBody(value) }

            when(post.status) {
                HttpStatusCode.OK -> Response.Success(post.body<JwtResponse>())
                HttpStatusCode.BadRequest -> Response.Invalid(post.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun me() =
        networkExceptionWrapper {
            val get = client.get(MeRes())

            when(get.status) {
                HttpStatusCode.OK -> Response.Success(get.body<ProfileResponseData>())
                HttpStatusCode.BadRequest -> Response.Invalid(get.body<MessageResponse>())
                HttpStatusCode.Unauthorized -> Response.Invalid(get.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun orders() =
        networkExceptionWrapper {
            val get = client.get(MeRes.Orders())

            when(get.status) {
                HttpStatusCode.OK -> Response.Success(get.body<ResultList<OrderData>>())
                HttpStatusCode.BadRequest -> Response.Invalid(get.body<MessageResponse>())
                HttpStatusCode.Unauthorized -> Response.Invalid(get.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun findOrderById(id: String) =
        networkExceptionWrapper {
            val get = client.get(MeRes.Orders.Order(id))

            when(get.status) {
                HttpStatusCode.OK -> Response.Success(get.body<OrderData>())
                HttpStatusCode.BadRequest -> Response.Invalid(get.body<MessageResponse>())
                HttpStatusCode.Unauthorized -> Response.Invalid(get.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun createOrder(value: CreateOrderData) =
        networkExceptionWrapper {
            val post = client.post(MeRes.CreateOrder()) { setBody(value) }

            when(post.status) {
                HttpStatusCode.NoContent -> Response.Success(post.body<Any>())
                HttpStatusCode.Unauthorized -> Response.Invalid(post.body<MessageResponse>())
                HttpStatusCode.BadRequest -> Response.Invalid(post.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun logout() =
        networkExceptionWrapper {
            val post = client.post(MeRes.Logout())

            when(post.status) {
                HttpStatusCode.NoContent -> Response.Success(post.body<Any>())
                HttpStatusCode.Unauthorized -> Response.Invalid(post.body<MessageResponse>())
                else -> Response.Unknown
            }
        }
}