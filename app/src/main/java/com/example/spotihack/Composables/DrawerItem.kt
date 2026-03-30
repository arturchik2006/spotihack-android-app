package com.example.spotihack.Composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spotihack.Navigation.Screen

@Composable
fun DrawerItem(
    isSelected: Boolean,
    item: Screen.DrawerScreen,
    onClick:()-> Unit,
){

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (isSelected) Color(0xFFE9E1FF) else Color.White, shape = RoundedCornerShape(20))
            .clickable{
                onClick()
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.width(10.dp))
        Icon(
            modifier = Modifier.size(30.dp),
            painter = painterResource(item.dIcon),
            tint = if (isSelected) Color(0xFF6A11CB) else Color(0xFF6A11CB),
            contentDescription = item.dTitle
        )
        Spacer(modifier = Modifier.width(10.dp))

        Text(
            modifier = Modifier.padding(10.dp),
            text = item.title,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = if (isSelected) Color(0xFF6A11CB) else Color(0xFF2D1B4E))

    }

}