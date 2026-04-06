package com.example.spotihack.Composables.Buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AddPlaylistButton(
    onClicked: () -> Unit
) {
    val gradient = listOf(Color(0xFFFF8A80),Color(0xFFFF5252))
    FloatingActionButton(
        onClick = {
            onClicked()},
        containerColor = Color.Transparent,
        elevation =  FloatingActionButtonDefaults.elevation(defaultElevation = 0.dp)
    ) {
        Box(
            modifier = Modifier
                .size(66.dp)
                .background(
                    brush = Brush.linearGradient(gradient),
                    shape = RoundedCornerShape(50)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier.size(35.dp),
                imageVector = Icons.Default.Add,
                contentDescription = "Add playlist.",
                tint = Color.White
            )
        }
    }
}