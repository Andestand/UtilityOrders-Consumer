package ru.utilityorders.consumer.mobile.data.sources

import ru.utilityorders.consumer.mobile.data.entities.CreateOrderData
import ru.utilityorders.consumer.mobile.data.entities.JwtResponse
import ru.utilityorders.consumer.mobile.data.entities.MessageResponse
import ru.utilityorders.consumer.mobile.data.entities.OrderData
import ru.utilityorders.consumer.mobile.data.entities.ProfileResponseData
import ru.utilityorders.consumer.mobile.data.entities.ResultList
import ru.utilityorders.consumer.mobile.data.entities.SignInRequest
import ru.utilityorders.consumer.mobile.data.entities.SignUpRequest
import ru.utilityorders.consumer.mobile.core.Response

interface UserRemoteSource {

    suspend fun signUp(value: SignUpRequest): Response<Any, MessageResponse>

    suspend fun signIn(value: SignInRequest): Response<JwtResponse, MessageResponse>

    suspend fun me(): Response<ProfileResponseData, MessageResponse>

    suspend fun orders(): Response<ResultList<OrderData>, MessageResponse>

    suspend fun findOrderById(id: String): Response<OrderData, MessageResponse>

    suspend fun createOrder(value: CreateOrderData): Response<Any, MessageResponse>

    suspend fun logout(): Response<Any, Any>

}