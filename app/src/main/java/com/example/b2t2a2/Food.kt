package com.example.b2t2a2

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

data class Food(
    val name: String = "example",
    val description: String = "TextTextTextText ",
    val price: Double = 4.5,
    val image: Int = R.drawable.image_1,
    val category: Int = 0,
    var quanity: MutableState<Int> = mutableStateOf(0)
)