package com.example.meettheteam

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.edit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.URL

// Live quote of the day over HTTP, off the main thread
@Composable
fun QuoteCard() {
    var quote by rememberSaveable { mutableStateOf("") }
    LaunchedEffect(Unit) {
        if (quote.isEmpty()) {
            quote = withContext(Dispatchers.IO) {
                try {
                    val json = URL("https://zenquotes.io/api/today").readText()
                    val item = JSONArray(json).getJSONObject(0)
                    "“${item.getString("q")}” - ${item.getString("a")}\n(zenquotes.io)"
                } catch (_: Exception) {
                    "Could not load the quote. Check your internet."
                }
            }
        }
    }
    Card(Modifier.fillMaxWidth()) {
        Text(quote.ifEmpty { "Loading quote..." }, Modifier.padding(16.dp))
    }
}

// Comments saved on the phone with SharedPreferences (local storage)
@Composable
fun Guestbook() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("team", Context.MODE_PRIVATE) }
    var saved by remember { mutableStateOf(prefs.getString("guestbook", "") ?: "") }
    var text by rememberSaveable { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Guestbook", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Leave a comment") },
        )
        Button(
            onClick = {
                if (text.isNotBlank()) {
                    saved = "• ${text.trim()}\n$saved"
                    prefs.edit { putString("guestbook", saved) }
                    text = ""
                }
            },
        ) {
            Text("Post")
        }
        if (saved.isNotEmpty()) {
            Text(saved)
        }
    }
}
