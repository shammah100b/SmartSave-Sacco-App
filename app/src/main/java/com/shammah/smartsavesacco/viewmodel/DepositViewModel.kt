package com.shammah.smartsavesacco.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.functions.FirebaseFunctions
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow




class DepositViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()
    private val functions: FirebaseFunctions = FirebaseFunctions.getInstance()


    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun deposit(
        memberNo: String,
        phone: String,
        amount: Double,
        method: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (memberNo.isBlank() || amount <= 0 || phone.isBlank()) {
            onError("Invalid deposit details")
            return
        }

        _isLoading.value = true

        if (method.equals("Mpesa", ignoreCase = true)) {
            // Trigger STK Push via Cloud Function
            triggerStkPush(memberNo, phone, amount, onSuccess, onError)
        } else {
            // Other payment methods (e.g., Cash)
            saveDepositToFirestore(memberNo, amount, method, onSuccess, onError)
        }
    }

    private fun saveDepositToFirestore(
        memberNo: String,
        amount: Double,
        method: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val deposit = hashMapOf(
            "memberNo" to memberNo,
            "amount" to amount,
            "method" to method,
            "type" to "deposit",
            "status" to "success",
            "timestamp" to FieldValue.serverTimestamp()
        )

        db.collection("transactions")
            .add(deposit)
            .addOnSuccessListener {
                _isLoading.value = false
                onSuccess()
            }
            .addOnFailureListener { e ->
                _isLoading.value = false
                onError(e.message ?: "Deposit failed")
            }
    }

    private fun triggerStkPush(
        memberNo: String,
        phone: String,
        amount: Double,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val data = hashMapOf(
            "memberNo" to memberNo,
            "phone" to phone,
            "amount" to amount
        )

        functions
            .getHttpsCallable("stkPush")
            .call(data)
            .addOnSuccessListener {
                _isLoading.value = false
                onSuccess() // You can update UI to show "Check your phone for PIN"
            }
            .addOnFailureListener { e ->
                _isLoading.value = false
                onError(e.message ?: "STK Push failed")
            }
    }
}

