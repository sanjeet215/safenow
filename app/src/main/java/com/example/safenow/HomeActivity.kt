package com.example.safenow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.safenow.ui.home.EditInfoScreen
import com.example.safenow.ui.home.EmergencyInfoScreen
import com.example.safenow.ui.theme.SafenowTheme

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SafenowTheme {
                HomeScreen()
            }
        }
    }
}


@Composable
fun HomeScreen() {
    // State to track which screen to show
    var currentScreen by remember { mutableStateOf("info") }

    when (currentScreen) {
        "info" -> EmergencyInfoScreen(
            onMenuClick = { menuItem ->
                if (menuItem == "edit") currentScreen = "edit"
                if (menuItem == "about") {
                    // TODO: Add About screen
                }
            }
        )

        "edit" -> EditInfoScreen(
            onBack = { currentScreen = "info" }
        )
    }
}