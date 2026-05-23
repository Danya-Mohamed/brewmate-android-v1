package com.example.brewmate
import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.brewmate.ui.theme.BrewMateTheme
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

import androidx.compose.foundation.BorderStroke







import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue
import kotlin.math.roundToInt
import kotlinx.coroutines.delay


class MainAppActivity : ComponentActivity() {
    // create a new class inherit component activity class
    //ComponentActivity is a base class for activities that use Jetpack Compose.
    override fun onCreate(savedInstanceState: Bundle?) { //runs when the activity starts.
        super.onCreate(savedInstanceState) //tells the activity to display Compose UI instead of XML layout.
        setContent {
            BrewMateTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "home") {
                    composable("home") { HomeScreen(navController) }
                    composable("shop") { ShopScreen(navController = navController) }
                    composable("journey") { JourneyScreen(navController) }
                    composable("pickuporders") { pickuporders(navController) }
                    composable("cart") { ShoppingCartScreen(navController = navController) }
                    composable("discount") { DiscountScreen(navController) } // ✅ Must be here, not nested
                    composable("checkout") { CheckoutScreen(navController = navController) } // <-- Add this
                    composable("success") { SuccessScreen(navController = navController) }
                    composable("wrong") { WrongScreen(navController) }
                    // optional for after payment
                }
            }
        }
    }
}

// -------------------- Font --------------------
val pacifioFont = FontFamily(Font(R.font.galter))

@Composable
fun LogoWithEffects() {
    var visible by remember { mutableStateOf(false) } // Creates mutable state to control when animation starts

    // Fade-in alpha animation
    val alphaAnim by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 1500)
    )

    // Scale animation for subtle bounce effect
    val scaleAnim by animateFloatAsState(
        targetValue = if (visible) 1f else 0.8f,
        animationSpec = tween(durationMillis = 1500)
    )

    LaunchedEffect(Unit) { //Runs once when composable loads
        visible = true
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(150.dp)
            .shadow(elevation = 8.dp, shape = CircleShape)
            .background(Color.White, shape = CircleShape)
            .clip(CircleShape)
            .alpha(alphaAnim)
            .graphicsLayer { //Applies fade + scale animation to logo
                scaleX = scaleAnim
                scaleY = scaleAnim
            }
    ) {
        Image(
            painter = painterResource(id = R.drawable.logoo), // Your logo file
            contentDescription = "BrewMate Logo",
            modifier = Modifier
                .size(130.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    }
}




// -------------------- Home Screen --------------------
@Composable
fun HomeScreen(navController: androidx.navigation.NavHostController) {
    val scrollState = rememberScrollState() //Enables vertical scrolling

    Box(modifier = Modifier.fillMaxSize()) {
        // Full-screen coffee bean background
        Image(
            painter = painterResource(id = R.drawable.coffe_bean),
            contentDescription = "Coffee Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Gradient overlay for readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(listOf(Color(0xAA000000), Color.Transparent)) //Dark overlay so text is readable
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Hero title
            LogoWithEffects()


            Spacer(modifier = Modifier.height(24.dp))

            // Shop Now button
            Button(
                onClick = { navController.navigate("shop") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Shop Now", color = Color.White, fontFamily = pacifioFont)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Coffee info cards
            CoffeeCard(
                title = "Our Journey With Coffee",
                description = "Explore the story behind our beans and discover the perfect brew for you.",
                cardColor = Color(0xFF6D4C41),
                textColor = Color.White,
                onClick = { navController.navigate("journey") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            CoffeeCard(
                title = "pick up orders ",
                description = "Easily view and collect your coffee orders from BrewMate shops",
                cardColor = Color(0xFFF3E7D4),
                textColor = Color(0xFF4E342E),
                onClick = { navController.navigate("pickuporders") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            CoffeeCard(
                title = "Discounts & offers ",
                description = "Enjoy exclusive discounts on your favorite drinks and treats for a limited time.",
                cardColor = Color(0xFFD7C3A4),
                textColor = Color(0xFF4E342E),
                onClick = { navController.navigate("discount") }
            )
        }
    }
}

// -------------------- Coffee Card --------------------
@Composable
//create a rounded card ui
fun CoffeeCard(title: String, description: String, cardColor: Color, textColor: Color, onClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = cardColor),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 20.sp,
                fontFamily = pacifioFont,
                color = textColor
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                fontSize = 14.sp,
                fontFamily = FontFamily.SansSerif,
                color = textColor
            )
        }
    }
}

// -------------------- Secondary Screens --------------------




@Composable
fun BestCoffeeScreen(navController: androidx.navigation.NavHostController) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.coffe_bean),
            contentDescription = "Coffee Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xAA000000), Color.Transparent)))
        )
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Our Best Coffee", fontSize = 28.sp, fontFamily = pacifioFont, color = Color.White)
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { navController.navigateUp() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
            ) {
                Text("Back", color = Color.White, fontFamily = pacifioFont)
            }
        }
    }
}

