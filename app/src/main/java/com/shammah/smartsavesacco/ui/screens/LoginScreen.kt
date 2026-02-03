package com.shammah.smartsavesacco.ui.screens
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.shammah.smartsavesacco.viewmodel.AuthViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shammah.smartsavesacco.navigation.HOME_SCREEN_URL


@Composable
fun LoginScreen(navController: NavHostController) {
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(50.dp))

        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        val context = LocalContext.current

        Spacer(modifier = Modifier.height(50.dp))


        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(text = "Enter email...") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(50.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(text = "Enter password...") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        Spacer(modifier = Modifier.height(50.dp))


        Spacer(modifier = Modifier.height(50.dp))

        val authViewModel: AuthViewModel = viewModel() // No parameters


        Button(onClick = {
            authViewModel.login(
                email,
                password,
                onSuccess = {
                    Toast.makeText(context, "Login successful", Toast.LENGTH_SHORT).show()
                    navController.navigate(HOME_SCREEN_URL) {
                        popUpTo("login") { inclusive = true } // Prevent back navigation
                    }
                },
                onError = {
                    Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                }
            )
        }) {
            Text(text = "Login")
        }


        Spacer(modifier = Modifier.height(50.dp))

        Button(onClick = {
            navController.navigate(REGISTER_URL)
        }) {
            Text(text = "Register instead")
        }


    }
}


