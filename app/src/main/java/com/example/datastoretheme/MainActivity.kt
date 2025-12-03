package com.example.datastoretheme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.datastoretheme.ui.theme.DatastorethemeTheme
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.launch
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.example.datastoretheme.data.ThemeDataStore


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dataStore = ThemeDataStore(this)

        setContent {
            val scope = rememberCoroutineScope()
            var selectedColor by remember { mutableStateOf(Color.White) }
            var appliedColor by remember { mutableStateOf(Color.White) }

            // Đọc lại màu đã lưu khi mở app
            LaunchedEffect(true) {
                dataStore.getTheme.collect { color ->
                    appliedColor = when (color) {
                        "Black" -> Color.Black
                        "Purple" -> Color(0xFFB388FF)
                        "Blue" -> Color(0xFF2196F3)
                        else -> Color.White
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(appliedColor),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    // Chọn màu
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(onClick = { selectedColor = Color.White }) {
                            Text("White")
                        }
                        Button(onClick = { selectedColor = Color.Black }) {
                            Text("Black")
                        }
                        Button(onClick = { selectedColor = Color(0xFFB388FF) }) {
                            Text("Purple")
                        }
                        Button(onClick = { selectedColor = Color(0xFF2196F3) }) {
                            Text("Blue")
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Apply
                    Button(onClick = {
                        appliedColor = selectedColor
                        scope.launch {
                            val colorName = when (selectedColor) {
                                Color.Black -> "Black"
                                Color(0xFFB388FF) -> "Purple"
                                Color(0xFF2196F3) -> "Blue"
                                else -> "White"
                            }
                            dataStore.saveTheme(colorName)
                        }
                    }) {
                        Text("Apply")
                    }
                }
            }
        }
    }
}