@Composable
fun JourneyScreen(navController: androidx.navigation.NavHostController) {
    val scrollState = rememberScrollState() // allows scrolling for too long

    Box(modifier = Modifier.fillMaxSize()) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.journey), // your journey.png
            contentDescription = "BrewMate Journey Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Dark gradient overlay for readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xAA000000), Color.Transparent)))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Rounded title background
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .background(
                        color = Color(0xFF6D4C41),
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "Our Journey With Coffee",
                    fontSize = 28.sp,
                    fontFamily = pacifioFont,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "BrewMate was born from a passion for coffee and a dream to create the perfect brew for everyone. " +
                        "From carefully selecting the finest beans to perfecting our brewing techniques, we strive to bring " +
                        "you an unforgettable coffee experience.",
                fontSize = 16.sp,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "We started small, with a single shop and a handful of loyal customers, " +
                        "but our dedication and love for coffee helped us grow. Today, BrewMate is not just a coffee shop, " +
                        "it’s a community where every cup tells a story.",
                fontSize = 16.sp,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { navController.navigateUp() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Back", color = Color.White, fontFamily = pacifioFont)
            }
        }
    }
}


@Composable
fun pickuporders(navController: androidx.navigation.NavHostController) {
    val context = LocalContext.current

    var customerName by remember { mutableStateOf("") } //Stores user input and updates ui automatically
    var coffeeType by remember { mutableStateOf("") }
    var pickupTime by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3E7D4)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Pick Up Your Order", fontSize = 28.sp, fontFamily = pacifioFont)
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField( //Input fields for name, coffee, time
                value = customerName,
                onValueChange = { customerName = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = coffeeType,
                onValueChange = { coffeeType = it },
                label = { Text("Coffee Type") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = pickupTime,
                onValueChange = { pickupTime = it },
                label = { Text("Pickup Time (e.g., 3:30 PM)") },
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (customerName.isNotBlank() && coffeeType.isNotBlank() && pickupTime.isNotBlank()) {
                        val sharedPref = context.getSharedPreferences("PickupOrders", Context.MODE_PRIVATE)
                        with(sharedPref.edit()) {
                            putString("lastOrderName", customerName)
                            putString("lastOrderCoffee", coffeeType)
                            putString("lastOrderTime", pickupTime)
                            apply()
                        } //Shows success / error message for toast
                        Toast.makeText(context, "Order Saved!", Toast.LENGTH_SHORT).show()
                        customerName = ""
                        coffeeType = ""
                        pickupTime = ""
                    } else {
                        Toast.makeText(context, "Please fill all fields!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
            ) {
                Text("Submit Order", color = Color.White, fontFamily = pacifioFont)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigateUp() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
            ) {
                Text("Back", color = Color.White, fontFamily = pacifioFont)
            }
        }
    }
}
@Composable
fun DiscountScreen(navController: NavHostController) { //Control UI + discount logic
    val context = LocalContext.current
    var discountCode by remember { mutableStateOf("") }
    var appliedDiscount by remember { mutableStateOf(0f) }
    var showDialog by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    val orderAmount = 250f  // Example order amount

    var timer by remember { mutableStateOf(10) } //Countdown timer state
    LaunchedEffect(Unit) {
        while (timer > 0) {
            kotlinx.coroutines.delay(5000)
            timer--
        }
    }

    val discounts = listOf( //Discount code + description + label
        Triple("SAVE10", "10% off on orders above 200 EGP", "10% OFF"),
        Triple("FREESHIP", "Free delivery for first 3 orders", "Free Ship"),
        Triple("BUY2GET1", "Buy 2 Get 1 Free on selected items", "Buy2Get1")
    )

    val sharedPref = context.getSharedPreferences("DiscountPrefs", Context.MODE_PRIVATE)

    Box(modifier = Modifier.fillMaxSize()) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.bb), // bb.png in drawable
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {



            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color.White)
                        .padding(horizontal = 24.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = " Discounts & Offers ",
                        fontSize = 28.sp,
                        fontFamily = pacifioFont,
                        color = Color(0xFF6D4C41),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            if (timer > 0) {
                Text(
                    "⏰ Offer ends in $timer seconds",
                    color = Color.Red,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
            }



        OutlinedTextField(
                value = discountCode,
                onValueChange = { discountCode = it },
                label = { Text("Enter Discount Code") },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    if (appliedDiscount > 0f) {
                        Icon(
                            painter = painterResource(id = R.drawable.right),
                            contentDescription = "Applied",
                            tint = Color.Green
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    val discount = discounts.find { it.first.equals(discountCode.trim(), true) }
                    if (discount != null) {
                        appliedDiscount = if (discount.first == "SAVE10") orderAmount * 0.1f else 0f
                        message = "Discount Applied! You save $appliedDiscount EGP"
                        showDialog = true
                        with(sharedPref.edit()) {
                            putString("lastDiscountCode", discountCode)
                            apply()
                        }
                    } else {
                        message = "Invalid discount code!"
                        showDialog = true
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Apply Discount", color = Color.White, fontFamily = pacifioFont)
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(discounts) { discount ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFD7C3A4).copy(alpha = 0.8f)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                discountCode = discount.first
                                appliedDiscount = if (discount.first == "SAVE10") orderAmount * 0.1f else 0f
                            }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.discount),
                                contentDescription = "Discount Icon",
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = discount.second,
                                    fontSize = 16.sp,
                                    color = Color(0xFF4E342E),
                                    maxLines = 2
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Code: ${discount.first}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF6D4C41)
                                )
                            }
                        }
                    }
                }
            }

            if (appliedDiscount > 0f) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "✅ You saved $appliedDiscount $",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF388E3C)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { navController.navigateUp() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back", color = Color.White, fontFamily = pacifioFont)
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Discount Status") },
                text = { Text(message) },
                confirmButton = {
                    Button(onClick = { showDialog = false }) {
                        Text("OK")
                    }
                }
            )
        }
    }
}


