package ru.utilityorders.consumer.mobile.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.utilityorders.consumer.mobile.ui.navigation.primary.PrimaryNavDisplay
import ru.utilityorders.consumer.mobile.ui.theme.UtilityOrdersConsumerTheme

class MainActivity: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UtilityOrdersConsumerTheme {
                PrimaryNavDisplay()
            }
        }
    }
}
