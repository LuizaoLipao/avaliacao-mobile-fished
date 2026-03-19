package com.example.avaliaomobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel


import com.example.avaliaomobile.ui.theme.AvaliacaoMobileTheme
import com.example.avaliaomobile.ui.TipScreen
import com.example.avaliaomobile.viewmodel.TipViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AvaliacaoMobileTheme {

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TipScreen(viewModel = viewModel<TipViewModel>(), modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}