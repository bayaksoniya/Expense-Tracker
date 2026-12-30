package com.example.expensetracker.view

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.Canvas
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RegisterScreen(
    onLogin: () -> Unit,
    onCreateAccount: (String, String, String) -> Unit = { _, _, _ -> },
    serverMessage: String = ""
) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(32.dp))
        Logo()
        Spacer(Modifier.height(8.dp))
        Text("Create account", color = Ink, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Start tracking your spending", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(16.dp))

        Field("Full name", "Your name", name, { name = it })
        Field("Email", "you@example.com", email, { email = it }, KeyboardType.Email)
        Field("Password", "At least 8 characters", password, { password = it }, KeyboardType.Password, showToggle = true)
        Field("Confirm password", "Type it again", confirm, { confirm = it }, KeyboardType.Password)

        val shown = message.ifEmpty { serverMessage }
        if (shown.isNotEmpty()) {
            Text(shown, color = Ink, fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
        }

        PrimaryButton("Create account") {
            message = when {
                name.isBlank() -> "Enter your full name."
                !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Enter a valid email address."
                password.length < 8 -> "Password needs at least 8 characters."
                password != confirm -> "Passwords do not match."
                else -> ""
            }
            if (message.isEmpty()) onCreateAccount(name, email, password)
        }
        Spacer(Modifier.height(20.dp))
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

@Composable
fun Field(
    label: String,
    hint: String,
    value: String,
    onChange: (String) -> Unit,
    type: KeyboardType = KeyboardType.Text,
    showToggle: Boolean = false
) {
    var visible by remember { mutableStateOf(false) }
    val eye: (@Composable () -> Unit)? = if (showToggle) {
        {
            IconButton(onClick = { visible = !visible }) {
                EyeIcon(visible)
            }
        }
    } else null
    Column(Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
        Text(label, color = Muted, fontSize = 13.sp, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(hint, color = Muted) },
            singleLine = true,
            trailingIcon = eye,
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = type),
            visualTransformation = if (type == KeyboardType.Password && !visible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Surface,
                unfocusedContainerColor = Surface,
                focusedBorderColor = DarkGreen,
                unfocusedBorderColor = Outline,
                focusedTextColor = Ink,
                unfocusedTextColor = Ink,
                cursorColor = DarkGreen
            )
        )
    }
}

// Eye with a slash while the password is hidden
@Composable
private fun EyeIcon(visible: Boolean) {
    val label = if (visible) "Hide password" else "Show password"
    Canvas(Modifier.size(20.dp).semantics { contentDescription = label }) {
        val w = size.width
        val h = size.height
        val line = 1.5.dp.toPx()
        val outline = Path().apply {
            moveTo(w * 0.05f, h / 2)
            quadraticTo(w / 2, h * 0.05f, w * 0.95f, h / 2)
            quadraticTo(w / 2, h * 0.95f, w * 0.05f, h / 2)
        }
        drawPath(outline, Ink, style = Stroke(line))
        drawCircle(Ink, radius = w * 0.13f, style = Stroke(line))
        if (!visible) drawLine(Ink, Offset(w * 0.15f, h * 0.1f), Offset(w * 0.85f, h * 0.9f), line)
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
private fun RegisterPreview() {
    RegisterScreen(onLogin = {})
}