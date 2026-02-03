package com.shammah.smartsavesacco.ui.screens



import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shammah.smartsavesacco.data.Transactions
import com.shammah.smartsavesacco.viewmodel.TransactionsViewModel
import java.util.*

@Composable
fun TransactionsScreen(
    memberNo: String,
    transactionViewModel: TransactionsViewModel = viewModel()
) {
    val transactions = transactionViewModel.transactions
    val isLoading = transactionViewModel.isLoading.value

    // Fetch transactions when this screen opens
    LaunchedEffect(Unit) {
        transactionViewModel.fetchTransactions(memberNo)
    }

    Column(modifier = Modifier.fillMaxSize().padding(46.dp)) {
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else if (transactions.isEmpty()) {
            Text(
                text = "No transactions found",
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        } else {
            LazyColumn {
                items(transactions) { transaction ->
                    TransactionItem(transaction = transaction)
                }
            }
        }
    }
}

@Composable
fun TransactionItem(transaction: Transactions) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Type: ${transaction.type}")
            Text(text = "Amount: ${transaction.amount}")
            Text(text = "Description: ${transaction.description}")
            Text(text = "Date: ${Date(transaction.timestamp).toLocaleString()}")
        }
    }
}
