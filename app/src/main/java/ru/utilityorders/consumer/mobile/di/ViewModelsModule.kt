package ru.utilityorders.consumer.mobile.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ru.utilityorders.consumer.mobile.ui.sign_in.SignInViewModel
import ru.utilityorders.consumer.mobile.ui.sign_up.SignUpViewModel

val ViewModelsModule = module {
    viewModelOf(::SignUpViewModel)
    viewModelOf(::SignInViewModel)
}