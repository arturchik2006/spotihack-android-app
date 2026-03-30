package com.example.spotihack.Navigation

import androidx.annotation.DrawableRes
import com.example.spotihack.R

sealed class Screen(
    val title: String,
    val route: String,
){
    object RegistrationView : Screen(title = "registration", route = "registration")
    object HomeView: Screen(title = "HomeView", route = "MainView")
    object TrackView: Screen(title = "TrackView", route = "TrackView")
    sealed class DrawerScreen(val dTitle:String, val dRoute:String, @DrawableRes val dIcon: Int ):
        Screen(title = dTitle, route = dRoute){

        object DrawerAccount : DrawerScreen(
            "Account",
            "account",
            R.drawable.ic_account_box
        )

        object DrawerMyPlaylists: DrawerScreen(
            dTitle = "My Playlists",
            dRoute = "myPlaylists",
            R.drawable.ic_playlist
        )
        object DrawerAboutUs : DrawerScreen(
            "About Us",
            "aboutUs",
            R.drawable.ic_info
        )


        }


}

val drawerListRoutes = listOf(
    Screen.DrawerScreen.DrawerMyPlaylists,
    Screen.DrawerScreen.DrawerAccount,
    Screen.DrawerScreen.DrawerAboutUs
)