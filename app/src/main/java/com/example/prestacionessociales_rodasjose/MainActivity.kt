package com.example.prestacionessociales_rodasjose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.prestacionessociales_rodasjose.ui.theme.PrestacionesScreen
import com.example.prestacionessociales_rodasjose.viewmodel.PrestacionesViewModel
import com.example.prestacionessociales_rodasjose.ui.theme.Prestaciones_RodasJoseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel = PrestacionesViewModel()
        setContent {
            Prestaciones_RodasJoseTheme {
                PrestacionesScreen(viewModel)
            }
        }
    }
}