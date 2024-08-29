package com.lucas.signin.challenge

import javax.inject.Inject

class SignInUseCase @Inject constructor(private val repository: SignInRepository) {

    suspend fun login(username: String, password: String): Boolean {
        return repository.signIn(username, password)
    }

}