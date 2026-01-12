package ru.utilityorders.consumer.mobile.ui.sign_in

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.utilityorders.consumer.mobile.data.sources.UserRemoteSource
import ru.utilityorders.consumer.mobile.data.toData
import ru.utilityorders.consumer.mobile.ui.entities.SignInUI
import ru.utilityorders.consumer.mobile.ui.entities.states.SignInState
import ru.utilityorders.consumer.mobile.core.Response
import ru.utilityorders.mobile.core.ResponseEnum

class SignInViewModel(
    private val remote: UserRemoteSource
): ViewModel() {

    private fun signInFlow(value: SignInUI) = flow {
        emit(Response.Loading)
        emit(
            remote.signIn(value.toData())
                .mapInvalid { it?.message!! }
        )
    }

    private val _stateflow = MutableStateFlow(SignInState())
    val stateflow = _stateflow.asStateFlow()

    fun signIn(value: SignInUI) {
        viewModelScope.launch(Dispatchers.IO) {
            signInFlow(value).collect { response ->
                when(response) {
                    is Response.Success ->
                        _stateflow.update {
                            it.copy(
                                state = ResponseEnum.SUCCESS,
                                isErrorFields = false,
                                messageInvalid = null
                            )
                        }
                    is Response.Loading ->
                        _stateflow.update {
                            it.copy(ResponseEnum.LOADING)
                        }
                    is Response.Invalid ->
                        _stateflow.update {
                            it.copy(
                                state = ResponseEnum.INVALID,
                                isErrorFields = true,
                                messageInvalid = response.data
                            )
                        }

                    is Response.Error.IO ->
                        _stateflow.update {
                            it.copy(ResponseEnum.ERROR_IO)
                        }

                    is Response.Error.Serialization ->
                        _stateflow.update {
                            it.copy(ResponseEnum.ERROR_SERIALIZATION)
                        }

                    is Response.Error.Timeout ->
                        _stateflow.update {
                            it.copy(ResponseEnum.ERROR_TIMEOUT)
                        }

                    is Response.Unknown ->
                        _stateflow.update {
                            it.copy(ResponseEnum.UNKNOWN)
                        }
                }
            }
        }
    }
}