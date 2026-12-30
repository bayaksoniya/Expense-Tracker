package com.example.expensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expensetracker.view.*
import com.example.expensetracker.viewmodel.AuthViewModel
import com.example.expensetracker.viewmodel.ExpenseViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                val auth: AuthViewModel = viewModel()
                var screen by rememberSaveable { mutableStateOf("splash") }
                val go = { next: String ->
                    auth.clearMessage()
                    screen = next
                }
                val user = auth.user
                val data: ExpenseViewModel = viewModel()
                var tab by rememberSaveable { mutableStateOf("home") }
                val openTab = { next: String -> tab = next }

                // Load this user's expenses, and clear them on log out
                LaunchedEffect(user?.id) {
                    if (user != null) data.start(user.id) else data.stop()
                }

                BackHandler(enabled = user != null && screen != "splash" && tab != "home") {
                    tab = "home"
                }

                BackHandler(enabled = user == null && (screen == "login" || screen == "register")) {
                    go("landing")
                }

                when {
                    screen == "splash" -> SplashScreen(
                        onFinished = { go("landing") },
                        onLoad = { auth.checkSession() },
                        ready = auth.sessionChecked
                    )
                    user != null && tab == "add" -> AddExpenseScreen(
                        onSave = {
                            data.add(it)
                            tab = "home"
                        },
                        onTab = openTab
                    )
                    user != null && tab == "reports" -> ReportsScreen(data.expenses, openTab)
                    user != null -> HomeScreen(data.expenses, openTab, error = data.error, onLogout = {
                        auth.logout()
                        data.stop()
                        tab = "home"
                        go("login")
                    })
                    screen == "login" -> LoginScreen(
                        onRegister = { go("register") },
                        onForgotPassword = auth::resetPassword,
                        onSubmit = { email, password -> auth.login(email, password) },
                        serverMessage = auth.message
                    )
                    screen == "register" -> RegisterScreen(
                        onLogin = { go("login") },
                        onCreateAccount = { name, email, password ->
                            auth.register(name, email, password)
                        },
                        serverMessage = auth.message
                    )
                    else -> LandingScreen(
                        onRegister = { go("register") },
                        onLogin = { go("login") }
                    )
                }
            }
        }
    }
}