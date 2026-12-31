package com.example.expensetracker.repo

import com.example.expensetracker.model.UserModel


interface AuthRepo {
    fun currentUser(): UserModel?
    fun register(name: String, email: String, password: String, done: (error: String?) -> Unit)
    fun login(email: String, password: String, done: (error: String?) -> Unit)
    fun resetPassword(email: String, done: (error: String?) -> Unit)
    fun checkSession(done: () -> Unit)
    fun logout()
}