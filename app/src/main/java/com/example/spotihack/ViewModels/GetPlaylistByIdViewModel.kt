package com.example.spotihack.ViewModels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spotihack.Data.MorePlayList
import com.example.spotihack.Data.playListService
import kotlinx.coroutines.launch

class GetPlaylistByIdViewModel: ViewModel() {


    init {
        getPlaylistById("")
    }

    private val _getPlayListState = mutableStateOf(
        GetPlayListState(
            playList = null,
        )
    )

    val getPlayListState : State<GetPlayListState> = _getPlayListState
     fun getPlaylistById(id: String){
        viewModelScope.launch {
            try {
                val result = playListService.getPlayListById(id)

                _getPlayListState.value = _getPlayListState.value.copy(
                    loading = false,
                    playList = result,
                    error = null,
                )
            }catch (e: Exception){
                _getPlayListState.value = _getPlayListState.value.copy(
                    loading = false,
                    error = e.message
                )
            }
        }
    }







    data class GetPlayListState(
        var loading: Boolean = true,
        var playList: MorePlayList? = null,
        var error: String? = null,
    )

}