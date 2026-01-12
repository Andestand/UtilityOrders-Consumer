package ru.utilityorders.consumer.mobile.core

sealed class Response<out SUCCESS, out INVALID> {

    fun <R: Any> mapSuccess(mapper: ((SUCCESS?) -> R)) =
        when(this) {
            is Success -> Success(mapper(data))
            is Loading -> Loading
            is Invalid -> Invalid(data)
            is Unknown -> Unknown

            is Error.IO -> Error.IO(message)
            is Error.Serialization -> Error.Serialization(message)
            is Error.Timeout -> Error.Timeout(message)
        }

    fun <R: Any> mapInvalid(mapper: ((INVALID?) -> R)) =
        when(this) {
            is Success -> Success(data)
            is Loading -> Loading
            is Invalid -> Invalid(mapper(data))
            is Unknown -> Unknown

            is Error.IO -> Error.IO(message)
            is Error.Serialization -> Error.Serialization(message)
            is Error.Timeout -> Error.Timeout(message)
        }

    data class Success<T>(val data: T): Response<T, Nothing>()

    data class Invalid<T>(val data: T): Response<Nothing, T>()

    data object Loading: Response<Nothing, Nothing>()

    sealed class Error: Response<Nothing, Nothing>() {
        data class Timeout(val message: String?): Error()

        data class IO(val message: String?): Error()

        data class Serialization(val message: String?): Error()
    }

    data object Unknown: Response<Nothing, Nothing>()
}