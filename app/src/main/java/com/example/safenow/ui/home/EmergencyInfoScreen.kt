package com.example.safenow.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.safenow.ui.components.TopBarMenu

@Composable
fun EmergencyInfoScreen(onMenuClick: (String) -> Unit) {
    Scaffold(
        topBar = { TopBarMenu(title = "SafeNow", onMenuItemClick = onMenuClick) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
        ) {
            Text("Emergency Info", style = MaterialTheme.typography.headlineMedium)

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = { /* TODO: show contacts */ },
                modifier = Modifier.fillMaxWidth().height(60.dp)
            ) {
                Text("Show Emergency Contacts")
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = { /* TODO: SOS */ },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("SOS", style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}
