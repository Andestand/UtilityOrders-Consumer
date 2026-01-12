package ru.utilityorders.consumer.mobile.data.entities.resources

import io.ktor.resources.Resource

@Resource("api")
data class ApiRes(val parent: RootRes = RootRes)