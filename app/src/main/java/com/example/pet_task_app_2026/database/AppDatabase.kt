package com.example.pet_task_app_2026.database
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pet_task_app_2026.database.TaskDao
import com.example.pet_task_app_2026.database.TaskEntity

@Database(
    entities = [TaskEntity::class],
    version = 1,
    exportSchema = false
)

abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}