package com.shammah.smartsavesacco.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore

class WithdrawalViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    fun withdraw(
        memberNo: String,
        amount: Double,
        method: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (memberNo.isBlank() || amount <= 0) {
            onError("Invalid withdrawal details")
            return
        }

        val withdrawal = hashMapOf(
            "memberNo" to memberNo,
            "amount" to amount,
            "method" to method,
            "type" to "withdrawal",
            "timestamp" to FieldValue.serverTimestamp()
        )

        db.collection("withdrawals")
            .add(withdrawal)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener {
                onError(it.message ?: "Withdrawal failed")
            }
    }
}
