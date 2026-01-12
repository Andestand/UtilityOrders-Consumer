package ru.utilityorders.consumer.mobile.core

import androidx.annotation.StringRes

interface Resources {
    fun string(@StringRes res: Int): String
}