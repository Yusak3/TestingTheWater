package com.example.testingthewater

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.testingthewater.ui.compose.MainScreen
import com.example.testingthewater.ui.theme.TestingTheWaterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestingTheWaterTheme {
                MainScreen()
            }
        }
    }
}
