package com.example.spotihack.Views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.spotihack.Composables.DetailPlaylist
import com.example.spotihack.Composables.TopBarTrackView
import com.example.spotihack.Composables.Windows.AddTrackWindow
import com.example.spotihack.GetPlaylistByIdViewModel

@Composable
fun TrackView(

    playListId: String,
    navController: NavController,
    viewModel: GetPlaylistByIdViewModel,
) {
    val state = viewModel.getPlayListState.value

    val gradient = listOf(
        Color(0xFF7B2FF7),
        Color(0xFF5A1FCF),
        Color(0xFF3A0CA3)
    )

    val isWindowOpen = remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.getPlaylistById(playListId)
    }

    when {
        state.loading -> {
            Text("Loading...")
        }

        state.error != null -> {
            Text("Error: ${state.error}")
        }

        state.playList != null -> {

            val playList = state.playList

            Scaffold(
                topBar = {
                    TopBarTrackView(
                        title = playList?.name ?: "Playlist",
                        {
                            isWindowOpen.value = true
                        },
                        {
                            navController.navigateUp()
                        }
                    )
                }
            ) { paddingValues ->

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .background(Brush.verticalGradient(gradient)),
                ) {

                    DetailPlaylist(
                        morePlayList = playList
                    )

                    if (isWindowOpen.value) {
                        AddTrackWindow(
                            isOpen = true,
                            onCloseWindow = {
                                isWindowOpen.value = false
                            }
                        ) {}
                    }
                }
            }
        }
    }
}