package com.example.spotihack.Navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spotihack.DrawerScreens.AboutUsView
import com.example.spotihack.DrawerScreens.AccountView
import com.example.spotihack.DrawerScreens.MyPlaylists
import com.example.spotihack.MainViewModel
import com.example.spotihack.ViewModels.PlayListViewModel
import com.example.spotihack.Views.TrackView

@Composable
fun Navigation(
    paddingValues: PaddingValues,
    viewModel: PlayListViewModel,
    navController: NavHostController = rememberNavController(),
    rootNavController: NavHostController,
){


    NavHost(navController, startDestination = Screen.DrawerScreen.DrawerMyPlaylists.route){





        composable(route = Screen.DrawerScreen.DrawerMyPlaylists.route) {
            MyPlaylists(paddingValues,viewModel){
                rootNavController.currentBackStackEntry?.savedStateHandle?.set("playListId",it)
                rootNavController.navigate(Screen.TrackView.route)

            }
        }

        composable(route = Screen.DrawerScreen.DrawerAccount.route) {
            AccountView(paddingValues)
        }

        composable(route = Screen.DrawerScreen.DrawerAboutUs.route) {
            AboutUsView(paddingValues)
        }





    }

}