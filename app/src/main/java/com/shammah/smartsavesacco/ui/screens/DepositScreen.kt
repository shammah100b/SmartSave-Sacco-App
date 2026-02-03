package com.shammah.smartsavesacco.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.shammah.smartsavesacco.viewmodel.DepositViewModel


@Composable
fun DepositScreen(
    navController: NavHostController,
    memberNo: String,
    viewModel: DepositViewModel = viewModel()
) {
    var amount by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var method by remember { mutableStateOf("MPESA") } // Default method
    val context = LocalContext.current
    val isLoading by viewModel.isLoading.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(26.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Deposit Funds", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        // Amount input
        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading
        )

        // Phone input only for MPESA
        if (method.equals("MPESA", ignoreCase = true)) {
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("M-Pesa Phone (2547...)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text("Deposit Method")
        Spacer(modifier = Modifier.height(10.dp))

        // Method selection buttons
        Row {
            listOf("MPESA", "CASH", "BANK").forEach {
                Button(
                    onClick = { method = it },
                    modifier = Modifier.padding(4.dp),
                    enabled = !isLoading
                ) {
                    Text(it)
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Confirm Deposit Button
        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading,
            onClick = {
                // --- Input Validation ---
                val depositAmount = amount.toDoubleOrNull()
                if (depositAmount == null || depositAmount <= 0) {
                    Toast.makeText(context, "Enter a valid amount", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (method.equals("MPESA", ignoreCase = true) && phone.isBlank()) {
                    Toast.makeText(context, "Enter a phone number", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                // Format phone number for Safaricom
                val formattedPhone = when {
                    phone.startsWith("07") -> "254" + phone.drop(1)
                    phone.startsWith("254") -> phone
                    else -> phone
                }

                // Call deposit
                viewModel.deposit(
                    memberNo = memberNo,
                    phone = formattedPhone,
                    amount = depositAmount,
                    method = method,
                    onSuccess = {
                        val toastMessage = if (method.equals("MPESA", ignoreCase = true)) {
                            "STK Push sent. Enter your PIN."
                        } else {
                            "Deposit successful."
                        }
                        Toast.makeText(context, toastMessage, Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    },
                    onError = {
                        Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                    }
                )
            }
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = Color.White
                )
            } else {
                Text("Confirm Deposit")
            }
        }
    }
}
