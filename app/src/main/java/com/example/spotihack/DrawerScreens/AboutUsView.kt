package com.example.spotihack.DrawerScreens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spotihack.Composables.BenefitItem
import com.example.spotihack.Data.listOfBenefits
import com.example.spotihack.R

@Composable
fun AboutUsView(paddingValues: PaddingValues){

    val gradient = listOf(Color(0xFF6B21D1),Color(0xFF9333EA))
    val gradientIcon = listOf(Color(0xFFFFB300),Color(0xFFFF6F00))
    val gmailGradiet = listOf(
        Color(0xFFE920C7),
        Color(0xFFFFEB3B),
        Color(0xFFFF2D55))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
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

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(listOfBenefits){
                    benefit ->
                BenefitItem(benefit)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,

        ) {

            Text("Have questions or feedback? We'd love to hear from you!", fontSize = 18.sp, textAlign = TextAlign.Center, color = Color.White)
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                "hello@vibestream.app",
                textAlign = TextAlign.Center,
                fontSize = 25.sp,
                style = TextStyle(brush = Brush.linearGradient(colors = gmailGradiet))
            )
        }




        }

}