package com.shammah.smartsavesacco.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore


class HomeViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    var memberNo by mutableStateOf("")
        private set

    var memberName by mutableStateOf("Member")
        private set

    fun loadMember(uid: String) {
        db.collection("Members")
            .whereEqualTo("uid", uid)
            .get()
            .addOnSuccessListener { snapshot ->
                if (!snapshot.isEmpty) {
                    val doc = snapshot.documents[0]
                    memberNo = doc.getString("memberNo") ?: ""
                    memberName = doc.getString("name") ?: "Member"
                }
            }
    }
}
