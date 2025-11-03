package com.example.datastoretp0


import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

// Step 1: Create a DataStore instance for the Context
val Context.dataStore by preferencesDataStore("student_prefs")

class StudentPreferences(private val context: Context) {

    companion object {
        val STUDENT_NAME_KEY = stringPreferencesKey("student_name")
    }

    // Step 2: Function to save the student name
    suspend fun saveStudentName(name: String) {
        context.dataStore.edit { prefs ->
            prefs[STUDENT_NAME_KEY] = name
        }
    }

    // Step 3: Function to read the student name
    val studentName = context.dataStore.data
        .map { prefs ->
            prefs[STUDENT_NAME_KEY] ?: ""
        }
}
