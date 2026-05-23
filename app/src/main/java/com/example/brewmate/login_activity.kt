package com.example.brewmate

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.brewmate.ui.theme.BrewMateTheme

class LoginActivity : ComponentActivity() { //declare login activity
    override fun onCreate(savedInstanceState: Bundle?) { // Called when activity starts
        super.onCreate(savedInstanceState) // called parent on create
        setContent { //// Sets Compose UI content
            BrewMateTheme {

                var showRegister by remember { mutableStateOf(false) } // State variable to switch between Login and Register

                if (showRegister) {
                    RegisterScreen {
                        showRegister = false // When back clicked → go to Login
                    }
                } else {
                    LoginScreen(
                        onLoginSuccess = {
                            startActivity(Intent(this, MainAppActivity::class.java))
                            finish()
                        },
                        onRegisterClick = {
                            showRegister = true // Switch to Register screen
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AnimatedLogo(logoRes: Int, size: Int = 120) {
    var visible by remember { mutableStateOf(false) } // Controls animation start

    val alphaAnim by animateFloatAsState( // Alpha animation (fade)

        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(1500)
    )

    val scaleAnim by animateFloatAsState( // Scale animation (zoom)
        targetValue = if (visible) 1f else 0.5f,
        animationSpec = tween(1500)
    )

    LaunchedEffect(Unit) { visible = true } // Starts animation when composable loads

    Box(
        modifier = Modifier
            .size(size.dp)
            .shadow(8.dp, CircleShape)
            .background(Color.White, CircleShape)
            .clip(CircleShape)
            .alpha(alphaAnim)
            .graphicsLayer {
                scaleX = scaleAnim
                scaleY = scaleAnim
            },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(logoRes),
            contentDescription = "Logo",
            modifier = Modifier.size((size - 20).dp),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,//// Callback when login succeeds
    onRegisterClick: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.hand),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AnimatedLogo(R.drawable.logoo)

            Spacer(Modifier.height(40.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = ""
                },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            if (emailError.isNotEmpty())
                Text(emailError, color = Color.Red, fontSize = 12.sp)

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = ""
                },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            if (passwordError.isNotEmpty())
                Text(passwordError, color = Color.Red, fontSize = 12.sp)

            Spacer(Modifier.height(24.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    var valid = true

                    if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                        emailError = "Invalid email"
                        valid = false
                    }

                    if (password.length < 6) {
                        passwordError = "Min 6 characters"
                        valid = false
                    }

                    if (valid) onLoginSuccess()
                }
            ) {
                Text("Login")
            }

            Spacer(Modifier.height(16.dp))

            TextButton(onClick = onRegisterClick) {
                Text("Don't have an account? Register")
            }
        }
    }
}

@Composable
fun RegisterScreen(onBackToLogin: () -> Unit) { //Callback to go back to login


    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.hand),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AnimatedLogo(R.drawable.logoo)

            Spacer(Modifier.height(30.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = confirm,
                onValueChange = { confirm = it },
                label = { Text("Confirm Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            if (error.isNotEmpty())
                Text(error, color = Color.Red, fontSize = 12.sp)

            Spacer(Modifier.height(24.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    error = when {
                        name.isBlank() -> "Name required"
                        !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Invalid email"
                        password.length < 6 -> "Password too short"
                        password != confirm -> "Passwords do not match"
                        else -> {
                            onBackToLogin()
                            ""
                        }
                    }
                }
            ) {
                Text("Register")
            }

            Spacer(Modifier.height(16.dp))

            TextButton(onClick = onBackToLogin) {
                Text("Already have an account? Login")
            }
        }
    }
}



