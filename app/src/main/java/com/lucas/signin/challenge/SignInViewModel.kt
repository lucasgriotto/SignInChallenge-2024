package com.lucas.signin.challenge

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lucas.signin.challenge.SignInModel.State
import com.lucas.signin.challenge.SignInModel.Status
import com.lucas.signin.challenge.SignInModel.UiHandler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val loginUseCase: SignInUseCase
) : ViewModel(), UiHandler {

    private val currentState: State
        get() = state.value

    private val _state: MutableStateFlow<State> by lazy { MutableStateFlow(State()) }
    val state by lazy { _state.asStateFlow() }

    private fun login(username: String, password: String) {
        viewModelScope.launch {
            _state.update { it.copy(status = Status.LOADING) }
            val response = loginUseCase.login(username, password)
            if (response) {
                _state.update { it.copy(status = Status.SUCCESS) }
            } else {
                _state.update { it.copy(status = Status.ERROR) }
            }
        }
    }

    override fun onUsernameChange(username: String) {
        _state.update { it.copy(username = username) }
    }

    override fun onPasswordChange(password: String) {
        _state.update { it.copy(password = password) }
    }

    override fun onLoginClick() {
        login(currentState.username, currentState.password)
    }

    override fun onRetryClick() {
        _state.update { it.copy(status = Status.LOADED) }
    }
}
