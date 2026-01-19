package com.iessanalberto.dam2.gestionies

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import com.iessanalberto.dam2.gestionies.navigation.AppNavigation
import com.iessanalberto.dam2.gestionies.ui.theme.GestionIESTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GestionIESTheme {
                AppNavigation()
            }
        }
    }
}
