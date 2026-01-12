package ru.utilityorders.consumer.mobile.ui.sign_up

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
import ru.utilityorders.consumer.mobile.ui.entities.SignUpUI
import ru.utilityorders.consumer.mobile.ui.entities.states.SignUpState
import ru.utilityorders.consumer.mobile.core.Response
import ru.utilityorders.mobile.core.ResponseEnum

class SignUpViewModel(
    private val remote: UserRemoteSource
): ViewModel() {

    private fun signUpFlow(value: SignUpUI) = flow {
        emit(Response.Loading)
        emit(
            remote.signUp(value.toData())
                .mapInvalid { it?.message!! }
        )
    }

    private val _stateflow = MutableStateFlow(SignUpState())
    val stateflow = _stateflow.asStateFlow()

    fun signUp(value: SignUpUI) {
        viewModelScope.launch(Dispatchers.IO) {
            signUpFlow(value).collect { response ->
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