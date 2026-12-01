package com.example.graderecordmanagement.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PrimaryPink,
    background = BackgroundPink,
    surface = White,
    onPrimary = White,
    onBackground = DarkText,
    onSurface = DarkText
)

@Composable
fun GradeRecordManagementTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}