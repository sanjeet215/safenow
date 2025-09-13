package com.example.safenow.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditInfoScreen(onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("") }
    var contact1 by remember { mutableStateOf("") }
    var contact2 by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Edit Emergency Info") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top
        ) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(value = dob, onValueChange = { dob = it }, label = { Text("Date of Birth") })
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(value = bloodGroup, onValueChange = { bloodGroup = it }, label = { Text("Blood Group") })
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(value = contact1, onValueChange = { contact1 = it }, label = { Text("Emergency Contact 1") })
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(value = contact2, onValueChange = { contact2 = it }, label = { Text("Emergency Contact 2") })
            Spacer(Modifier.height(16.dp))

            Button(onClick = {
                // TODO: Save data to DataStore
                onBack()
            }, modifier = Modifier.fillMaxWidth()) {
                Text("Save")
            }
        }
    }
}
