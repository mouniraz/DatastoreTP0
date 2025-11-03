package com.example.datastoretp0


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudentViewModel(private val prefs: StudentPreferences) : ViewModel() {

    // Observe name as a StateFlow
    val studentName = prefs.studentName.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        ""
    )

    // Function to save name
    fun saveName(name: String) {
        viewModelScope.launch {
            prefs.saveStudentName(name)
        }
    }
}
