package com.example.pet_task_app_2026.design

import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path


@Composable
fun BackgroundGradient(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {

        val w = size.width
        val h = size.height

        drawRect(
            color = Color(0xFFFFFFFF)
        )

        val lightPath = Path().apply {
            moveTo(0f, 0.2f * h)
            cubicTo(
                0.3f * w, 0.1f * h,
                0.4f * w, 0.6f * h,
                0.2f * w, h
            )
            lineTo(0f, h)
            close()
        }

        drawPath(
            path = lightPath,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF000000),
                    Color(0xFFFDFDFD)
                ),
                start = Offset(0f, 0f),
                end = Offset(w, h)
            )
        )

        val purplePath = Path().apply {
            moveTo(0.6f * w, 0f)
            cubicTo(
                0.8f * w, 0.2f * h,
                w, 0.3f * h,
                w, 0f
            )
            close()
        }

        drawPath(
            path = purplePath,
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF311EBA),
                    Color(0xFF1E136F)
                )
            )
        )
    }
}
