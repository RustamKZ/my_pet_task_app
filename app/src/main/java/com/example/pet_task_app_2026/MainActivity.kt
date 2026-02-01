package com.example.pet_task_app_2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.pet_task_app_2026.ui.theme.Pet_task_app_2026Theme
import com.example.pettaskapp.navigation.AppNavHost
import com.example.pettaskapp.navigation.Screen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            Pet_task_app_2026Theme() {
                AppNavHost(
                    navController = navController,
                    startDestination = Screen.Start.route
                )
            }
        }
    }
}