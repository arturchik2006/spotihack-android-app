package com.example.spotihack.DrawerScreens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AccountView(paddingValues: PaddingValues){
    Text("account", modifier = Modifier.padding(paddingValues))
}