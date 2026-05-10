package com.example.b2t2a2

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource

@Composable
fun Quanity(food: Food, model: MyViewModel) {
    Row() {
        IconButton(onClick = { model.addToCart(food, false) }) {
            Icon(
                painterResource(R.drawable.icon_69), null
            )
        }
        Text(food.quanity.value.toString())
        IconButton(onClick = { model.addToCart(food, true) }) {
            Icon(
                painterResource(R.drawable.icon_68), null
            )
        }
    }
}