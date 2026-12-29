package com.example.meettheteam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val index = intent.getIntExtra("index", 0)
        val member = team.getOrElse(index) { team[0] }
        val prefs = getSharedPreferences("team", MODE_PRIVATE)

        setContent {
            var likes by remember { mutableIntStateOf(prefs.getInt("likes$index", 0)) }
            val grow = remember { Animatable(0f) }
            LaunchedEffect(Unit) {
                grow.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
            }
            AppTheme {
                Surface(Modifier.fillMaxSize()) {
                    Column(
                        Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(
                            Modifier.fillMaxWidth()
                                .background(headerBrush, RoundedCornerShape(28.dp))
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            TextButton(onClick = { finish() }, Modifier.align(Alignment.Start)) {
                                Text("← Back", color = Color.White)
                            }
                            Photo(member, 180.dp,
                                Modifier.scale(grow.value).border(4.dp, Color.White, CircleShape))
                            Spacer(Modifier.height(12.dp))
                            Text(member.name, color = Color.White, fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.headlineMedium)
                            Text(member.matric, color = Color.White)
                        }
                        listOf("👤 About me" to member.bio,
                            "💻 Tech interests" to member.interests,
                            "🎯 Career goal" to member.goal).forEach { (title, body) ->
                            Card(Modifier.fillMaxWidth()) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(title, color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold)
                                    Text(body, style = MaterialTheme.typography.bodyLarge)
                                }
                            }
                        }
                        Button(onClick = {
                            likes++
                            prefs.edit().putInt("likes$index", likes).apply()
                        }) { Text("👍 Endorse ($likes)") }
                    }
                }
            }
        }
    }
}