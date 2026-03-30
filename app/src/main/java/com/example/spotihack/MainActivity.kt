package com.example.spotihack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.spotihack.Navigation.RootNavigation
import com.example.spotihack.ui.theme.SpotiHackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel : MainViewModel = viewModel()
            val playListViewModel: PlayListViewModel = viewModel()
            val getPlaylistByIdViewModel: GetPlaylistByIdViewModel = viewModel()

            SpotiHackTheme {
                RootNavigation(viewModel, playListViewModel,getPlaylistByIdViewModel)
            }
        }
    }
}

