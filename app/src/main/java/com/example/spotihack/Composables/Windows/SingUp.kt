package com.example.spotihack.Composables.Windows

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SignUpWindow(
    buttonText: String,
    onClicked :()-> Unit
){



    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF3E5F5), shape = RoundedCornerShape(5))
            .padding(vertical = 15.dp, horizontal = 20.dp)
        ,
    ){

        Column(
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                colors = TextFieldDefaults.textFieldColors(
                    textColor = Color(0xFF2D1B4E),
                    backgroundColor = Color(0xFFF7F3FB),
                    placeholderColor = Color(0xFF8E8AAE),
                ),
                label = { Text("Username.", color = Color(0xFF6A1B9A)) },
                placeholder = {Text("Choose your username.")},
                value = "",
                onValueChange = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),

                colors = TextFieldDefaults.textFieldColors(
                    textColor = Color(0xFF2D1B4E),
                    backgroundColor = Color(0xFFF7F3FB),
                    placeholderColor = Color(0xFF8E8AAE),
                ),
                label = { Text("Email.", color = Color(0xFF6A1B9A)) },
                placeholder = {Text("Enter your email.")},
                value = "",
                onValueChange = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),

                colors = TextFieldDefaults.textFieldColors(
                    textColor = Color(0xFF2D1B4E),
                    backgroundColor = Color(0xFFF7F3FB),
                    placeholderColor = Color(0xFF8E8AAE),
                ),
                label = { Text("Password.", color = Color(0xFF6A1B9A)) },
                placeholder = {Text("Create your password.")},
                value = "",
                onValueChange = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.linearGradient(colors = listOf(
                            Color(0xFFFF7A18),
                            Color(0xFFFF4D6D)
                            )
                        )),
                    elevation = ButtonDefaults.elevation(0.dp),
                    border = null
                    ,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.Transparent,

                        ),
                    onClick = {onClicked()}
                ) {
                    Text(text = buttonText, color = Color.White)
                }
            }
        }
    }
}