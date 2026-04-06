package com.example.spotihack.ViewModels


import android.widget.Toast
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spotihack.Data.AddTrackRequest
import com.example.spotihack.Data.ApiService
import com.example.spotihack.Data.playListService
import kotlinx.coroutines.launch

class AddTrackInPlayListViewModel: ViewModel() {


    private val _newTrackValue = mutableStateOf("")
    val newTrackValue: State<String> = _newTrackValue

    fun newTrack(newTrack: String){
        _newTrackValue.value = newTrack
    }

    fun clearNewTrackValue(){
        _newTrackValue.value = ""
    }

    private val _addTrackState = mutableStateOf(AddTrackState())
    val addTrackState: State<AddTrackState> = _addTrackState

     fun AddTrack(
         link: String,
        playlistId:String,
        ){
            viewModelScope.launch {
                try {

                    playListService.addNewTrackInPlayList(
                        request = AddTrackRequest(link,playlistId)
                    )

                }catch (
                    e: Exception
                ){

                    _addTrackState.value = _addTrackState.value.copy(
                        loading = false,
                        error = e.message
                    )

                }


                }
    }


    data class AddTrackState(
        val loading: Boolean = true,
        val error: String? = null,
    )

}