package ru.utilityorders.consumer.mobile.ui.navigation.secondary

import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import ru.utilityorders.consumer.mobile.ui.navigation.secondary.keys.Orders
import ru.utilityorders.consumer.mobile.ui.navigation.secondary.keys.Profile
import ru.utilityorders.consumer.mobile.ui.orders.OrdersScreen
import ru.utilityorders.consumer.mobile.ui.profile.ProfileScreen

@Composable
fun SecondaryNavDisplay(modifier: Modifier, backstack: SnapshotStateList<Any>) =
    NavDisplay(
        entryProvider = entryProvider {
            entry<Orders> {
                OrdersScreen()
            }
            entry<Profile> {
                ProfileScreen()
            }
        },
        backStack = backstack,
        modifier = modifier
    )