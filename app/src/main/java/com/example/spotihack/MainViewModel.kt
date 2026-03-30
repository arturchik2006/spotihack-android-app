package com.example.spotihack

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.spotihack.Navigation.Screen

class MainViewModel: ViewModel() {

    private val _currentScreen : MutableState<Screen> = mutableStateOf(Screen.DrawerScreen.DrawerMyPlaylists)

    val currentScreen : State<Screen> = _currentScreen

    private val _isOpenAddANewPlaylist = mutableStateOf(false)

    val isOpenAddANewPlaylist : State<Boolean> = _isOpenAddANewPlaylist

    fun openAddANewPlaylist(){
        _isOpenAddANewPlaylist.value = true
    }

    fun closeAddANewPlaylist(){
        _isOpenAddANewPlaylist.value = false
    }

    private var _isLogOutMenuOpen = mutableStateOf(false)
    val isLogOutMenuOpen : State<Boolean> = _isLogOutMenuOpen

    fun openLogOutWindow(){
        _isLogOutMenuOpen.value = true
    }
    fun closeLogOutWindow(){
        _isLogOutMenuOpen.value = false
    }

}