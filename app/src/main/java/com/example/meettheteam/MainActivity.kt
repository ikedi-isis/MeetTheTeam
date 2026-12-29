package com.example.meettheteam

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                Surface(Modifier.fillMaxSize()) {
                    LazyColumn(
                        Modifier.safeDrawingPadding(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Column(
                                Modifier.fillMaxWidth()
                                    .background(headerBrush, RoundedCornerShape(28.dp))
                                    .padding(24.dp)
                            ) {
                                Text("Meet the Team", color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.headlineLarge)
                                Text("Tap a member to view their profile",
                                    color = Color.White)
                            }
                        }
                        item { QuoteCard() }
                        itemsIndexed(team) { index, member ->
                            Card(
                                onClick = {
                                    startActivity(Intent(this@MainActivity, ProfileActivity::class.java)
                                        .putExtra("index", index))
                                },
                                modifier = Modifier.fillMaxWidth(),
                                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                            ) {
                                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Photo(member, 56.dp)
                                    Spacer(Modifier.width(16.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(member.name, fontWeight = FontWeight.Bold,
                                            style = MaterialTheme.typography.titleMedium)
                                        Text(member.interests, style = MaterialTheme.typography.bodySmall)
                                    }
                                    Text("›", color = MaterialTheme.colorScheme.primary,
                                        style = MaterialTheme.typography.headlineMedium)
                                }
                            }
                        }
                        item { Guestbook() }
                    }
                }
            }
        }
    }
}