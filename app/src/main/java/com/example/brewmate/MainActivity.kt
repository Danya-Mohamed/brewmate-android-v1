package com.example.brewmate

import android.content.Intent
import android.os.Bundle
import android.os.Looper
import android.os.Handler
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import com.example.brewmate.ui.theme.BrewMateTheme
import androidx.compose.runtime.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow






class MainActivity : ComponentActivity() { // Defines MainActivity (splash screen activity)
    override fun onCreate(savedInstanceState: Bundle?) { // Called when activity starts
        super.onCreate(savedInstanceState)// Calls parent onCreate
        setContent {
            BrewMateTheme {
                SplashScreen { // Shows splash screen composable


                            // Navigate to LoginActivity after 3 seconds
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
            }
        }
    }
}

@Composable
fun AnimatedSplashLogo() {
    // Animate alpha from 0f -> 1f
    val alphaAnim by animateFloatAsState( // Animates transparency
        targetValue = 1f,// Final opacity value (fully visible)
        animationSpec = tween(durationMillis = 1500)// Animation lasts 1.5 seconds
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier // Sets size of logo container
            .size(150.dp)
            .shadow(elevation = 8.dp, shape = CircleShape)
            .background(Color.White, shape = CircleShape)
            .clip(CircleShape)
            .alpha(alphaAnim) // Applies fade-in animation
    ) {
        Image(
            painter = painterResource(id = R.drawable.logoo), // Your logo
            contentDescription = "BrewMate Logo",
            modifier = Modifier // Sets image size
                .size(130.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    }
}







@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFF6D4C41)), // brown_background
        contentAlignment = Alignment.Center
    ) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.login3),
            contentDescription = "Splash Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Content on top
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            AnimatedSplashLogo()

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "BrewMate",
                fontSize = 36.sp,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(24.dp))

            CircularProgressIndicator(
                color = Color.White,
                strokeWidth = 4.dp
            )
        }


        // Navigate after 3 seconds using non-deprecated Handler
        Handler(Looper.getMainLooper()).postDelayed({ onTimeout() }, 3000)
    }
}
