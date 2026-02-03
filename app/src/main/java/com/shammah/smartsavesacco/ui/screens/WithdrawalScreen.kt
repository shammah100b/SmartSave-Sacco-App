package com.shammah.smartsavesacco.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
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
import com.shammah.smartsavesacco.viewmodel.WithdrawalViewModel

@Composable
fun WithdrawalScreen(
    navController: NavHostController,
    memberNo: String,
    viewModel: WithdrawalViewModel = viewModel()
) {
    var amount by remember { mutableStateOf("") }
    var method by remember { mutableStateOf("MPESA") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(26.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Withdraw Funds", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Withdrawal Method")

        Spacer(modifier = Modifier.height(10.dp))

        Row {
            listOf("MPESA", "CASH", "BANK").forEach {
                Button(
                    onClick = { method = it },
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(it)
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                viewModel.withdraw(
                    memberNo = memberNo,
                    amount = amount.toDoubleOrNull() ?: 0.0,
                    method = method,
                    onSuccess = {
                        Toast.makeText(context, "Withdrawal successful", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    },
                    onError = {
                        Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                    }
                )
            }
        ) {
            Text("Confirm Withdrawal")
        }
    }
}
