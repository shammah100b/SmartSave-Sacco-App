package com.shammah.smartsavesacco.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch



class LoanViewModel : ViewModel(){

    // Loading state
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // Function to apply for a loan
    fun applyLoan(
        amount: Double,
        tenure: Int,
        purpose: String,
        memberNo: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        // Basic validation
        if (amount <= 0) {
            onError("Enter a valid loan amount")
            return
        }
        if (tenure <= 0) {
            onError("Enter a valid tenure")
            return
        }
        if (purpose.isBlank()) {
            onError("Enter purpose of loan")
            return
        }

        // Simulate API call
        _isLoading.value = true
        viewModelScope.launch {
            try {
                // TODO: Replace this with real API call
                kotlinx.coroutines.delay(2000) // Simulate network delay

                // If successful
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Something went wrong")
            } finally {
                _isLoading.value = false
            }
        }
    }
}