@Composable
fun CheckoutScreen(navController: NavHostController) {
    var selectedMethod by remember { mutableStateOf("MasterCard") }
    var name by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var expiry by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }

    val total = cartItems.sumOf { it.product.price * it.quantity } + 8.0

    var nameError by remember { mutableStateOf("") }
    var numberError by remember { mutableStateOf("") }
    var expiryError by remember { mutableStateOf("") }
    var cvvError by remember { mutableStateOf("") }

    fun validate(): Boolean { //Checks if all fields are filled correctly.
        var ok = true
        if (name.isBlank()) { nameError = "Please enter card name"; ok = false } else nameError = ""
        if (cardNumber.isBlank()) { numberError = "Card number required"; ok = false } else numberError = ""
        if (expiry.isBlank()) { expiryError = "Expiry required"; ok = false } else expiryError = ""
        if (cvv.isBlank()) { cvvError = "CVV required"; ok = false } else cvvError = ""
        return ok
    }
//scroable input section
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F5F0)),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // ── SCROLLABLE INPUTS ──
        Column(
            modifier = Modifier
                .weight(1f) //tackes avail space
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            StepIndicator(currentStep = 2) //Shows progress steps (Step 2 in checkout).
            Spacer(modifier = Modifier.height(16.dp))
            Text("Select a Payment method", fontFamily = pacifioFont)
            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                PaymentMethodButton("MasterCard", selectedMethod) { selectedMethod = "MasterCard" }
                PaymentMethodButton("Visa", selectedMethod) { selectedMethod = "Visa" }
                PaymentMethodButton("PayPal", selectedMethod) { selectedMethod = "PayPal" }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },//updates the state variable.
                label = { Text("Name on Card") },
                modifier = Modifier.fillMaxWidth(),
                isError = nameError.isNotEmpty()
            ) //Displays error message below the field if any.
            if (nameError.isNotEmpty()) Text(nameError, color = Color.Red, fontSize = 12.sp)

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = cardNumber,
                onValueChange = { input ->
                    if (input.all { it.isDigit() } && input.length <= 16) cardNumber = input
                },
                label = { Text("Card Number") },
                modifier = Modifier.fillMaxWidth(),
                isError = numberError.isNotEmpty()
            )
            if (numberError.isNotEmpty()) Text(numberError, color = Color.Red, fontSize = 12.sp)

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    OutlinedTextField(
                        value = expiry,
                        onValueChange = { input ->
                            if (input.all { it.isDigit() || it == '/' } && input.length <= 5) expiry = input
                        },
                        label = { Text("MM/YY") },
                        isError = expiryError.isNotEmpty()
                    )
                    if (expiryError.isNotEmpty()) Text(expiryError, color = Color.Red, fontSize = 12.sp)
                }

                Column(modifier = Modifier.weight(1f)) {
                    OutlinedTextField(
                        value = cvv,
                        onValueChange = { input ->
                            if (input.all { it.isDigit() } && input.length <= 3) cvv = input
                        },
                        label = { Text("CVV") },
                        isError = cvvError.isNotEmpty()
                    )
                    if (cvvError.isNotEmpty()) Text(cvvError, color = Color.Red, fontSize = 12.sp)
                }
            }
        }

        // ── BOTTOM PAY BUTTON ──
        Button(
            onClick = {
                if (validate()) navController.navigate("success") //Navigate to SuccessScreen if valid
                else navController.navigate("wrong")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
        ) {
            Text(
                text = "Pay $${"%.2f".format(total)}",
                color = Color.White,
                fontFamily = pacifioFont,
                fontSize = 16.sp
            )
        }
    }
}



