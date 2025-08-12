package com.example.project12rma.user

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun UserRegistrationScreen(
    viewModel: UserProfileViewModel,
    onProfileCreated: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    if (state.isProfileCreated) {
        LaunchedEffect(true) {
            onProfileCreated()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Create acc", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = state.fullName,
            onValueChange = viewModel::onFullNameChange,
            label = { Text("Name") }
        )

        OutlinedTextField(
            value = state.nickname,
            onValueChange = viewModel::onNicknameChange,
            label = { Text("Nickname") },
            isError = !state.nickname.matches(Regex("^[a-zA-Z0-9_]*$"))
        )

        OutlinedTextField(
            value = state.email,
            onValueChange = viewModel::onEmailChange,
            label = { Text("Email") },
            isError = !Patterns.EMAIL_ADDRESS.matcher(state.email).matches()
        )

        Button(
            onClick = { viewModel.saveProfile() },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Register")
        }
    }
}