package com.shammah.smartsavesacco.viewmodel


import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProfileViewModel : ViewModel() {

    // Static profile data
    private val _fullName = MutableStateFlow("John Doe")
    val fullName: StateFlow<String> = _fullName

    private val _email = MutableStateFlow("john.doe@example.com")
    val email: StateFlow<String> = _email

    private val _phone = MutableStateFlow("+254 700 000000")
    val phone: StateFlow<String> = _phone

    private val _savings = MutableStateFlow("10,000")
    val savings: StateFlow<String> = _savings

    // Loading state if needed in the future
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // Logout function
    fun logout(onLoggedOut: () -> Unit) {
        // Clear any session or preferences if needed
        // For now, we just call the callback
        onLoggedOut()
    }

    // Optional: loadProfile function if you want to fetch real data
    fun loadProfile(memberNo: String) {
        // Here you could load profile from server or database
        // For now, we keep static data
    }
}
