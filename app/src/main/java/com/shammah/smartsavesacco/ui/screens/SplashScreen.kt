package com.shammah.smartsavesacco.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.shammah.smartsavesacco.navigation.HOME_SCREEN_URL
import com.shammah.smartsavesacco.navigation.LOGIN_URL
import com.shammah.smartsavesacco.navigation.SPLASH_SCREEN_URL
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    val context = LocalContext.current

    // Show splash screen UI
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "SmartSave Sacco",
            style = MaterialTheme.typography.headlineLarge.copy(color = Color.White)
        )
    }

    // Check Firebase login status
    LaunchedEffect(Unit) {
        delay(2000) // Optional: show splash for 2 seconds

        val currentUser = FirebaseAuth.getInstance().currentUser

        if (currentUser != null) {
            // User is already logged in, go to HomeScreen
            navController.navigate(HOME_SCREEN_URL) {
                popUpTo(SPLASH_SCREEN_URL) { inclusive = true }
            }
        } else {
            // User not logged in, go to LoginScreen
            navController.navigate(LOGIN_URL) {
                popUpTo(SPLASH_SCREEN_URL) { inclusive = true }
            }
        }
    }
}
