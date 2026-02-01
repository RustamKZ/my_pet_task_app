package com.example.pet_task_app_2026.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("tasks")
class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String
)