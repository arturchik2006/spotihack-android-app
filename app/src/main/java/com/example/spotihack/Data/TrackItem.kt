package com.example.spotihack.Data

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun TrackItem(tTrack: TTrack){
    Row(modifier = Modifier.fillMaxWidth()) {
        Column {
            Text(text = tTrack.name)
            Text(text = tTrack.duration.toString())
        }
        Column {
            Text(text = tTrack.createdAt)
            Text(text = tTrack.videoId)
        }
    }
}