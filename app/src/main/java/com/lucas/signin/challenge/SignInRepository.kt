package com.lucas.signin.challenge

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import javax.inject.Inject

private const val USERNAME = "lucas"
private const val PASSWORD = "1234"
private const val DELAY_TIME_MS = 3000L

class SignInRepository @Inject constructor() {

    suspend fun signIn(username: String, password: String): Boolean {
        return withContext(Dispatchers.IO) {
            delay(DELAY_TIME_MS)
            username == USERNAME && password == PASSWORD
        }
    }
}