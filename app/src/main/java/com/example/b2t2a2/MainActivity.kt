package com.example.b2t2a2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import com.example.b2t2a2.screens.*
import com.example.b2t2a2.ui.theme.B2t2a2Theme
import org.w3c.dom.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val model = remember { MyViewModel(application) }
            B2t2a2Theme {
                B2t2a2App(model)
            }
        }
    }
}


@Composable
fun B2t2a2App(model: MyViewModel) {
    when (model.screen) {
        Home -> HomeScreen(model)
        welcome -> WelcomeScreen(model)
        Payment -> PaymentScreen(model)
    }

}

@Composable
fun PaymentScreen(model: MyViewModel) {
    Box(
        Modifier
            .fillMaxSize()
            .padding(30.dp)
    ) {
        BadgedBox(badge = {
            Badge {
                IconButton(onClick = {
                    model.openCartDrawer = true
                    model.navigateTo(Home)
                }) {
                    Icon(
                        painterResource(R.drawable.icon_44), null
                    )
                }
            }
        }) {
            Column(Modifier.fillMaxSize()) {
                Text("Payment")
            }
            Row {
                LazyColumn(Modifier.weight(1f)) {
                    items(model.order) {
                        OrderRow(it, model)

                    }
                }
                Column(Modifier.weight(1f)) {
                    Box() {

                        Card(modifier = Modifier.padding(30.dp)) {
                            Column() {
                                Row() {
                                    Text("Seat Number")
                                    val st = rememberTextFieldState("23")
                                    OutlinedTextField(st)
                                }
                                Row {
                                    Text("Payment required")
                                    Text("${model.calculatePrices()}")

                                }
                                Row() {
                                    var ispal by remember { mutableStateOf(true) }
                                    Text("Payment method")
                                    Row() {
                                        RadioButton(
                                            selected = ispal, onClick = { ispal = true })
                                        Text("PayPal")
                                    }
                                    Row() {
                                        RadioButton(
                                            selected = !ispal, onClick = { ispal = false })
                                        Text("Visa Card")
                                    }
                                }
                            }

                        }
                        Button(onClick = {
                            currentDestination = AppDestinations.PROFILE
                            model.navigateTo(Home)
                        }, modifier = Modifier.align(Alignment.BottomCenter)) {
                            Text("Submit")
                        }

                    }
                }
            }
        }
    }
}

val semiBlack = Color(0, 0, 0, 104)

@Composable
fun WelcomeScreen(model: MyViewModel) {
    Box(Modifier.fillMaxSize()) {
        Image(painterResource(R.drawable.image_1), null, Modifier.fillMaxSize())
        Image(painterResource(R.drawable.logo), null, Modifier.size(60.dp))
        Box(modifier = Modifier.align(Alignment.Center)) {
            Card(
                colors = CardDefaults.cardColors(containerColor = semiBlack),
                modifier = Modifier.padding(40.dp)
            ) {
                Column() {
                    Text("Thank you for \n choosing to dine here.")
                    Text("Seat number")
                    val state = rememberTextFieldState()
                    OutlinedTextField(
                        state, placeholder = { Text("please enter your seat number") })
                    Text("Number of number")
                    Row {
                        repeat(5) {
                            Button(onClick = {}) { Text(it.toString()) }
                        }
                    }
                }
            }
            Button(
                onClick = { model.navigateTo(screens.Home) }, Modifier.align(Alignment.BottomCenter)
            ) {
                Text("Confirm")
            }
        }
    }
}

var currentDestination by mutableStateOf(AppDestinations.HOME)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(model: MyViewModel) {
    NavigationSuiteScaffold(
        layoutType = NavigationSuiteType.NavigationBar, navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                    Icon(
                        painterResource(it.icon), contentDescription = it.label
                    )
                },
                    label = { if (currentDestination == it) Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it })
            }
        }) {
        Scaffold(modifier = Modifier.fillMaxSize(), floatingActionButton = {
            if (currentDestination.name == AppDestinations.HOME.name) FloatingActionButton(onClick = {
                model.openCartDrawer = true
            }, content = { Icon(painterResource(R.drawable.icon_10), null) })
        }) { innerPadding ->
            val modSh = rememberModalBottomSheetState()
            if (model.openCartDrawer) {
                ModalBottomSheet(
                    modifier = Modifier.fillMaxWidth(),
                    sheetState = modSh,
                    onDismissRequest = { model.openCartDrawer = false }) {
                    CartPage(model)
                }
            }
            LaunchedEffect(model.openCartDrawer) {
                if (model.openCartDrawer) {
                    modSh.show()
                } else modSh.hide()
            }
            if (currentDestination.name == AppDestinations.HOME.name) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    HomePage(model)
                }
            } else {
                OrderPage(model)
            }
        }
    }
}

@Composable
fun OrderPage(model: MyViewModel) {
    Column(Modifier.padding(20.dp)) {
        Text("Ordered ")

        LazyColumn {
            items(model.order) {
                Card() {
                    Row(Modifier.fillMaxWidth()) {
                        Image(painterResource(it.image), null)
                        Column() {
                            Text(it.name)
                            Text(it.description)
                            Text("$${it.price}")
                        }
                        Text("Successful")
                    }
                }
            }
        }
    }
}

@Composable
fun CartPage(model: MyViewModel) {
    Column() {
        Box {
            LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                items(model.order) {
                    OrderRow(it, model)
                }
            }
            Row(
                modifier = Modifier.align(Alignment.BottomEnd),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("$${model.calculatePrices()}")
                Button(
                    onClick = { model.navigateTo(Payment) }) {
                    Text("Submit")

                }
            }
        }
    }

}

@Composable
private fun OrderRow(food: Food, model: MyViewModel) {
    Card(modifier = Modifier.padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(painterResource(food.image), null, Modifier.width(100.dp))
            Column() {
                Text(food.name)
                Text("${food.price}")

            }
            Column() {
                Quanity(food = food, model)
            }
        }
    }
}

@Composable
private fun RowScope.HomePage(model: MyViewModel) {
    Column(Modifier.weight(1f)) {
        Categories.entries.forEach {
            IconButton(onClick = { model.category.id = it.id }) {
                Icon(painterResource(it.image), null)
            }
        }
    }
    Column(Modifier.weight(8f)) {
        val las = rememberLazyListState()
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp), state = las) {
            items(model.showCategorizedFood()) {
                Image(
                    painterResource(it.image), null, Modifier
                        .height(200.dp)
                        .width(400.dp)
                )
            }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            items(model.showCategorizedFood()) {
                Card(modifier = Modifier.size(200.dp, 300.dp)) {
                    Column() {
                        Image(painterResource(it.image), null)
                        Text(it.name)
                        Text(it.description)
                        Row {
                            Text(it.price.toString())
                            IconButton(onClick = { model.addToCart(it, true) }) {
                                Icon(
                                    painterResource(R.drawable.icon_43), null
                                )
                            }
                        }
                    }
                }
            }
        }

    }
}


