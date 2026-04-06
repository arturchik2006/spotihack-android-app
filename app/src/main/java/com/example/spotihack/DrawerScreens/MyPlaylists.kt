package com.example.spotihack.DrawerScreens

import androidx.compose.foundation.background

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues

import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import com.example.spotihack.Composables.PlayListItem
import com.example.spotihack.Data.PlayList

import com.example.spotihack.ViewModels.PlayListViewModel


@Composable
fun MyPlaylists(
    paddingValues: PaddingValues,
    viewModel: PlayListViewModel,
    moveToTrackScreen:(String)-> Unit
){

    val viewState = viewModel.playListState.value



    val gradient = listOf(Color(0xFFF6F3FF),
        Color(0xFFEDE7F6),
        Color(0xFFE3D5FF))
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .background(Brush.verticalGradient(gradient))
    ) {

        if (viewState.error == null){
            LazyVerticalGrid(

                columns = GridCells.Fixed(2)
            ) {
                items(viewState.list){
                        playList ->
                    PlayListItem(playList = playList){
                        moveToTrackScreen(playList.id)
                    }

                }
            }
        }else{
            Text(text = viewState.error.toString())
        }



    }

    }

