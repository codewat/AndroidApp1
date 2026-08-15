package com.raywenderlich.androidapp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.raywenderlich.androidapp1.views.CartView
import com.raywenderlich.androidapp1.views.OrderRow
import com.raywenderlich.androidapp1.views.TimerSection

// ==========================================
// 1. GLOBAL THEME PALETTE DEFINITIONS
// ==========================================
// Primary brand colors adhering to the coffee run visual theme
val BrandBrown = Color(0xFFA57C58)
val BrandBrownLight = Color(0xFFF9F5F0)
val StartGreen = Color(0xFF4CAF50)
val ResetBlue = Color(0xFF2196F3)

// ==========================================
// 2. ENTRY POINT ACTIVITY
// ==========================================
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Initializes the Jetpack Compose view tree hierarchy
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Launches the primary application composable container
                    CoffeeRunApp()
                }
            }
        }
    }
}

// ==========================================
// 3. MAIN COMPOSABLE SCREEN CONTAINER
// ==========================================
@Composable
fun CoffeeRunApp() {
    // -------------------------------------------------------------------------
    // STATE MANAGEMENT: Reactive state holders tracking persistent runtime data
    // -------------------------------------------------------------------------
    // Active orders list tracking team coffee selections
    val orders = remember { mutableStateListOf<CoffeeOrder>() }

    // Active cart items state list for checkout calculations
    val cartItems = remember { mutableStateListOf<CartItem>() }

    // Boolean toggle controlling screen navigation between Main Dashboard and CartView
    var showCartScreen by remember { mutableStateOf(false) }

    // Boolean toggle controlling the visibility of the Add Custom Order dialog
    var showAddDialog by remember { mutableStateOf(false) }

    // Computed properties dynamically deriving total metrics from the cart list
    val totalCartCount = cartItems.sumOf { it.quantity }
    val totalCartPrice = cartItems.sumOf { it.quantity * it.unitPrice }

    // -------------------------------------------------------------------------
    // CONDITIONAL SCREEN NAVIGATION DISPATCHER
    // -------------------------------------------------------------------------
    if (showCartScreen) {
        // Navigates to the Cart Screen view hierarchy
        CartView(
            cartItems = cartItems,
            orders = orders,
            onDismiss = { showCartScreen = false }
        )
    } else {
        // Renders the Primary Main Dashboard Interface
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = if (cartItems.isNotEmpty()) 140.dp else 80.dp)
            ) {
                // -------------------------------------------------------------
                // SECTION: TOP CUSTOM TOOLBAR
                // -------------------------------------------------------------
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BrandBrown)
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    // Leading Action / Runner Icon
                    Text(
                        text = "🏃🏽",
                        fontSize = 24.sp,
                        modifier = Modifier.align(Alignment.CenterStart)
                    )

                    // Centered App Title bound to strings.xml resource
                    Text(
                        text = stringResource(R.string.app_title),
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.Center)
                    )

                    // Trailing Cart Action Button with dynamic numeric badge indicator
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.25f))
                            .clickable { showCartScreen = true } // Navigates to Cart
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🛒", fontSize = 16.sp)
                            // Dynamic badge renderer: displays count when items exist
                            if (totalCartCount > 0) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Box(
                                    modifier = Modifier
                                        .size(16.dp)
                                        .clip(CircleShape)
                                        .background(Color.Red),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "$totalCartCount",
                                        color = Color.White,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // -------------------------------------------------------------
                // SECTION: INTERACTIVE TIMER MODULE
                // -------------------------------------------------------------
                TimerSection()

                // -------------------------------------------------------------
                // SECTION: ACTIVE RUN ORDERS LIST
                // -------------------------------------------------------------
                // Orders Section Header Text
                Text(
                    text = stringResource(R.string.active_orders_header),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
                )

                // Outer Card container wrapping the dynamic order collection
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    // Empty state fallback display
                    if (orders.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.empty_orders),
                                fontSize = 14.sp,
                                fontStyle = FontStyle.Italic,
                                color = Color.Gray
                            )
                        }
                    } else {
                        // Efficient scrolling list rendering active orders via OrderRow composable
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(orders) { order ->
                                OrderRow(order = order)
                            }
                        }
                    }
                }
            }

            // -----------------------------------------------------------------
            // SECTION: FLOATING BOTTOM ACTION OVERLAYS
            // -----------------------------------------------------------------
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Mini Cart Summary Floating Bar (Visible when cart items > 0)
                if (cartItems.isNotEmpty()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF1E1E1E))
                            .clickable { showCartScreen = true } // Navigates directly to CartView
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "🛒", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.items_in_cart, totalCartCount),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = stringResource(R.string.cart_total, totalCartPrice),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }

                // Add Custom Order Floating Action Button
                Button(
                    onClick = { showAddDialog = true }, // Opens input dialog modal
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBrown),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(text = "⊕", fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.btn_add_order),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }

    // -------------------------------------------------------------------------
    // SECTION: ADD CUSTOM ORDER INTERACTIVE MODAL DIALOG
    // -------------------------------------------------------------------------
    if (showAddDialog) {
        // Local form state inputs
        var nameInput by remember { mutableStateOf("") }
        var drinkInput by remember { mutableStateOf("") }
        var sizeInput by remember { mutableStateOf("") }
        var notesInput by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("New Custom Order", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { nameInput = it },
                        label = { Text("Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = drinkInput,
                        onValueChange = { drinkInput = it },
                        label = { Text("Drink (e.g. Double Double, Iced Capp)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = sizeInput,
                        onValueChange = { sizeInput = it },
                        label = { Text("Size (Small, Medium, Large)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = notesInput,
                        onValueChange = { notesInput = it },
                        label = { Text("Notes (Optional)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val newId = orders.size + 1
                        val displayName = if (nameInput.isNotBlank()) nameInput else "Team Member $newId"

                        // Appends order record to active orders state
                        orders.add(
                            CoffeeOrder(
                                id = newId,
                                name = displayName,
                                size = sizeInput,
                                drink = drinkInput,
                                notes = notesInput,
                                isSubmitted = false
                            )
                        )
                        // Synchronizes item addition into the cart state collection
                        cartItems.add(
                            CartItem(
                                name = "$sizeInput $drinkInput",
                                quantity = 1,
                                unitPrice = 2.50
                            )
                        )
                        showAddDialog = false // Closes dialog
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBrown)
                ) {
                    Text("Save Order")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}