package com.lucas.signin.challenge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lucas.signin.challenge.SignInModel.State
import com.lucas.signin.challenge.SignInModel.Status
import com.lucas.signin.challenge.SignInModel.UiHandler
import com.lucas.signin.challenge.theme.SignInChallengeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SignInActivity : ComponentActivity() {

    private val viewModel: SignInViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val state by viewModel.state.collectAsState()
            SignInChallengeTheme {
                SignInScreen(
                    state = state,
                    uiHandler = viewModel
                )
            }
        }
    }
}

@Composable
fun SignInScreen(
    state: State,
    uiHandler: UiHandler
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when (state.status) {
                Status.LOADING -> {
                    CircularProgressIndicator(
                        modifier = Modifier.size(50.dp)
                    )

                }

                Status.ERROR -> {
                    Text(text = stringResource(id = R.string.error))
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = uiHandler::onRetryClick) {
                        Text(stringResource(id = R.string.retry))
                    }

                }

                Status.SUCCESS -> {
                    Text(text = stringResource(id = R.string.success))

                }

                Status.LOADED -> {
                    OutlinedTextField(
                        value = state.username,
                        label = { Text(stringResource(id = R.string.username)) },
                        onValueChange = uiHandler::onUsernameChange
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = state.password,
                        label = { Text(stringResource(id = R.string.password)) },
                        onValueChange = uiHandler::onPasswordChange,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        visualTransformation = PasswordVisualTransformation()
                    )

                    Spacer(modifier = Modifier.height(64.dp))

                    Button(onClick = uiHandler::onLoginClick) {
                        Text(stringResource(id = R.string.sign_in))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenLoadedPreview() {
    SignInChallengeTheme {
        SignInScreen(
            state = State(username = "username", password = "password", status = Status.LOADED),
            uiHandler = uiHandlerPreview
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenLoadingPreview() {
    SignInChallengeTheme {
        SignInScreen(state = State(status = Status.LOADING), uiHandler = uiHandlerPreview)
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenErrorPreview() {
    SignInChallengeTheme {
        SignInScreen(state = State(status = Status.ERROR), uiHandler = uiHandlerPreview)
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenSuccessPreview() {
    SignInChallengeTheme {
        SignInScreen(state = State(status = Status.SUCCESS), uiHandler = uiHandlerPreview)
    }
}

private val uiHandlerPreview by lazy {
    object : UiHandler {
        override fun onUsernameChange(username: String) {}
        override fun onPasswordChange(password: String) {}
        override fun onLoginClick() {}
        override fun onRetryClick() {}
    }
}