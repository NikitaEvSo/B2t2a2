package com.example.b2t2a2

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class MyViewModel(application: Application) : AndroidViewModel(application) {
    var currentDestination by  mutableStateOf(AppDestinations.HOME)
    var category by mutableStateOf(Categories.StampleFood)
    var screen by mutableStateOf(screens.welcome)
    fun navigateTo(screens: screens) {
        screen = screens
    }
    var openCartDrawer by mutableStateOf(false)

    val foods = mutableStateListOf(
        Food("food1", price = 0.3, category = 1, image = R.drawable.image_1),
        Food("food1", price = 0.3, category = 2, image = R.drawable.image_1),
        Food("food1", price = 0.3, category = 2, image = R.drawable.image_2),
        Food("food1", price = 0.3, category = 1, image = R.drawable.image_2),
        Food("food1", price = 0.3, category = 3, image = R.drawable.image_5),
        Food("food1", price = 0.3, category = 2, image = R.drawable.image_5),
        Food("food1", price = 0.3, category = 3, image = R.drawable.image_4),
        Food("food1", price = 0.3, category = 1, image = R.drawable.image_4),Food("food1", price = 0.3, category = 1, image = R.drawable.image_1),
        Food("food1", price = 0.3, category = 2, image = R.drawable.image_1),
        Food("food1", price = 0.3, category = 2, image = R.drawable.image_2),
        Food("food1", price = 0.3, category = 1, image = R.drawable.image_2),
        Food("food1", price = 0.3, category = 1, image = R.drawable.image_4),Food("food1", price = 0.3, category = 1, image = R.drawable.image_1),
        Food("food1", price = 0.3, category = 2, image = R.drawable.image_1),
        Food("food1", price = 0.3, category = 2, image = R.drawable.image_2),
        Food("food1", price = 0.3, category = 1, image = R.drawable.image_2),
        Food("food1", price = 0.3, category = 3, image = R.drawable.image_5),
        Food("food1", price = 0.3, category = 2, image = R.drawable.image_5),
        Food("food1", price = 0.3, category = 3, image = R.drawable.image_4),
        Food("food1", price = 0.3, category = 1, image = R.drawable.image_4),

        )
    var order = mutableStateListOf<Food>()
    fun calculatePrices(): Double {
        return order.sumOf { it.price * it.quanity.value }
    }

    fun showCategorizedFood(): List<Food> {
        return foods.filter {
            it.category == category.id
        }
    }

    fun addToCart(food: Food, boolean: Boolean) {
        val item = order.find { it == food }
        if (item != null) {
            if (item.quanity.value == 1 && boolean == false) order.remove(item)
            item.quanity.value += if (boolean) 1 else -1
        } else {
            if (boolean) {
                order.add(food)
            }
        }
    }
}