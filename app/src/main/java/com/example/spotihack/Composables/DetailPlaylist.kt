package com.example.spotihack.Composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.spotihack.Data.MorePlayList
import com.example.spotihack.Data.PlayList

@Composable
fun DetailPlaylist(
    morePlayList: MorePlayList?,
){
    if (morePlayList == null) return

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {


        LazyColumn(
            Modifier.height(300.dp)
        ) {
            items(morePlayList.tracks?: emptyList()) { track ->
                Text(track.name?: "No name")
                Text(track.status?: "No status")
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            Text(text = morePlayList.name ?: "Unknown Playlist")
            Spacer(modifier = Modifier.height(15.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.MusicNote,
                        contentDescription = "musicNote"
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = morePlayList.trackCount.toString(), color = Color.White)
                }
                Spacer(modifier = Modifier.width(10.dp))
                Icon(
                    imageVector = Icons.Default.Tv,
                    contentDescription = "videoIcon"
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = morePlayList.durationSum?.toString() ?: "0", color = Color.White)
                Spacer(modifier = Modifier.width(10.dp))
            }

            Spacer(modifier = Modifier.height(15.dp))

            TextButton(
                modifier = Modifier
                    .background(Color(0xFF1DB954), shape = RoundedCornerShape(10)),
                shape = RoundedCornerShape(10),
                onClick = {}
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text("Play All", fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}