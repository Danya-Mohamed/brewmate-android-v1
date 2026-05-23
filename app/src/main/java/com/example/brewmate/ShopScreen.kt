package com.example.brewmate

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

// Extension properties to handle the new fields without modifying original data class
val CoffeeProduct.description: String
    get() = when (this.name) {
        "Espresso" -> "Strong and rich coffee shot"
        "Spanish Latte" -> "Creamy latte with condensed milk"
        "Cappuccino" -> "Perfect coffee-milk balance"
        "Iced Americano" -> "Refreshing cold coffee"
        "Frappuccino" -> "Iced blended coffee delight"
        "Iced Matcha" -> "Refreshing green tea flavor"
        "Chicken Sandwich" -> "Grilled chicken with fresh veggies"
        "Veggie Sandwich" -> "Fresh vegetables with special sauce"
        "Tuna Sandwich" -> "Tuna salad with crisp vegetables"
        "Tiramisu" -> "Classic Italian coffee dessert"
        "Cheesecake" -> "Creamy New York style cheesecake"
        "Brownie" -> "Rich chocolate fudge brownie"
        else -> "Premium quality product"
    }

val CoffeeProduct.originalPrice: Double?
    get() = when (this.name) {
        "Spanish Latte" -> 5.0
        "Iced Americano" -> 4.2
        "Frappuccino" -> 5.50
        "Cheesecake" -> 4.0
        else -> null
    }

val CoffeeProduct.category: String
    get() = when {
        coffeeList.any { it.id == this.id } -> "Coffee"
        sandwitchlist.any { it.id == this.id } -> "Sandwich"
        dessertList.any { it.id == this.id } -> "Dessert"
        else -> "Other"
    }

@Composable
fun ShopScreen(navController: NavHostController) {
    Column( //Uses a vertical column to organize the whole screen.
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F5F0)) // Soft cream background
    ) {
        // Header
        Row( // shows screen titele ,shopping cart icon,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "BrewMate Shop",
                fontSize = 24.sp,
                fontFamily = pacifioFont,
                color = Color(0xFF4A3428) // Dark brown
            )

            IconButton(
                onClick = { navController.navigate("cart") },
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF6D4C41), CircleShape)
            ) {
                Icon(
                    Icons.Default.ShoppingCart,
                    contentDescription = "Cart",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Main Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            // Categories Section
            Text(
                "Categories",
                fontSize = 20.sp,
                fontFamily = pacifioFont,
                color = Color(0xFF4A3428),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            LazyRow( //Horizontal scrollable list of category chips.
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(listOf("All", "Coffee", "Sandwiches", "Desserts", "Tea")) { category ->
                    CategoryChip(category = category)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Featured Products - Show first 3 coffees as featured
            Text(
                "Featured Products",
                fontSize = 20.sp,
                fontFamily = pacifioFont,
                color = Color(0xFF4A3428),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            FeaturedProductRow(
                products = coffeeList.take(3),
                navController = navController
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Coffee Section
            ProductSection(
                title = "Premium Coffees",
                products = coffeeList,
                navController = navController
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Food Section
            ProductSection(
                title = "Fresh Sandwiches",
                products = sandwitchlist,
                navController = navController
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Desserts Section
            ProductSection(
                title = "Sweet Desserts",
                products = dessertList,
                navController = navController
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
            ) {
                Text(
                    text = "Back to Home",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontFamily = pacifioFont,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

        }
    }
}

@Composable
fun CategoryChip(category: String) {
    Card(
        modifier = Modifier
            .width(80.dp)
            .height(80.dp),
        shape = CircleShape,
        colors = CardDefaults.cardColors(containerColor = Color(0xFF6D4C41)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp) //sets how “high” the card appears, i.e., how prominent its shadow is.
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                category,
                color = Color.White,
                fontSize = 12.sp,
                fontFamily = pacifioFont,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun FeaturedProductRow(products: List<CoffeeProduct>, navController: NavHostController) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(products) { product ->
            FeaturedProductCard(product = product, navController = navController)
        }
    }
}

@Composable
fun FeaturedProductCard(product: CoffeeProduct, navController: NavHostController) {
    Card(
        modifier = Modifier
            .width(280.dp)
            .height(140.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Product Image
            Image(
                painter = painterResource(id = product.imageRes),//loads the image from resources.
                contentDescription = product.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop //crops the image to fill the box without distortion.
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Product Details
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        product.name,
                        fontSize = 16.sp,
                        fontFamily = pacifioFont,
                        color = Color(0xFF4A3428),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        product.description,
                        fontSize = 12.sp,
                        color = Color.Gray,
                        maxLines = 2
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Price with discount if available
                    if (product.originalPrice != null) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "$${product.price}",
                                fontSize = 16.sp,
                                color = Color(0xFF6D4C41),
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "$${product.originalPrice}",
                                fontSize = 12.sp,
                                color = Color.Gray,
                                textDecoration = TextDecoration.LineThrough
                            )
                        }
                    } else {
                        Text(
                            "$${product.price}",
                            fontSize = 16.sp,
                            color = Color(0xFF6D4C41),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // UPDATED: Add to Cart Button with addToCart function
                    Button(
                        onClick = {
                            addToCart(product) // Add product to cart
                            // Optional: You can navigate to cart or show confirmation
                            // navController.navigate("cart")
                        },
                        modifier = Modifier.size(32.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Icon(
                            Icons.Default.ShoppingCart,
                            contentDescription = "Add to cart",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProductSection(title: String, products: List<CoffeeProduct>, navController: NavHostController) {
    Column {
        Text(
            title,
            fontSize = 20.sp,
            fontFamily = pacifioFont,
            color = Color(0xFF4A3428),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        LazyRow(//// Horizontal scrolling row
            contentPadding = PaddingValues(horizontal = 16.dp), //adds horizontal padding at the start and end.
            horizontalArrangement = Arrangement.spacedBy(16.dp) //adds 16 dp space between cards.
        ) {
            items(products) { product ->
                ProductCard(product = product, navController = navController)
            }
        }
    }
}

@Composable
fun ProductCard(product: CoffeeProduct, navController: NavHostController) {
    Card(
        modifier = Modifier
            .width(160.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Product Image
            Image(
                painter = painterResource(id = product.imageRes),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Product Name
            Text(
                product.name,
                fontSize = 14.sp,
                fontFamily = pacifioFont,
                color = Color(0xFF4A3428),
                fontWeight = FontWeight.Bold,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Price with discount if available
            //If the product has a discount (originalPrice is not null), it shows:
            //
            //The current price in bold brown (product.price).
            //
            //The original price in gray with a strikethrough (product.originalPrice).
            //
            //If there is no discount, it just shows the regular price.

            if (product.originalPrice != null) {
                Column {
                    Text(
                        "$${product.price}",
                        fontSize = 14.sp,
                        color = Color(0xFF6D4C41),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "$${product.originalPrice}",
                        fontSize = 10.sp,
                        color = Color.Gray,
                        textDecoration = TextDecoration.LineThrough
                    )
                }
            } else {
                Text(
                    "$${product.price}",
                    fontSize = 14.sp,
                    color = Color(0xFF6D4C41),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // UPDATED: Add to Cart Button with addToCart function
            Button(
                onClick = {
                    addToCart(product) // Add product to cart
                    // Optional: You can navigate to cart or show confirmation
                    // navController.navigate("cart")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
            ) {
                Text(
                    "Add to Cart",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontFamily = pacifioFont
                )
            }
        }
    }
}
