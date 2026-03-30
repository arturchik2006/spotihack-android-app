package com.example.spotihack.Composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spotihack.Data.Benefit

@Composable
fun BenefitItem(
    benefit: Benefit
){
    val colors = listOf(Color(0xFF7B2FF7),Color(0xFF9C27B0))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.verticalGradient(benefit.backGroundCardGradient), shape = RoundedCornerShape(10))
            .padding(10.dp)
    ) {
        Column {
            Icon(
                modifier = Modifier
                    .wrapContentSize()
                    .size(40.dp)
                    .background(benefit.backGroundIconColor, shape = RoundedCornerShape(15.dp)),
                painter = painterResource(benefit.icon),
                tint = Color(0xFFFFFFFF),
                contentDescription = benefit.title
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(text = benefit.title, fontSize = 24.sp, color = Color(0xFFF8FAFC))
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = benefit.text, fontSize = 16.5.sp, textAlign = TextAlign.Justify, color = Color(0xFFE9D5FF))
        }
    }

}