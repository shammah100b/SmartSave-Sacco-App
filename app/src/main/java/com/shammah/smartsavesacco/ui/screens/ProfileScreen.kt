package com.shammah.smartsavesacco.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController


import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text


@Composable
fun ProfileScreen(navController: NavHostController, memberNo: String) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("My Profile", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        // Static profile info
        Text("Full Name: John Doe")
        Text("Member No: $memberNo")
        Text("Email: john.doe@example.com")
        Text("Phone: +254 700 000000")
        Text("Savings Balance: KES 10,000")

        Spacer(modifier = Modifier.height(30.dp))

        // Logout Button
        Button(
            onClick = {
                // Navigate back to login screen
                navController.navigate("login") {
                    popUpTo(navController.graph.startDestinationId) { var inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}

