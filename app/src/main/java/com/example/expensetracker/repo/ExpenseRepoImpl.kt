package com.example.expensetracker.repo

import com.example.expensetracker.model.ExpenseModel
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

class ExpenseRepoImpl(private val db: FirebaseFirestore = FirebaseFirestore.getInstance()) : ExpenseRepo {
    private var listener: ListenerRegistration? = null

    private fun expenses(userId: String) =
        db.collection("users").document(userId).collection("expenses")

    override fun listen(userId: String, onChange: (List<ExpenseModel>) -> Unit, onError: (String) -> Unit) {
        stop()
        listener = expenses(userId).addSnapshotListener { snapshot, error ->
            if (error != null) {
                onError(error.localizedMessage ?: "Could not load expenses.")
                return@addSnapshotListener
            }
            onChange(snapshot?.documents.orEmpty().map {
                ExpenseModel(
                    title = it.getString("title").orEmpty(),
                    category = it.getString("category") ?: "Other",
                    amount = it.getLong("amount")?.toInt() ?: 0,
                    date = it.getLong("date") ?: 0L,
                    id = it.id
                )
            })
        }
    }

    override fun add(userId: String, expense: ExpenseModel, onError: (String) -> Unit) {
        val data = mapOf(
            "title" to expense.title,
            "category" to expense.category,
            "amount" to expense.amount,
            "date" to expense.date
        )
        expenses(userId).add(data).addOnFailureListener {
            onError(it.localizedMessage ?: "Could not save the expense.")
        }
    }

    override fun stop() {
        listener?.remove()
        listener = null
    }
}