package com.example.spotihack

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spotihack.Data.MorePlayList
import com.example.spotihack.Data.playListService
import kotlinx.coroutines.launch

class GetPlaylistByIdViewModel: ViewModel() {

    init {
        getPlaylistById("\"743c48f4-c7e6-46cb-b4ac-54173240381f\"")
    }

    private val _getPlayListState = mutableStateOf(GetPlayListState(
        playList = null,
    ))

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