package ru.utilityorders.consumer.mobile.ui.main

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import ru.utilityorders.consumer.mobile.ui.components.BottomNavBar
import ru.utilityorders.consumer.mobile.ui.navigation.secondary.SecondaryNavDisplay
import ru.utilityorders.consumer.mobile.ui.navigation.secondary.keys.Orders

@Composable
fun MainScreen() {
    val backstackSecondary = remember { mutableStateListOf<Any>(Orders) }

    Scaffold(
        bottomBar = {
            BottomNavBar(backstackSecondary)
        },
        contentWindowInsets = WindowInsets()
    ) { paddingValues ->
        SecondaryNavDisplay(
            Modifier.padding(paddingValues),
            backstackSecondary
        )
    }
}