package com.shammah.smartsavesacco.data

data class Transactions(
    val id: String = "",
    val memberNo: String = "",
    val type: String = "",
    val amount: Double = 0.0,
    val description: String = "",
    val timestamp: Long = System.currentTimeMillis()
)