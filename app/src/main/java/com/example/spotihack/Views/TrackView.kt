package com.example.spotihack.Views

import android.widget.Toast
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.spotihack.Composables.DetailPlaylist
import com.example.spotihack.Composables.TopBarTrackView
import com.example.spotihack.Composables.Windows.AddTrackWindow
import com.example.spotihack.ViewModels.AddTrackInPlayListViewModel
import com.example.spotihack.ViewModels.GetPlaylistByIdViewModel
import com.example.spotihack.ViewModels.PlayListViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun TrackView(

    playListId: String,
    navController: NavController,
    viewModel: GetPlaylistByIdViewModel,
    viewPlayListModel: PlayListViewModel,
    addTrackInPlayListViewModel: AddTrackInPlayListViewModel,
) {
    val state = viewModel.getPlayListState.value
    val stateTrack = addTrackInPlayListViewModel.addTrackState.value
    val link = addTrackInPlayListViewModel.newTrackValue.value
    val gradient = listOf(
        Color(0xFF7B2FF7),
        Color(0xFF5A1FCF),
        Color(0xFF3A0CA3)
    )

    val scope = rememberCoroutineScope()

    val context = LocalContext.current
    val isWindowOpen = remember { mutableStateOf(false) }

    LaunchedEffect(playListId) {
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
                                scope.launch {
                                    isWindowOpen.value = false
                                    addTrackInPlayListViewModel.clearNewTrackValue()
                                }
                            },
                            onClicked = {
                                scope.launch {
                                    addTrackInPlayListViewModel.AddTrack(link,playListId)
                                    isWindowOpen.value = false
                                    viewModel.getPlaylistById(playListId)
                                    viewPlayListModel.fetchPlayLists()
                                    addTrackInPlayListViewModel.clearNewTrackValue()
                                }

                            },
                            viewModel = addTrackInPlayListViewModel,
                        )
                    }
                }
            }
        }
    }
}