package com.autodemo.basecomposeapp.ui.auth.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.autodemo.basecomposeapp.core.ui.UiState
import com.autodemo.basecomposeapp.core.ui.sdp
import androidx.navigation.NavController
import com.autodemo.basecomposeapp.ui.theme.BaseComposeAppTheme

@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: RegisterViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    RegisterContent(
        state = state,
        onEvent = viewModel::onEvent,
        onNavigateToLogin = {
            navController.popBackStack()
        }
    )
}

@Composable
fun RegisterContent(
    state: RegisterState,
    onEvent: (RegisterEvent) -> Unit,
    onNavigateToLogin: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.sdp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Register",
                style = MaterialTheme.typography.headlineMedium
            )
            
            Spacer(modifier = Modifier.height(32.sdp))

            OutlinedTextField(
                value = state.name,
                onValueChange = { onEvent(RegisterEvent.OnNameChanged(it)) },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.sdp))

            OutlinedTextField(
                value = state.email,
                onValueChange = { onEvent(RegisterEvent.OnEmailChanged(it)) },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.sdp))

            OutlinedTextField(
                value = state.password,
                onValueChange = { onEvent(RegisterEvent.OnPasswordChanged(it)) },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                 visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(24.sdp))

            if (state.uiState is UiState.Loading) {
                CircularProgressIndicator()
            } else {
                Button(
                    onClick = { onEvent(RegisterEvent.OnRegisterClick) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Register")
                }
            }
            
            Spacer(modifier = Modifier.height(16.sdp)) // Changed dp to sdp
            
            TextButton(onClick = { 
                onEvent(RegisterEvent.OnLoginClick)
                onNavigateToLogin()
            }) {
                Text("Already have an account? Login")
            }

            if (state.uiState is UiState.Error) {
                Spacer(modifier = Modifier.height(16.sdp))
                Text(
                    text = (state.uiState as UiState.Error).message,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Preview(showBackground = true)
@PreviewScreenSizes
@Composable
fun RegisterScreenPreview() {
    BaseComposeAppTheme {
        RegisterContent(
            state = RegisterState(),
            onEvent = {},
            onNavigateToLogin = {}
        )
    }
}
