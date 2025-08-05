package com.example.gentleeden

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Scaffold
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gentleeden.ui.screens.LoginScreen
import com.example.gentleeden.ui.theme.GentleEdenTheme
import com.example.gentleeden.ui.theme.screens.HomePage

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Get login state
        val sharedPrefs = getSharedPreferences("login_prefs", MODE_PRIVATE)
        val isLoggedIn = sharedPrefs.getBoolean("loggedIn", false)

        setContent {
            GentleEdenTheme {
                val navController = rememberNavController()

                Scaffold {
                    NavHost(
                        navController = navController,
                        startDestination = if (isLoggedIn) "home" else "login"
                    ) {
                        composable("login") {
                            LoginScreen(navController)
                        }
                        composable("home") {
                            HomePage(navHostController = navController)
                        }
                    }
                }
            }
        }
    }
}
