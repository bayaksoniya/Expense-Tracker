package com.example.expensetracker.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensetracker.model.ExpenseModel
import java.util.Calendar

private val barColors = mapOf(
    "Rent" to Color(0xFF374232),
    "Food" to Color(0xFF9E6B4C),
    "Shopping" to Color(0xFF7D7A50),
    "Transport" to Color(0xFF4F756C),
    "Other" to Color(0xFF807566)
)

@Composable
fun ReportsScreen(expenses: List<ExpenseModel>, onTab: (String) -> Unit) {
    var offset by rememberSaveable { mutableStateOf(0) }
    val month = Calendar.getInstance().apply {
        set(Calendar.DAY_OF_MONTH, 1)
        add(Calendar.MONTH, offset)
    }.timeInMillis
    val totals = expenses.filter { sameMonth(it.date, month) }
        .groupBy { it.category }
        .mapValues { entry -> entry.value.sumOf { it.amount } }
        .toList()
        .sortedByDescending { it.second }
    val highest = totals.firstOrNull()?.second ?: 1

    AppScreen("reports", onTab) {
        Spacer(Modifier.height(20.dp))
        Title("Reports")
        Spacer(Modifier.height(20.dp))
        Column(Modifier.verticalScroll(rememberScrollState())) {
            Row(
                Modifier.fillMaxWidth().background(Surface, RoundedCornerShape(12.dp)),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("‹", fontSize = 22.sp, color = Ink, modifier = Modifier.clickable { offset-- }.padding(16.dp, 8.dp))
                Text(dateText(month, "MMMM yyyy"), color = Ink, fontWeight = FontWeight.Medium)
                Text("›", fontSize = 22.sp, color = Ink, modifier = Modifier.clickable { offset++ }.padding(16.dp, 8.dp))
            }
            Spacer(Modifier.height(16.dp))
            Text("Total spent", color = Muted, fontSize = 13.sp)
            Text(rupees(totals.sumOf { it.second }), color = Ink, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
            Column(Modifier.fillMaxWidth().background(Surface, RoundedCornerShape(16.dp)).padding(16.dp)) {
                Text("By category", color = Ink, fontWeight = FontWeight.Bold)
                if (totals.isEmpty()) Text("No expenses this month.", color = Muted, fontSize = 13.sp)
                totals.forEach { (category, total) ->
                    Spacer(Modifier.height(16.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(category, color = Ink, fontSize = 14.sp)
                        Text(rupees(total), color = Ink, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    }
                    Spacer(Modifier.height(6.dp))
                    Box(Modifier.fillMaxWidth().height(8.dp).background(Tint, CircleShape)) {
                        Box(
                            Modifier.fillMaxWidth(total.toFloat() / highest).fillMaxHeight()
                                .background(barColors[category] ?: DarkGreen, CircleShape)
                        )
                    }
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
private fun ReportsPreview() {
    ReportsScreen(sampleExpenses(), onTab = {})
}