package ru.utilityorders.consumer.mobile.data.entities.resources

import io.ktor.resources.Resource

@Resource("me")
data class MeRes(val parent: ApiRes = ApiRes()) {

    @Resource("orders")
    data class Orders(val parent: MeRes = MeRes()) {

        @Resource("{id}")
        data class Order(val id: String, val parent: Orders = Orders())
    }

    @Resource("create_order")
    data class CreateOrder(val parent: MeRes = MeRes())

    @Resource("logout")
    data class Logout(val parent: MeRes = MeRes())
}