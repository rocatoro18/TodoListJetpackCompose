package com.rocatoro.todolistjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rocatoro.todolistjetpackcompose.ui.theme.TodoListJetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoApp()
        }
    }
}

@Composable
fun TodoApp() {
    var text by remember { mutableStateOf("") }
    var tasks by remember { mutableStateOf(listOf<String>()) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Lista de Tareas",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row {
                TextField(
                    value = text,
                    onValueChange = {text = it},
                    modifier = Modifier.weight((1f)),
                    placeholder = {Text("Nueva tarea")}
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = {
                    if(text.isNotBlank()){
                        tasks = tasks + text
                        text = ""
                    }
                }) {
                    Text("Agregar")
                }

            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(tasks) {
                    task ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = task,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }

        }
    }

}