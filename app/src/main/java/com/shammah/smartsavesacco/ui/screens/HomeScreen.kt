package com.shammah.smartsavesacco.ui.screens


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.shammah.smartsavesacco.navigation.DEPOSIT_URL
import com.shammah.smartsavesacco.navigation.PROFILE_URL
import com.shammah.smartsavesacco.navigation.WITHDRAWAL_URL
import com.shammah.smartsavesacco.ui.components.HomeOptionCard
import com.shammah.smartsavesacco.ui.theme.GreenPrimary
import com.shammah.smartsavesacco.viewmodel.HomeViewModel


@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: HomeViewModel = viewModel()
) {

    val currentUser = FirebaseAuth.getInstance().currentUser

    // Load member details once
    LaunchedEffect(Unit) {
        currentUser?.uid?.let { uid ->
            viewModel.loadMember(uid)
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(36.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Welcome, ${viewModel.memberName}!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        HomeOptionCard("View Transactions") {
            navController.navigate("transactions/${viewModel.memberNo}")
        }

        HomeOptionCard("Apply for Loan") {
            navController.navigate("loan/${viewModel.memberNo}")
        }

        HomeOptionCard("Deposit") {
            navController.navigate("$DEPOSIT_URL/${viewModel.memberNo}")
        }

        HomeOptionCard("Withdraw") {
            navController.navigate("$WITHDRAWAL_URL/${viewModel.memberNo}")
        }
        HomeOptionCard("Profile") {
            navController.navigate("$PROFILE_URL/${viewModel.memberNo}")
        }

    }
}


@Composable
fun HomeOptionCard(
    title: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
