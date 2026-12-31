package com.example.expensetracker.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val DarkGreen = Color(0xFF374232)
val Background = Color(0xFFF1EDE6)
val Surface = Color(0xFFFBF9F4)
val Ink = Color(0xFF22241F)
val Muted = Color(0xFF66665F)
val Outline = Color(0xFFB8B5AB)

@Composable
fun Logo(size: Int = 72, inverted: Boolean = false) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .background(if (inverted) Surface else DarkGreen, RoundedCornerShape((size / 4).dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Rs",
            color = if (inverted) DarkGreen else Surface,
            fontSize = (size * 0.38).sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(52.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = DarkGreen, contentColor = Surface)
    ) {
        Text(text, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun CommonPreview() {
    PrimaryButton("Register") {}
}