package com.example.expensetracker.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensetracker.model.ExpenseModel
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

val Tint = Color(0xFFE0E4D7)
val categories = listOf("Food", "Transport", "Rent", "Shopping", "Other")

fun rupees(amount: Int): String = "Rs. " + NumberFormat.getIntegerInstance(Locale.US).format(amount)

fun dateText(millis: Long, pattern: String): String =
    SimpleDateFormat(pattern, Locale.US).format(Date(millis))

fun sameMonth(a: Long, b: Long) = dateText(a, "yyyyMM") == dateText(b, "yyyyMM")

fun sampleExpenses(): List<ExpenseModel> {
    fun item(title: String, category: String, amount: Int, day: Int) = ExpenseModel(
        title, category, amount,
        Calendar.getInstance().apply { set(2026, Calendar.DECEMBER, day) }.timeInMillis
    )
    return listOf(
        item("Lunch", "Food", 350, 27),
        item("Bus fare", "Transport", 60, 26),
        item("Jacket", "Shopping", 2800, 24),
        item("Groceries", "Food", 1450, 22),
        item("Dining out", "Food", 4400, 5),
        item("Fuel", "Transport", 1740, 4),
        item("Shoes", "Shopping", 700, 3),
        item("Gift", "Other", 1000, 2),
        item("Room rent", "Rent", 12000, 1)
    )
}

// Screen layout with the bottom bar
@Composable
fun AppScreen(tab: String, onTab: (String) -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().background(Background).safeDrawingPadding()) {
        Column(Modifier.weight(1f).padding(horizontal = 20.dp), content = content)
        Row(Modifier.fillMaxWidth().background(Surface)) {
            listOf("home" to "Home", "add" to "Add", "reports" to "Reports").forEach { (key, label) ->
                val selected = key == tab
                Column(
                    Modifier.weight(1f).clickable { onTab(key) }.padding(vertical = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(Modifier.size(24.dp, 4.dp).background(if (selected) DarkGreen else Tint, CircleShape))
                    Spacer(Modifier.height(6.dp))
                    Text(
                        label,
                        color = if (selected) DarkGreen else Muted,
                        fontSize = 12.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun Title(text: String) {
    Text(text, color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
}