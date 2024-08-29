package com.lucas.signin.challenge

object SignInModel {

    data class State(
        val username: String = EMPTY_STRING,
        val password: String = EMPTY_STRING,
        val status: Status = Status.LOADED
    )

    interface UiHandler {
        fun onUsernameChange(username: String)
        fun onPasswordChange(password: String)
        fun onLoginClick()
        fun onRetryClick()
    }

    enum class Status {
        LOADING, ERROR, SUCCESS, LOADED
    }
}