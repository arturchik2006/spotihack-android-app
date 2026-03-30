package com.example.spotihack.Data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.spotihack.R

data class Benefit(
    val title:String,
    val text:String,
    @DrawableRes val icon: Int,
    val backGroundIconColor: Color,
    val backGroundCardGradient: List<Color>,
)


val listOfBenefits = listOf(
    Benefit(
        title = "Our Mission",
        text = "We believe music is the universal language that connects us all. VibeStream was created to give you the power to curate, organize, and enjoy your favorite music in a beautiful, intuitive way. Our mission is to make every listening experience special.",
        icon = R.drawable.ic_heart,
        Color(0xFFFF7A8A),
        listOf(Color(0xFF7C3AED),
            Color(0xFF8B5CF6))

    ),
    Benefit(
        title = "Community First",
        text = "Built by music lovers, for music lovers. We listen to your feedback and continuously improve your experience.",
        icon = R.drawable.ic_person,
        Color(0xFF4FC3F7),
        listOf( Color(0xFF6D28D9),
            Color(0xFF6366F1))

    ),
    Benefit(
        title = "Beautiful Design",
        text = "Every pixel is crafted with care. We believe your music deserves a stunning visual experience that matches its beauty.",
        icon = R.drawable.ic_star,
        Color(0xFFFFB74D),
        listOf(Color(0xFF8B5CF6), // фиолетовый
            Color(0xFFF43F5E))
    ),
)
