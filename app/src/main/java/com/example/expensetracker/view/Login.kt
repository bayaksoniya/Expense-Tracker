package com.example.expensetracker.view

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(
    onRegister: () -> Unit,
    onForgotPassword: (String) -> Unit,
    onSubmit: (String, String) -> Unit = { _, _ -> },
    serverMessage: String = ""
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Logo()
        Spacer(Modifier.height(8.dp))
        Text("Welcome back", color = Ink, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Log in to track your expenses", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(16.dp))

        Field("Email", "you@example.com", email, { email = it }, KeyboardType.Email)
        Field("Password", "••••••••", password, { password = it }, KeyboardType.Password, showToggle = true)

        Text(
            "Forgot password?",
            color = Ink,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.align(Alignment.End).clickable {
                message = ""
                onForgotPassword(email)
            }
        )
        Spacer(Modifier.height(16.dp))

        val shown = message.ifEmpty { serverMessage }
        if (shown.isNotEmpty()) {
            Text(shown, color = Ink, fontSize = 13.sp, modifier = Modifier.align(Alignment.Start))
            Spacer(Modifier.height(16.dp))
        }

        PrimaryButton("Log in") {
            message = when {
                !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Enter a valid email address."
                password.isEmpty() -> "Enter your password."
                else -> ""
            }
            if (message.isEmpty()) onSubmit(email, password)
        }
        Spacer(Modifier.height(20.dp))
        Row {
            Text("New here? ", color = Muted, fontSize = 14.sp)
            Text(
                "Register",
                color = Ink,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable(onClick = onRegister)
            )
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
private fun LoginPreview() {
    LoginScreen(onRegister = {}, onForgotPassword = {})
}