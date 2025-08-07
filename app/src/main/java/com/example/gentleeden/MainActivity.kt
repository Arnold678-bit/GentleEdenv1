package com.example.gentleeden

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize // Added for Scaffold content
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier // Added for Scaffold content
import androidx.navigation.NavHostController
// import androidx.navigation.Navigation // This import is for the Navigation component framework, not your composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gentleeden.ui.screens.LoginScreen // Assuming this path is correct
import com.example.gentleeden.ui.theme.GentleEdenTheme
import com.example.gentleeden.ui.theme.screens.HomePage // Assuming this path is correct

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Get login state
        val sharedPrefs = getSharedPreferences("login_prefs", Context.MODE_PRIVATE)
        val isLoggedIn = sharedPrefs.getBoolean("loggedIn", false)
        val startDestination = if (isLoggedIn) GentleEdenScreen.Home.route else GentleEdenScreen.Login.route

        setContent {
            GentleEdenTheme {
                val navController = rememberNavController()

                Scaffold(
                    // You might want to add a TopBar or BottomBar here if needed
                ) { innerPadding ->
                    AppNavigation( // Changed the name to avoid conflict with framework
                        navController = navController,
                        innerPadding = innerPadding,
                        startDestination = startDestination
                    )
                }
            }
        }
    }
}

// It's good practice to define your routes in a sealed class or object
sealed class GentleEdenScreen(val route: String) {
    object Login : GentleEdenScreen("login")
    object Home : GentleEdenScreen("home")
    // Add other screens here
}

@Composable
fun AppNavigation( // Renamed to AppNavigation to avoid confusion
    navController: NavHostController,
    innerPadding: PaddingValues,
    startDestination: String // Pass the start destination as a parameter
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = Modifier
            .fillMaxSize() // Fill the available space given by Scaffold
            .padding(innerPadding) // Apply padding from Scaffold
    ) {
        composable(GentleEdenScreen.Login.route) {
            LoginScreen(navController = navController) // Pass navController if LoginScreen needs it
        }
        composable(GentleEdenScreen.Home.route) {
            HomePage(navHostController = navController) // Pass navController if HomePage needs it
        }
        // Add other composable destinations here
    }
}
