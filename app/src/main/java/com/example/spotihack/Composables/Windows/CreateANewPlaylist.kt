package com.example.spotihack.Composables.Windows


import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.ButtonColors
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.spotihack.ViewModels.CreateNewPlayListViewModel


@Composable
fun CreateANewPlaylist(
    closeWindow : () -> Unit,
    onClicked:() -> Unit,
    createNewPlayListViewModel: CreateNewPlayListViewModel,
){

    val context = LocalContext.current
val viewmodel = createNewPlayListViewModel

    AlertDialog(
        backgroundColor = Color(color = 0xFFF2EEF5) ,
        title = {
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Create New Playlist",
                    color = Color(0xFF5E2CA5),
                    textAlign = TextAlign.Center)
            }
                },
        text = {
            OutlinedTextField(
                label = { Text("PlayList name.", color = Color(0xFF6A1B9A)) },
                maxLines = 1,
                placeholder = { Text("Enter playlist name", color = Color(0xFF9E9E9E)) },
                value = viewmodel.newPlayListValue.value,
                onValueChange = {
                    viewmodel.newPlayList(it)
                },
            )
        },
        onDismissRequest = {
            closeWindow()
        },
        confirmButton = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    modifier = Modifier,
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color(0xFFFFFFFF),
                        backgroundColor = Color(0xFFB517D8)
                    ),
                    onClick = {
                        if (viewmodel.newPlayListValue.value.isNotBlank()){
                            onClicked()
                        }else{
                            Toast.makeText(context,"Введите имя!", Toast.LENGTH_LONG).show()
                        }
                    }
                ) {
                        Text(text = "Add Playlist")
                    }
            }

        },

    )
}