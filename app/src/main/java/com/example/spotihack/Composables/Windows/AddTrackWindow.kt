package com.example.spotihack.Composables.Windows

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.spotihack.ViewModels.AddTrackInPlayListViewModel
import com.example.spotihack.ViewModels.PlayListViewModel

@Composable
fun AddTrackWindow(
    isOpen: Boolean,
    onCloseWindow:()-> Unit,
    onClicked:()-> Unit,
    viewModel: AddTrackInPlayListViewModel,
){    Column {
        if (isOpen) {
            AlertDialog(

                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {

                        Text(
                            text = "Add New Track"
                        )
                    }

                },

                text = {

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        OutlinedTextField(
                            label = { Text(text = "Track's U-R-L") },
                            placeholder = { Text(text = "Write the Track's U-R-L") },
                            value = viewModel.newTrackValue.value,
                            onValueChange = {
                                viewModel.newTrack(it)
                            }
                        )
                    }
                },
                onDismissRequest = {
                    onCloseWindow()
                },

                confirmButton = {
                    Button(onClick = { onClicked() }) {
                        Text("Add Track")
                    }
                }
            )
        }
    }
}