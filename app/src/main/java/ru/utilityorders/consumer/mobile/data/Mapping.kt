package ru.utilityorders.consumer.mobile.data

import ru.utilityorders.consumer.mobile.data.entities.SignInRequest
import ru.utilityorders.consumer.mobile.data.entities.SignUpRequest
import ru.utilityorders.consumer.mobile.ui.entities.SignInUI
import ru.utilityorders.consumer.mobile.ui.entities.SignUpUI

fun SignInUI.toData() =
    SignInRequest(email, password)

fun SignUpUI.toData() =
    SignUpRequest(firstName, email, password)