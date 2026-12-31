package com.example.expensetracker.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensetracker.model.ExpenseModel

@Composable
fun HomeScreen(
    expenses: List<ExpenseModel>,
    onTab: (String) -> Unit,
    onLogout: () -> Unit,
    error: String = ""
) {
    val now = System.currentTimeMillis()
    val month = expenses.filter { sameMonth(it.date, now) }

    AppScreen("home", onTab) {
        Row(Modifier.fillMaxWidth().padding(vertical = 20.dp), verticalAlignment = Alignment.CenterVertically) {
            Title("My Expenses")
            Spacer(Modifier.weight(1f))
            Text("Log out", color = Ink, fontSize = 14.sp, modifier = Modifier.clickable(onClick = onLogout))
        }
        Column(
            Modifier.fillMaxWidth().background(DarkGreen, RoundedCornerShape(20.dp)).padding(20.dp)
        ) {
            Text("Spent in ${dateText(now, "MMMM")}", color = Tint, fontSize = 14.sp)
            Text(rupees(month.sumOf { it.amount }), color = Surface, fontSize = 36.sp, fontWeight = FontWeight.Bold)
            Text("Categories used: ${month.map { it.category }.distinct().size}", color = Tint, fontSize = 12.sp)
        }
        if (error.isNotEmpty()) Text(error, color = Ink, fontSize = 13.sp)
        Spacer(Modifier.height(12.dp))
        PrimaryButton("+ Add expense") { onTab("add") }
        Spacer(Modifier.height(16.dp))
        Text("Recent expenses", color = Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(expenses.sortedByDescending { it.date }) { ExpenseRow(it) }
        }
    }
}

@Composable
private fun ExpenseRow(expense: ExpenseModel) {
    Row(
        Modifier.fillMaxWidth().background(Surface, RoundedCornerShape(14.dp)).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(40.dp).background(
                if (expense.category == "Shopping") Color(0xFFE8D5C8) else Tint, CircleShape
            ),
            contentAlignment = Alignment.Center
        ) {
            Text(expense.category.take(1), color = DarkGreen, fontWeight = FontWeight.Bold)
        }
        Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
            Text(expense.title, color = Ink, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            Text("${expense.category} · ${dateText(expense.date, "d MMM")}", color = Muted, fontSize = 12.sp)
        }
        Text(rupees(expense.amount), color = Ink, fontSize = 15.sp, fontWeight = FontWeight.Bold)
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
private fun HomePreview() {
    HomeScreen(sampleExpenses(), onTab = {}, onLogout = {})
}