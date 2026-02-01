package com.example.pet_task_app_2026.database

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val taskDao: TaskDao
): ViewModel() {
    fun addTask(title: String) {
        viewModelScope.launch {
            taskDao.insertTask(
                TaskEntity(title = title)
            )
        }
    }
}