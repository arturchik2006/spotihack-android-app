package com.example.spotihack.Views


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.spotihack.Composables.Windows.LoginWindow
import com.example.spotihack.Composables.Windows.SignUpWindow
import com.example.spotihack.R

@Composable
fun RegistrationView(
    onRegistrationClick:()->Unit,
    onLogInClick:()->Unit,
){

    val gradient = listOf(Color(0xFF6A11CB),Color(0xFFB517D8))
    val gradientIcon = listOf(Color(0xFFFFB300),Color(0xFFFF6F00))
    val isLogined = remember{ mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(gradient))
            .padding(horizontal = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {


        Icon(
            modifier = Modifier
                .size(60.dp)
                .background(Brush.verticalGradient(gradientIcon), shape = RoundedCornerShape(50)),
            painter = painterResource(R.drawable.ic_music),
            tint = Color(0xFFFFFFFF),
            contentDescription = "music"
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "VibeStream",
            color = Color(0xFFFFFFFF),
            style = MaterialTheme.typography.h3,
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = "Your personal music universe",
            color = Color(0xFFEDE7F6),
            style = MaterialTheme.typography.h6
        )
        Spacer(modifier = Modifier.height(15.dp))

        Row(
            modifier = Modifier.fillMaxWidth().
            background(Color.Transparent),
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .clickable{
                        isLogined.value = !isLogined.value
                    }
                    .background(color = if (isLogined.value) Color(0xFFFFFFFF) else Color(0x33FFFFFF),shape = RoundedCornerShape(30) )
                    .padding(horizontal = 60.dp, vertical = 10.dp)
            ){
                Text("Login",color = if (isLogined.value) Color(0xFF6A11CB) else Color(0xFFFFFFFF) )
            }
            Box(
                modifier = Modifier
                    .clickable{
                        isLogined.value = !isLogined.value
                    }
                    .background(color = if (!isLogined.value) Color(0xFFFFFFFF) else Color(0x33FFFFFF), shape = RoundedCornerShape(30) )
                    .padding(horizontal = 60.dp, vertical = 10.dp)
            ){
                Text("SignUp", color = if (!isLogined.value) Color(0xFF6A11CB) else Color(0xFFFFFFFF))
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        if (isLogined.value){
            LoginWindow("Log In"){
                onLogInClick()
            }
        }else{
            SignUpWindow("Sign Up"){
                onRegistrationClick()
            }
        }


    }
}