package com.example.expensetracker.repo

import com.example.expensetracker.model.ExpenseModel

interface ExpenseRepo {

    fun listen(userId: String, onChange: (List<ExpenseModel>) -> Unit, onError: (String) -> Unit)
    fun add(userId: String, expense: ExpenseModel, onError: (String) -> Unit)
    fun stop()
}