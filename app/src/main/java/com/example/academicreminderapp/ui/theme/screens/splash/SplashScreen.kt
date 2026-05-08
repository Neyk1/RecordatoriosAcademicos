package com.example.academicreminderapp.ui.theme.screens.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(onNext: () -> Unit) {

    val alpha = remember { Animatable(0f) }
    val scale = remember { Animatable(0.85f) }

    LaunchedEffect(Unit) {

        launch {
            alpha.animateTo(
                1f,
                animationSpec = tween(1000, easing = FastOutSlowInEasing)
            )
        }

        launch {
            scale.animateTo(
                1f,
                animationSpec = tween(1000, easing = OvershootInterpolator(1.5f).toEasing())
            )
        }

        delay(2800)
        onNext()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF4C6EF5),
                        Color(0xFF5A78F0)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .alpha(alpha.value)
                .scale(scale.value)
                .padding(horizontal = 24.dp)
        ) {

            // 🔵 LOGO ORIGINAL (SIN CAMBIOS)
            Icon(
                imageVector = Icons.Default.School,
                contentDescription = "App Logo",
                tint = Color.White,
                modifier = Modifier.size(100.dp)
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Título principal
            Text(
                text = "Academic Reminder",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Organiza tus estudios",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Universidad Estatal de Sonora",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Integrantes
            Text(
                text = "Integrantes:",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )

            val integrantes = listOf(
                "Jesus Abraham Palafox Felix",
                "Hiram Zuriel Fabian Leyva",
                "Dante Escalante Pinuela",
                "Noé Vladimir Albino Espindola",
                "Jonathan Amaya Figueroa"
            )

            integrantes.forEach {
                Text(
                    text = it,
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Maestro:\nMartin Humberto Anduaga Pinto",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }

        // 🔵 PUNTOS INFERIORES
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            repeat(3) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.White.copy(alpha = 0.8f), shape = androidx.compose.foundation.shape.CircleShape)
                )
            }
        }

        // 🔵 LOADING
        CircularProgressIndicator(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 25.dp)
                .size(32.dp),
            color = Color.White,
            strokeWidth = 2.5.dp
        )
    }
}

// Easing helper
private fun OvershootInterpolator(tension: Float) =
    android.view.animation.OvershootInterpolator(tension)

private fun android.view.animation.Interpolator.toEasing() =
    Easing { x -> getInterpolation(x) }