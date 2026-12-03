package com.example.wewq

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.wewq.ui.theme.WewqTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WewqTheme {
                WewqApp() // Вызываем наш вынесенный экран
            }
        }
    }
}