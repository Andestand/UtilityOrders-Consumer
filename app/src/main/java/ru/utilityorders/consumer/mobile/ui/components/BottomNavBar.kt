package ru.utilityorders.consumer.mobile.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import ru.utilityorders.consumer.mobile.R
import ru.utilityorders.consumer.mobile.ui.entities.BottomNavItem
import ru.utilityorders.consumer.mobile.ui.navigation.secondary.keys.Orders
import ru.utilityorders.consumer.mobile.ui.navigation.secondary.keys.Profile
import kotlin.collections.forEach
import kotlin.collections.last

private val items @Composable get() = listOf(
    BottomNavItem(
        label = stringResource(R.string.orders),
        selectedIcon = painterResource(R.drawable.baseline_list_alt_24),
        unselectedIcon = painterResource(R.drawable.outline_list_alt_24),
        route = Orders
    ),
    BottomNavItem(
        label = stringResource(R.string.profile),
        selectedIcon = painterResource(R.drawable.baseline_account_box_24),
        unselectedIcon = painterResource(R.drawable.outline_account_box_24),
        route = Profile
    )
)

@Composable
fun BottomNavBar(backStack: SnapshotStateList<Any>) =
    NavigationBar {
        items.forEach { item ->
            val isSelected = backStack.last() == item.route

            NavigationBarItem(
                selected = isSelected,
                onClick = { backStack.add(item.route) },
                label = { Text(item.label) },
                icon = {
                    Icon(
                        if(isSelected)
                            item.selectedIcon
                        else
                            item.unselectedIcon,
                        null
                    )
                }
            )
        }
    }