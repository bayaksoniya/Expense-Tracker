package com.example.expensetracker.model

data class ExpenseModel(
    val title: String,
    val category: String,
    val amount: Int,
    val date: Long,
    val id: String = ""
)