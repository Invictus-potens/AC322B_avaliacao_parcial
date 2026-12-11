package com.example.gamenews.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import com.example.gamenews.R

@Composable
fun GameNewsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = colorResource(R.color.primary_purple),
            secondary = colorResource(R.color.accent_teal),
        ),
        content = content,
    )
}
