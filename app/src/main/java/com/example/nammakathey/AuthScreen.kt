package com.example.nammakathey

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AuthScreen(onLoginClick: () -> Unit) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var isSignUp by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFFFB74D), Color(0xFFFFA000))
    )

    Box(modifier = Modifier.fillMaxSize().background(gradient), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp)
        ) {
            // Logo
            Surface(modifier = Modifier.size(120.dp), shape = CircleShape, color = Color.White, shadowElevation = 10.dp) {
                Icon(Icons.Default.AutoStories, null, modifier = Modifier.padding(30.dp), tint = PrimaryOrange)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = if (isSignUp) "Create Account" else "Welcome Back",
                fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = Color.White
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Email Field
            OutlinedTextField(
                value = email,
                onValueChange = { email = it; errorMessage = "" },
                label = { Text("Email", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Email, null, tint = Color.White) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White, unfocusedBorderColor = Color.White.copy(0.7f),
                    focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = Color.White
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Password Field
            OutlinedTextField(
                value = password,
                onValueChange = { password = it; errorMessage = "" },
                label = { Text("Password", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Lock, null, tint = Color.White) },
                trailingIcon = {
                    val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, null, tint = Color.White)
                    }
                },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White, unfocusedBorderColor = Color.White.copy(0.7f),
                    focusedTextColor = Color.White, unfocusedTextColor = Color.White, cursorColor = Color.White
                ),
                singleLine = true
            )

            if (errorMessage.isNotEmpty()) {
                Text(errorMessage, color = Color.Yellow, fontSize = 14.sp, modifier = Modifier.padding(top = 10.dp))
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Action Button
            Button(
                onClick = {
                    if (email.isNotEmpty() && password.isNotEmpty()) {
                        val prefs = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

                        if (isSignUp) {
                            // Save New Account
                            prefs.edit().putString(email, password).apply()
                            prefs.edit().putString("current_logged_in_email", email).apply()
                            onLoginClick()
                        } else {
                            // Check Login
                            val savedPassword = prefs.getString(email, null)
                            if (savedPassword == password) {
                                prefs.edit().putString("current_logged_in_email", email).apply()
                                onLoginClick()
                            } else {
                                errorMessage = "Invalid Email or Password"
                            }
                        }
                    } else {
                        errorMessage = "Please fill all fields"
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(30.dp),
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text(if (isSignUp) "SIGN UP" else "LOGIN", color = PrimaryOrange, fontWeight = FontWeight.Bold)
            }

            TextButton(onClick = { isSignUp = !isSignUp }) {
                Text(
                    if (isSignUp) "Already have an account? Login" else "New here? Create Account",
                    color = Color.White
                )
            }
        }
    }
}