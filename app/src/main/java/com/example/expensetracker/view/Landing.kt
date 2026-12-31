package com.example.expensetracker.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun LandingScreen(onRegister: () -> Unit, onLogin: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .safeDrawingPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Logo(size = 96)
        Spacer(Modifier.height(24.dp))
        Text("Expense Tracker", color = Ink, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Know where your money goes", color = Muted, fontSize = 15.sp)
        Spacer(Modifier.height(48.dp))

        PrimaryButton("Get started") {
            onRegister()
        }
        Spacer(Modifier.height(16.dp))
        Row {
            Text("Already have an account? ", color = Muted, fontSize = 14.sp)
            Text(
                "Log in",
                color = Ink,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable(onClick = onLogin)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LandingPreview() {
    LandingScreen(onRegister = {}, onLogin = {})
}