// Step Indicator Composable
//progress tracker that shows which step you are on in a process (like checkout, sign-up, or a tutorial).
@Composable
fun StepIndicator(currentStep: Int) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        repeat(4) { step -> //Draws 4 step circles.
            Box( //Brown (0xFF6D4C41) if this step is completed or current.
                //Gray if not reached yet.
                modifier = Modifier
                    .size(12.dp)
                    .background(
                        if (step + 1 <= currentStep) Color(0xFF6D4C41) else Color.Gray,
                        shape = CircleShape
                    )
            )
            if (step < 3) { //Adds connecting lines only between steps
                Spacer(modifier = Modifier.width(8.dp)) //Adds horizontal space before the line.
                Box( //Draws a gray horizontal line connecting the steps.
                    modifier = Modifier
                        .height(2.dp) //line thickness.
                        .weight(1f)//line stretches to fill av space
                        .background(Color.Gray)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
        }
    }
}

// Payment Method Button
@Composable
fun PaymentMethodButton(method: String, selected: String, onClick: () -> Unit) {
    Card(
        //Adds highlight border if this payment method is selected
        border = if (method == selected) BorderStroke(2.dp, Color(0xFF6D4C41)) else null,
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            // .weight(1f)
            .clickable { onClick() }
    ) {
        Box(modifier = Modifier.padding(8.dp), contentAlignment = Alignment.Center) {
            Text(method, fontFamily = pacifioFont)
        }
    }
}

@Composable

fun SuccessScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Logo at the top
        Image(
            painter = painterResource(id = R.drawable.right), // replace with your logo resource
            contentDescription = "Logo",
            modifier = Modifier
                .size(100.dp)
                .padding(bottom = 24.dp)
        )

        Text(
            "Payment Successful!",
            fontSize = 24.sp,
            fontFamily = pacifioFont,
            color = Color(0xFF4A3428),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate("shop") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.height(50.dp)
        ) {
            Text(
                "Back to Shop",
                color = Color.White,
                fontFamily = pacifioFont,
                fontSize = 16.sp
            )
        }
    }
}
@Composable
fun WrongScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.wrong),  // add a red X icon or error icon
            contentDescription = "Error",
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Payment Failed!",
            fontSize = 24.sp,
            color = Color.Red,
            fontFamily = pacifioFont,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            "Please fill all fields correctly.",
            fontSize = 16.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(24.dp))
// navigates back tocheckout
        Button(
            onClick = { navController.navigate("checkout") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Try Again", color = Color.White, fontFamily = pacifioFont)
        }
    }
}











