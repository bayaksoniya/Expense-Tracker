package com.example.expensetracker.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.expensetracker.model.ExpenseModel
import com.example.expensetracker.repo.ExpenseRepo
import com.example.expensetracker.repo.ExpenseRepoImpl

class ExpenseViewModel : ViewModel() {
    private val repo: ExpenseRepo = ExpenseRepoImpl()
    private var userId: String? = null

    val expenses = mutableStateListOf<ExpenseModel>()
    var error by mutableStateOf("")
        private set

    fun start(id: String) {
        if (id == userId) return
        stop()
        userId = id
        repo.listen(id, onChange = {
            expenses.clear()
            expenses.addAll(it)
            error = ""
        }, onError = { error = it })
    }

    fun add(expense: ExpenseModel) {
        val id = userId ?: return
        error = ""
        repo.add(id, expense) { error = it }
    }

    fun stop() {
        repo.stop()
        userId = null
        expenses.clear()
        error = ""
    }

    override fun onCleared() = repo.stop()
}