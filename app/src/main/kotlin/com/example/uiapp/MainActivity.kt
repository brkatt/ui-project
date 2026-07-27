package com.example.uiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.uiapp.ui.screens.DigitalClockScreen
import com.example.uiapp.ui.theme.UIAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UIAppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    DigitalClockScreen()
                }
            }
        }
    }
}