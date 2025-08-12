package com.example.project12rma.topBar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BottomBar(
    onUserClick: () -> Unit,
    onQuizClick: () -> Unit
) {
    NavigationBar {

        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Account") },
            label = { Text("Account") },
            selected = false,
            onClick = onUserClick
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Quiz, contentDescription = "Start Quiz") },
            label = { Text("Quiz") },
            selected = false,
            onClick = onQuizClick
        )
    }
}