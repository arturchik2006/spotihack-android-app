package com.example.spotihack.ViewModels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spotihack.Data.PlayList
import com.example.spotihack.Data.playListService
import kotlinx.coroutines.launch
import java.lang.Exception

class PlayListViewModel: ViewModel() {

    init {
        fetchPlayLists()
    }
    private val _playListState = mutableStateOf(PlayListState())

    val playListState: State<PlayListState> = _playListState

      fun fetchPlayLists(){
        viewModelScope.launch {
            try {
                val response = playListService.getPlayLists()
                _playListState.value = _playListState.value.copy(
                    loading = false,
                    list = response,
                    error = null,
                )

            }catch (e: Exception){
                _playListState.value = _playListState.value.copy(
                    loading = false,
                    error = e.message
                )
            }
        }
    }



    data class PlayListState(
        var loading: Boolean = true,
        var list: List<PlayList> = emptyList(),
        var error: String? = null,
    )

}