package com.example.pet_task_app_2026.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pet_task_app_2026.database.TaskViewModel

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: TaskViewModel = hiltViewModel()
) {
    var text by remember {mutableStateOf("")}
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(

        ) {
            Text(
                "HomeScreen",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
            Spacer(modifier.height(16.dp))
            Text(
                "Try to add a task!",
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            )
            TextField(
                value = text,
                onValueChange = {text = it},
                placeholder = {
                    Text("Enter a task")
                }
            )
            Spacer(modifier.height(16.dp))
            Button(
                onClick = {
                    viewModel.addTask(text)
                    text = ""
                },
                modifier = Modifier.width(100.dp)
            ) {
                Text("Add task", color = Color.Black, fontSize = 12.sp)
            }
        }
    }

}