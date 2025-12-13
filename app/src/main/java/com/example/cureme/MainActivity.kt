package com.example.cureme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.cureme.presentation.root_navigation.NavigationRoot
import com.example.cureme.ui.theme.CureMeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CureMeTheme {
                NavigationRoot()
            }
        }
    }
}