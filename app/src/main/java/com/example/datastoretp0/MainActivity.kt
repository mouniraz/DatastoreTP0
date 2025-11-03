package com.example.datastoretp0

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = StudentPreferences(applicationContext)

        val factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return StudentViewModel(prefs) as T
            }
        }

        setContent {
            StudentScreen(viewModel(factory=factory))
        }
    }
}

@Composable
fun StudentScreen(viewModel: StudentViewModel) {
    val name by viewModel.studentName.collectAsState()
    var input by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "Saved Student Name: $name")
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Enter new name") }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { viewModel.saveName(input) }) {
                Text("Save Name")
            }
        }
    }
}
