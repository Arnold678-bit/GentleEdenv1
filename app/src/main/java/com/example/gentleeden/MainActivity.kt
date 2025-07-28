package com.example.gentleeden

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Scaffold
import androidx.navigation.compose.rememberNavController
import com.example.gentleeden.ui.theme.GentleEdenTheme
import com.example.gentleeden.ui.theme.screens.AppNavigation
import com.example.gentleeden.ui.theme.screens.HomePage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GentleEdenTheme {
                val navController = rememberNavController()
                Scaffold(){ innerPadding ->
                    HomePage(
                        navHostController = navController
                    )
                }
            }
        }
    }
}
