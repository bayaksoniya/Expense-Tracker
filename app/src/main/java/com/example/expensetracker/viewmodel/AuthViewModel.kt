package com.example.expensetracker.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.expensetracker.repo.AuthRepo
import com.example.expensetracker.repo.AuthRepoImpl

class AuthViewModel : ViewModel() {
    private val repo: AuthRepo = AuthRepoImpl()

    var user by mutableStateOf(repo.currentUser())
        private set
    var message by mutableStateOf("")
        private set
    var sessionChecked by mutableStateOf(false)
        private set
    private var busy = false

    fun checkSession() = repo.checkSession {
        user = repo.currentUser()
        sessionChecked = true
    }

    fun register(name: String, email: String, password: String) =
        run { done -> repo.register(name.trim(), email.trim(), password, done) }

    fun login(email: String, password: String) =
        run { done -> repo.login(email.trim(), password, done) }

    fun resetPassword(email: String) {
        if (email.isBlank()) {
            message = "Enter your email first."
            return
        }
        run("Check your email for a reset link.") { done -> repo.resetPassword(email.trim(), done) }
    }

    fun logout() {
        repo.logout()
        user = null
        message = ""
    }

    fun clearMessage() {
        message = ""
    }

    private fun run(success: String = "", action: ((String?) -> Unit) -> Unit) {
        if (busy) return
        busy = true
        message = "Please wait..."
        action { error ->
            busy = false
            user = repo.currentUser()
            message = error ?: success
        }
    }
}