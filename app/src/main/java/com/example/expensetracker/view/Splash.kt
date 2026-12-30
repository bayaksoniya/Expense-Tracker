package com.example.expensetracker.view

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SplashScreen(
    onFinished: () -> Unit,
    onLoad: () -> Unit = {},
    ready: Boolean = true
) {
    var waited by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        onLoad()
        delay(2000)
        waited = true
    }
    // Move on only after 2 seconds AND the login check is done
    LaunchedEffect(waited, ready) {
        if (waited && ready) onFinished()
    }

    Column(
        modifier = Modifier.fillMaxSize().background(DarkGreen),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Logo(inverted = true)
        Spacer(Modifier.height(12.dp))
        Text("My Expenses", color = Surface, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text("Know where your money goes", color = Background, fontSize = 14.sp)
        Spacer(Modifier.height(24.dp))
        DotSpinner()
    }
}

@Composable
private fun DotSpinner() {
    val step by rememberInfiniteTransition(label = "spinner").animateFloat(
        initialValue = 0f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(tween(1000, easing = LinearEasing)),
        label = "step"
    )
    Canvas(Modifier.size(36.dp)) {
        val dot = 3.dp.toPx()
        val radius = size.minDimension / 2 - dot
        for (i in 0 until 10) {
            val angle = Math.toRadians(i * 36.0)
            val age = (step.toInt() - i + 10) % 10
            drawCircle(
                color = Color.Black.copy(alpha = 1f - age * 0.09f),
                radius = dot,
                center = Offset(
                    center.x + radius * cos(angle).toFloat(),
                    center.y + radius * sin(angle).toFloat()
                )
            )
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
private fun SplashPreview() {
    SplashScreen(onFinished = {})
}