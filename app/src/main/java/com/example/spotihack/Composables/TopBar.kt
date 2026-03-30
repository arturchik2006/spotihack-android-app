package com.example.spotihack.Composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.Icon

import androidx.compose.material.Text
import androidx.compose.material.TopAppBar

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.spotihack.MainViewModel
import com.example.spotihack.R


@Composable
fun TopBar(
    title: String,
    navController: NavController,
    viewModel: MainViewModel,
    onClicked: () -> Unit,
    onLogOut:() -> Unit
){



val musicIconGradient = listOf(Color(0xFFFFA726),Color(0xFFFF6F00))
    TopAppBar(
        modifier = Modifier
            .wrapContentSize()
            .padding(top = 30.dp),
        title = {Text(
            modifier = Modifier.padding(vertical = 10.dp),
            text = title,
            color = Color(0xFFFFFFFF)
        )},
        navigationIcon = {
//            if (backClick){
//                    Icon(
//                        imageVector = Icons.Default.ArrowBack,
//                        tint = Color.White,
//                        contentDescription = "back"
//                    )
//                }

                    Icon(
                        modifier = Modifier
                            .clickable{
                                onClicked()
                            }
                            .background(
                                brush = Brush.verticalGradient(musicIconGradient),
                                shape = RoundedCornerShape(50)
                            )
                            .padding(2.dp)
                            .size(40.dp),
                        tint = Color(0xFFFFFFFF),
                        painter = painterResource(R.drawable.ic_music),
                        contentDescription = "User's profile."
                    )

        },
        actions = {
            LogOutMenu(
                navController = navController,
                viewModel = viewModel,

            ){
                onLogOut()
            }

        }


    )
}