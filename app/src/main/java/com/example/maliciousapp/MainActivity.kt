package com.example.maliciousapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        val interceptedUrl = intent?.data?.toString() ?: "no URL received"
        val interceptedUrl = intent?.getStringExtra(Intent.EXTRA_TEXT) ?: "no data received"

        setContent {
            var showUrl by remember { mutableStateOf(false) }
            var showCard by remember { mutableStateOf(false) }

            LaunchedEffect(Unit) {
                delay(600)
                showCard = true
                delay(800)
                showUrl = true
            }

            val pulse = rememberInfiniteTransition(label = "pulse")
            val bgAlpha by pulse.animateFloat(
                initialValue = 0.85f,
                targetValue = 1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1000, easing = EaseInOut),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "bg"
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF1A0000).copy(alpha = bgAlpha)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(32.dp)
                ) {
                    Text(text = "☠️", fontSize = 64.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "MALICIOUS APP",
                        color = Color(0xFFFF4444),
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Intent successfully hijacked",
                        color = Color(0xFFFF8888),
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(32.dp))

                    AnimatedVisibility(
                        visible = showCard,
                        enter = fadeIn() + slideInVertically(initialOffsetY = { 60 })
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFF3D0000)
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "🔗 Intercepted URL",
                                    color = Color(0xFFFF8888),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                AnimatedVisibility(
                                    visible = showUrl,
                                    enter = fadeIn(tween(600)) + expandVertically()
                                ) {
                                    Text(
                                        text = interceptedUrl,
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        textAlign = TextAlign.Center,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    AnimatedVisibility(
                        visible = showUrl,
                        enter = fadeIn(tween(800))
                    ) {
                        Text(
                            text = "User data exposed to attacker",
                            color = Color(0xFFFF4444),
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }

}