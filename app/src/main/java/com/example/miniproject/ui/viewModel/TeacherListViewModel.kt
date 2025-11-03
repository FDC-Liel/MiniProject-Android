package com.example.miniproject.ui.viewModel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.miniproject.data.model.Teacher
import com.example.miniproject.data.repository.TeacherRepository
import kotlinx.coroutines.launch

// Define states for the UI
sealed class TeacherListUiState {
    object Loading : TeacherListUiState()
    data class Success(val teachers: List<Teacher>) : TeacherListUiState()
    data class Error(val message: String) : TeacherListUiState()
}

class TeacherListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TeacherRepository(application.applicationContext)

    // The Fragment will observe this LiveData for UI updates.
    private val _uiState = MutableLiveData<TeacherListUiState>()
    val uiState: LiveData<TeacherListUiState> = _uiState

    // Function to trigger data fetching.
    fun loadTeachers() {
        // Launch a coroutine in the ViewModel's scope.
        // This coroutine is automatically cancelled if the ViewModel is cleared.
        viewModelScope.launch {
            // Set the UI state to Loading before starting the network call.
            _uiState.value = TeacherListUiState.Loading
            try {
                // Call the repository's suspend function.
                val teachers = repository.getTeachers()
                Log.d("TeacherListViewModel", "Successfully fetched: $teachers")
                // If successful, update the state with the data.
                _uiState.value = TeacherListUiState.Success(teachers)
            } catch (e: Exception) {
                Log.e("TeacherListViewModel", "Error fetching teachers", e)
                // If any exception occurs, update the state with an error message.
                _uiState.value = TeacherListUiState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }
}