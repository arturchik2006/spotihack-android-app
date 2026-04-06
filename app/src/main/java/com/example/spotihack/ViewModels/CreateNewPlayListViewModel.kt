package com.example.spotihack.ViewModels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spotihack.Composables.Windows.CreateANewPlaylist
import com.example.spotihack.Data.CreateNewPlayList
import com.example.spotihack.Data.playListService
import kotlinx.coroutines.launch

class CreateNewPlayListViewModel: ViewModel() {


    private val _newPlayListValue = mutableStateOf("")

    val newPlayListValue: State<String> = _newPlayListValue

    fun newPlayList(newName: String){
        _newPlayListValue.value = newName
    }

    fun clearNewPlayList(){
        _newPlayListValue.value = ""
    }

    private val _createState = mutableStateOf(CreateState())
    val createState: State<CreateState> = _createState


    fun createPlayList(name: String){
        viewModelScope.launch {
                try {
                    playListService.createNewPlayList(
                        CreateNewPlayList(name)
                    )
                }catch (e: Exception){
                    _createState.value = _createState.value.copy(
                        loading = false,
                        error = e.message
                    )
                }
        }
    }


    data class CreateState(
        val loading: Boolean = true,
        val error: String? = null,
    )


}