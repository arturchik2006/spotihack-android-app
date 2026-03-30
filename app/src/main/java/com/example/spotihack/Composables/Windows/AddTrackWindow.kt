package com.example.spotihack.Composables.Windows

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.room.util.TableInfo

@Composable
fun AddTrackWindow(
    isOpen: Boolean,
    onCloseWindow:()-> Unit,
    onClicked:()-> Unit
){
    Column {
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
                            value = "",
                            onValueChange = {}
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