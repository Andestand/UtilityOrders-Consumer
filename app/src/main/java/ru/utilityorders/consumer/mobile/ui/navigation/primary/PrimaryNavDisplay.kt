package ru.utilityorders.consumer.mobile.ui.navigation.primary

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import org.koin.compose.viewmodel.koinViewModel
import ru.utilityorders.consumer.mobile.ui.main.MainScreen
import ru.utilityorders.consumer.mobile.ui.navigation.primary.keys.Main
import ru.utilityorders.consumer.mobile.ui.navigation.primary.keys.SignIn
import ru.utilityorders.consumer.mobile.ui.navigation.primary.keys.SignUp
import ru.utilityorders.consumer.mobile.ui.sign_in.SignInScreen
import ru.utilityorders.consumer.mobile.ui.sign_in.SignInViewModel
import ru.utilityorders.consumer.mobile.ui.sign_up.SignUpScreen
import ru.utilityorders.consumer.mobile.ui.sign_up.SignUpViewModel

@Composable
fun PrimaryNavDisplay() {
    val backstack = remember { mutableStateListOf<Any>(SignIn) }

    NavDisplay(
        entryProvider = entryProvider {
            entry<Main> {
                MainScreen()
            }
            entry<SignIn> {
                val vm = koinViewModel<SignInViewModel>()
                val state by vm.stateflow.collectAsState()

                SignInScreen(
                    state = state,
                    signUp = { backstack.add(SignUp) },
                    signIn = { vm.signIn(it) }
                )
            }
            entry<SignUp> {
                val vm = koinViewModel<SignUpViewModel>()
                val state by vm.stateflow.collectAsState()

                SignUpScreen(
                    state = state,
                    signIn = { backstack.add(SignIn) },
                    signUp = { vm.signUp(it) }
                )
            }
        },
        backStack = backstack
    )
}