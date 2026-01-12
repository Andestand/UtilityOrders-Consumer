package ru.utilityorders.consumer.mobile.ui.entities.states

import ru.utilityorders.mobile.core.ResponseEnum

data class SignInState(
    val state: ResponseEnum = ResponseEnum.UNKNOWN,
    val isErrorFields: Boolean = false,
    val messageInvalid: String? = null
)
