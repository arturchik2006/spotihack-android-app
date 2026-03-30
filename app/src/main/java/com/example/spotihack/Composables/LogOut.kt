package com.example.spotihack.Composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.spotihack.MainViewModel

@Composable
fun LogOutMenu(
    navController: NavController,
   viewModel: MainViewModel,
    onLogOut:()-> Unit
){

    val isOpen = viewModel.isLogOutMenuOpen.value

    Box(
        modifier = Modifier
            .padding(16.dp)
    ) {
        IconButton(onClick = { viewModel.openLogOutWindow() }) {
            Icon(Icons.Default.MoreVert, contentDescription = "More options")
        }
        DropdownMenu(
            expanded = isOpen,
            onDismissRequest = { viewModel.closeLogOutWindow() }
        ) {
            DropdownMenuItem(
                text = { Text(text = "Log out") },
                onClick = {
                    viewModel.closeLogOutWindow()
                    onLogOut()



                }
            )

        }
    }

}