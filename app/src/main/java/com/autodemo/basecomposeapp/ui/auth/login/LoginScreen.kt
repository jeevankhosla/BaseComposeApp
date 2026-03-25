package com.autodemo.basecomposeapp.ui.auth.login

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.autodemo.basecomposeapp.R
import com.autodemo.basecomposeapp.core.components.TitleText
import com.autodemo.basecomposeapp.core.ui.UiState
import com.autodemo.basecomposeapp.navigation.Destinations
import com.autodemo.basecomposeapp.ui.theme.BaseComposeAppTheme

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LoginContent(
        state = state,
        onEvent = viewModel::onEvent,
        onNavigateToRegister = {
            navController.navigate(Destinations.Register)
        }
    )
}

@Composable
fun LoginContent(
    state: LoginState,
    onEvent: (LoginEvent) -> Unit,
    onNavigateToRegister: () -> Unit
) {
    val uiColor = if (isSystemInDarkTheme()) Color.White else Color.Black
    Box {
        Image(
            modifier = Modifier
                .fillMaxWidth(),
            //.fillMaxHeight(fraction = 0.46f),
            painter = painterResource(R.drawable.subtract_icon),
            contentDescription = null,
            contentScale = ContentScale.FillBounds
        )
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 40.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {

        Icon(
            painter = painterResource(R.drawable.logo),
            contentDescription = null,
            tint = uiColor
        )

        Spacer(Modifier.width(10.dp))
        Column(
            Modifier.padding(start = 5.dp),
            //horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.the_tolet),
                style = MaterialTheme.typography.titleMedium,
                color = uiColor
            )
            Text(
                text = stringResource(R.string.find_your_house),
                style = MaterialTheme.typography.titleSmall,
                fontSize = 14.sp,
                color = uiColor
            )
        }

    }




    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Login",
            style = MaterialTheme.typography.headlineMedium,
            color = uiColor
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = state.email,
            onValueChange = { onEvent(LoginEvent.OnEmailChanged(it)) },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = state.password,
            onValueChange = { onEvent(LoginEvent.OnPasswordChanged(it)) },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (state.uiState is UiState.Loading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = { onEvent(LoginEvent.OnLoginClick) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(horizontal = 24.dp)
            ) {
                Text("Login")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = {
            onNavigateToRegister()
        }) {
            TitleText("Don't have an account? Register")

        }

        if (state.uiState is UiState.Error) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = (state.uiState as UiState.Error).message,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Preview(
    showBackground = true, showSystemUi = true,
    uiMode = Configuration.UI_MODE_TYPE_NORMAL
)
@Preview(
    showBackground = true, showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@PreviewLightDark
@PreviewScreenSizes
@Composable
fun LoginScreenPreview() {
    BaseComposeAppTheme {
        LoginContent(
            state = LoginState(),
            onEvent = {},
            onNavigateToRegister = {}
        )
    }
}
