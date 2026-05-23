package com.example.brewmate

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
// ---------------------- Data Classes ----------------------
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape

import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog


// ---------------------- Payment Data Classes ----------------------
// ---------------------- Data Classes ----------------------
data class CartItem(
    val product: CoffeeProduct,
    var quantity: Int = 1
)

// Sample cart list
val cartItems = mutableStateListOf<CartItem>()

// ---------------------- Cart Functions ----------------------
fun addToCart(product: CoffeeProduct) {
    val existingItem = cartItems.find { it.product.id == product.id }
    if (existingItem != null) {
        existingItem.quantity++
    } else {
        cartItems.add(CartItem(product))
    }
}

fun clearCart() {
    cartItems.clear()
}

// ---------------------- Cart Item Card ----------------------
@Composable
fun CartItemCard(
    cartItem: CartItem,
    onQuantityChange: (Int) -> Unit,
    onRemove: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Product Image
            Image(
                painter = painterResource(id = cartItem.product.imageRes),
                contentDescription = cartItem.product.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Product Details
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    cartItem.product.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4A3428)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "$${cartItem.product.price}",
                    fontSize = 14.sp,
                    color = Color(0xFF6D4C41),
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Quantity controls
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { onQuantityChange(cartItem.quantity - 1) },
                            modifier = Modifier
                                .size(32.dp)
                                .background(Color(0xFFF5F5F5), CircleShape)
                        ) {
                            Icon(
                                Icons.Filled.Remove,
                                contentDescription = "Decrease",
                                tint = Color(0xFF6D4C41),
                                modifier = Modifier.size(16.dp)
                            )
                        }

                        Text(
                            cartItem.quantity.toString(),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4A3428),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )

                        IconButton(
                            onClick = { onQuantityChange(cartItem.quantity + 1) },
                            modifier = Modifier
                                .size(32.dp)
                                .background(Color(0xFFF5F5F5), CircleShape)
                        ) {
                            Icon(
                                Icons.Filled.Add,
                                contentDescription = "Increase",
                                tint = Color(0xFF6D4C41),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    IconButton(
                        onClick = onRemove,
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFFFFE0E0), CircleShape)
                    ) {
                        Icon(
                            Icons.Filled.Delete,
                            contentDescription = "Remove",
                            tint = Color(0xFFD32F2F),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShoppingCartScreen(navController: NavHostController) {
    // totalPrice automatically updates whenever cartItems changes
    val totalPrice by remember { derivedStateOf { cartItems.sumOf { it.product.price * it.quantity } } }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F5F0))
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xCCFFFFFF)) // semi-transparent overlay
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Back Button
                IconButton(
                    onClick = { navController.navigateUp() },
                    modifier = Modifier
                        .size(50.dp)
                        .background(Color(0xFF6D4C41), CircleShape)
                ) {
                    Icon(
                        Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Title
                Text(
                    "Shopping Cart",
                    fontSize = 24.sp,
                    fontFamily = pacifioFont,
                    color = Color(0xFF4A3428)
                )

                Spacer(modifier = Modifier.size(50.dp))
            }

            // Cart Content
            if (cartItems.isEmpty()) {
                // Empty cart view
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Logo at top
                    Image(
                        painter = painterResource(id = R.drawable.logoo),
                        contentDescription = "Logo",
                        modifier = Modifier
                            .size(120.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        "Your cart is empty",
                        fontSize = 20.sp,
                        fontFamily = pacifioFont,
                        color = Color(0xFF4A3428)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Add some delicious items to get started!",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        fontFamily = pacifioFont
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = { navController.navigateUp() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
                        modifier = Modifier.width(200.dp)
                    ) {
                        Text(
                            "Continue Shopping",
                            color = Color.White,
                            fontFamily = pacifioFont
                        )
                    }
                }
            } else {
                // Cart with items
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(cartItems, key = { it.product.id }) { cartItem ->
                            CartItemCard(
                                cartItem = cartItem,
                                onQuantityChange = { newQuantity ->
                                    if (newQuantity > 0) {
                                        cartItem.quantity = newQuantity
                                    } else {
                                        cartItems.remove(cartItem)
                                    }
                                },
                                onRemove = {
                                    cartItems.remove(cartItem)
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Total Section
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Total Amount",
                                    fontSize = 18.sp,
                                    fontFamily = pacifioFont,
                                    color = Color(0xFF4A3428),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "$${"%.2f".format(totalPrice)}",
                                    fontSize = 22.sp,
                                    fontFamily = pacifioFont,
                                    color = Color(0xFF6D4C41),
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Delivery",
                                    fontSize = 14.sp,
                                    color = Color.Gray,
                                    fontFamily = pacifioFont
                                )
                                Text(
                                    "Free",
                                    fontSize = 14.sp,
                                    color = Color(0xFF4CAF50),
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = pacifioFont
                                )
                            }

                            Spacer(modifier = Modifier.height(20.dp))

                            // Payment icons
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.visa),
                                    contentDescription = "Visa",
                                    modifier = Modifier.size(48.dp)
                                )
                                Image(
                                    painter = painterResource(id = R.drawable.mastercard),
                                    contentDescription = "Mastercard",
                                    modifier = Modifier.size(48.dp)
                                )
                                Image(
                                    painter = painterResource(id = R.drawable.paypal),
                                    contentDescription = "PayPal",
                                    modifier = Modifier.size(48.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            // Pay Now Button (navigate to CheckoutScreen)
                            Button(
                                onClick = { navController.navigate("checkout") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(55.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
                            ) {
                                Text(
                                    "Pay Now",
                                    fontSize = 18.sp,
                                    fontFamily = pacifioFont,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

