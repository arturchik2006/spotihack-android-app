package com.example.spotihack.Composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.spotihack.Data.PlayList
import com.example.spotihack.Data.TTrack

@Composable
fun PlayListItem(
    playList: PlayList,
    moveToTrackScreen:(String) -> Unit
) {
    val gradient = listOf(Color(0xFF6A5AE0), Color(0xFF9F7AEA))
    Box(
        modifier = Modifier
            .padding(20.dp)
            .size(150.dp)
            .clickable {moveToTrackScreen(playList.id)}
            .border(2.dp, color = Color(0x33FFFFFF))
            .background(Brush.verticalGradient(gradient))
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                modifier = Modifier.size(50.dp),
                imageVector = Icons.Default.Star,
                tint = Color.White,
                contentDescription = ""
            )
            Spacer(modifier = Modifier.height(5.dp))
            if (playList.favourite) {"Favourite tracks"} else {playList.name}?.let { Text(text = it, fontWeight = FontWeight.Bold, color = Color.White) }
            Spacer(modifier = Modifier.height(5.dp))
            Row {
                Text(text = playList.trackCount.toString(), color = Color(0xFFEDE7F6))
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = playList.durationSum.toString(), color = Color(0xFFEDE7F6))
            }


        }

    }
}