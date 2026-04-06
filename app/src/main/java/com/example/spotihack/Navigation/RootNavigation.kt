package com.example.spotihack.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spotihack.ViewModels.GetPlaylistByIdViewModel
import com.example.spotihack.MainViewModel
import com.example.spotihack.ViewModels.AddTrackInPlayListViewModel
import com.example.spotihack.ViewModels.CreateNewPlayListViewModel
import com.example.spotihack.ViewModels.PlayListViewModel
import com.example.spotihack.Views.MainView
import com.example.spotihack.Views.RegistrationView
import com.example.spotihack.Views.TrackView

@Composable
fun RootNavigation(
    viewModel: MainViewModel,
    playListViewModel: PlayListViewModel,
getPlaylistByIdViewModel: GetPlaylistByIdViewModel,
    addTrackInPlayListViewModel: AddTrackInPlayListViewModel,
    createNewPlayListViewModel: CreateNewPlayListViewModel

){
    val rootNavController = rememberNavController()
    NavHost(
        navController = rootNavController,
        startDestination = Screen.RegistrationView.route
    ){

        composable(Screen.RegistrationView.route){
            RegistrationView(
                onRegistrationClick = {
                    rootNavController.navigate(Screen.HomeView.route) {
                        popUpTo(Screen.RegistrationView.route) {
                            inclusive = true
                        }
                    }
                },
                onLogInClick = {
                    rootNavController.navigate(Screen.HomeView.route) {
                        popUpTo(Screen.RegistrationView.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Screen.HomeView.route) {
            MainView(viewModel,playListViewModel,rootNavController, createNewPlayListViewModel =createNewPlayListViewModel ) {
                rootNavController.navigate(route = Screen.RegistrationView.route) {
                    popUpTo(route = Screen.HomeView.route) {
                        inclusive = true
                    }
                }
            }
        }
        composable(route = Screen.TrackView.route){
            val playListId = rootNavController.previousBackStackEntry?.savedStateHandle?.get<String>("playListId") ?: ""
            TrackView(
                playListId,
                rootNavController,
                getPlaylistByIdViewModel,
                playListViewModel,
                addTrackInPlayListViewModel
            )
        }


    }
}