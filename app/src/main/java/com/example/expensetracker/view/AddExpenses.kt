package com.example.expensetracker.view

import android.app.DatePickerDialog
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensetracker.model.ExpenseModel
import java.util.Calendar

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddExpenseScreen(onSave: (ExpenseModel) -> Unit, onTab: (String) -> Unit) {
    var amount by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("Food") }
    var date by rememberSaveable { mutableStateOf(System.currentTimeMillis()) }
    var note by rememberSaveable { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    val context = LocalContext.current

    fun pickDate() {
        val c = Calendar.getInstance().apply { timeInMillis = date }
        DatePickerDialog(
            context,
            { _, y, m, d -> date = Calendar.getInstance().apply { set(y, m, d) }.timeInMillis },
            c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    AppScreen("add", onTab) {
        Spacer(Modifier.height(20.dp))
        Title("Add Expense")
        Spacer(Modifier.height(20.dp))
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Field("Amount (Rs.)", "0", amount, { text ->
                amount = text.filter { it.isDigit() }.take(7)
            }, KeyboardType.Number)

            Text("Category", color = Muted, fontSize = 13.sp)
            FlowRow(
                Modifier.padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { name ->
                    val selected = name == category
                    Text(
                        name,
                        color = if (selected) Surface else Ink,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .background(if (selected) DarkGreen else Surface, CircleShape)
                            .border(BorderStroke(1.dp, if (selected) DarkGreen else Outline), CircleShape)
                            .clickable { category = name }
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                }
            }

            Text("Date", color = Muted, fontSize = 13.sp)
            Text(
                dateText(date, "d MMMM yyyy"),
                color = Ink,
                modifier = Modifier
                    .padding(top = 6.dp, bottom = 12.dp)
                    .fillMaxWidth()
                    .background(Surface, RoundedCornerShape(12.dp))
                    .border(1.dp, Outline, RoundedCornerShape(12.dp))
                    .clickable { pickDate() }
                    .padding(16.dp)
            )

            Field("Note (optional)", "Lunch", note, { note = it })
            if (error.isNotEmpty()) Text(error, color = Ink, fontSize = 13.sp)
        }
        PrimaryButton("Save expense") {
            val value = amount.toIntOrNull() ?: 0
            if (value <= 0) {
                error = "Enter an amount greater than 0."
            } else {
                onSave(ExpenseModel(note.trim().ifEmpty { category }, category, value, date))
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
private fun AddExpensePreview() {
    AddExpenseScreen(onSave = {}, onTab = {})
}