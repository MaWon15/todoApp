package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.ui.theme.TodoListTheme
import kotlin.random.Random

data class ToDoItem(
    val id: Long = Random.nextLong(),
    val text: String,
    val isDone: Boolean = false
)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BasicTodoScreen(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun BasicTodoScreen(modifier: Modifier = Modifier) {
    var input by rememberSaveable { mutableStateOf("") }
    val items = remember { mutableStateListOf<ToDoItem>() }
    val active = items.filter { !it.isDone }
    val completed = items.filter { it.isDone }

    Column(modifier = modifier, verticalArrangement = Arrangement.Top) {
        // Add row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                singleLine = true,
                placeholder = { Text("Add a task…") },
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = {
                    val text = input.trim()
                    if (text.isNotEmpty()) {
                        items.add(ToDoItem(text = text))
                        input = ""
                    }
                }
            ) { Text("Add") }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Active section
            item { SectionTitle("Active") }
            if (active.isEmpty()) {
                item { HintText("No active items") }
            } else {
                items(active, key = { it.id }) { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = item.isDone,
                            onCheckedChange = { checked ->
                                val idx = items.indexOfFirst { it.id == item.id }
                                if (idx >= 0) items[idx] = items[idx].copy(isDone = checked)
                            }
                        )
                        Text(item.text, modifier = Modifier.weight(1f))
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }

            item { SectionTitle("Completed") }
            if (completed.isEmpty()) {
                item { HintText("No completed items") }
            } else {
                items(completed, key = { it.id }) { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = item.isDone,
                            onCheckedChange = { checked ->
                                val idx = items.indexOfFirst { it.id == item.id }
                                if (idx >= 0) items[idx] = items[idx].copy(isDone = checked)
                            }
                        )
                        Text(item.text, modifier = Modifier.weight(1f))
                        TextButton(onClick = { items.removeAll { it.id == item.id } }) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(vertical = 4.dp)
    )
}


@Composable
private fun HintText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}