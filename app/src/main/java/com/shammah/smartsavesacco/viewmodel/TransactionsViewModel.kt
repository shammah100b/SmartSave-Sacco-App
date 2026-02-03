package com.shammah.smartsavesacco.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.shammah.smartsavesacco.data.Transactions


class TransactionsViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    val transactions = mutableStateListOf<Transactions>()
    val isLoading = mutableStateOf(false)

    fun fetchTransactions(memberNo: String) {
        isLoading.value = true

        db.collection("transactions")
            .whereEqualTo("memberNo", memberNo)
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { result ->
                transactions.clear()
                for (doc in result) {
                    val transaction = doc.toObject(Transactions::class.java)
                        .copy(id = doc.id)
                    transactions.add(transaction)
                }
                isLoading.value = false
            }
            .addOnFailureListener {
                isLoading.value = false
            }
    }
}
