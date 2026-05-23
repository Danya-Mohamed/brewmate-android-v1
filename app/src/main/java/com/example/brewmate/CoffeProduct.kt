package com.example.brewmate

data class CoffeeProduct(
    val id: Int,
    val name: String,
    val imageRes: Int,
    val price: Double,
    val description: String = ""
)

val coffeeList = listOf(
    CoffeeProduct(1, "Matcha Latte", R.drawable.strawberymatcha, 7.7),
    CoffeeProduct(2, "Spanish Latte", R.drawable.latte, 5.0),
    CoffeeProduct(3, "Cappuccino", R.drawable.cappucino, 3.5),
    CoffeeProduct(4, "Iced Americano", R.drawable.icedamericano, 4.2),
    CoffeeProduct(5, "Frappuccino", R.drawable.frappucino, 5.50),
    CoffeeProduct(6, "Espresso caramalised", R.drawable.espresso, 7.50)
)
            val sandwitchlist = listOf(
    CoffeeProduct(1, "Chicken Sandwich", R.drawable.chicken_sandwitch, 7.5),
    CoffeeProduct(2, "Veggie Sandwich", R.drawable.veeggie_sandwich, 6.0),
    CoffeeProduct(3, "Tuna Sandwich", R.drawable.tuna_sandwitch, 8.0)
)



val dessertList = listOf(
    CoffeeProduct(1, "Tiramisu", R.drawable.tiramisu, 5.0),
    CoffeeProduct(2, "Cheesecake", R.drawable.chessecake, 4.0),
    CoffeeProduct(3, "Brownie", R.drawable.brownie, 3.0)
)














val orderHistoryList = listOf(
    CoffeeProduct(
        id = 101,
        name = "Espresso",
        description = "Medium Size",
        price = 85.0,
        imageRes = R.drawable.espresso
    ),
    CoffeeProduct(
        id=102,
        name = "Spanish Latte",
        description = "Large Size",
        price = 95.0,
        imageRes = R.drawable.latte
    ),
    CoffeeProduct(
        id = 103,
        name = "Matcha Latte",
        description = "Small Size",
        price = 75.0,
        imageRes = R.drawable.strawberymatcha
    )
)

