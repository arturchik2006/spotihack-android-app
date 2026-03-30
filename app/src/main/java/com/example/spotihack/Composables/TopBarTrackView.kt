package com.example.spotihack.Composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spotihack.Data.PlayList

@Composable
fun TopBarTrackView(
    title: String,
    isAddTrackWindowOpen:()-> Unit,
    navigateBack:()-> Unit
) {

    TopAppBar(
        modifier = Modifier.padding(top = 30.dp),
        navigationIcon = {
            IconButton(
                onClick = {navigateBack()}
            ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "back"
                    )
            }
        },
        actions = {
            IconButton(
                onClick = {isAddTrackWindowOpen()}) {
                Icon(
                    modifier = Modifier
                        .size(30.dp)
                        .background(Color(0xFFFF3D5A), shape = RoundedCornerShape(30)),

                    tint = Color.Yellow,
                 imageVector = Icons.Default.Add,
                    contentDescription = "addTrack"
                )
            }
        },
        title = { Text(title) },

    )
}