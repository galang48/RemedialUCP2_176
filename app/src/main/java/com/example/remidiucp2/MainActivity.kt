package com.example.remidiucp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.remidiucp2.ui.PerpustakaanApp
import com.example.remidiucp2.ui.theme.RemidiUCP2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RemidiUCP2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PerpustakaanApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}