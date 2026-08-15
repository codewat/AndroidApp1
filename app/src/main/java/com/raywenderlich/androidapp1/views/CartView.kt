package com.raywenderlich.androidapp1.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.raywenderlich.androidapp1.BrandBrown
import com.raywenderlich.androidapp1.CartItem
import com.raywenderlich.androidapp1.CoffeeOrder
import com.raywenderlich.androidapp1.StartGreen

// ==========================================
// CART VIEW COMPOSABLE
// ==========================================
/**
 * CartView manages the checkout flow, item quantity adjustments,
 * order verification alerts, and batch state persistence.
 */
@Composable
fun CartView(
    cartItems: MutableList<CartItem>,
    orders: MutableList<CoffeeOrder>,
    onDismiss: () -> Unit
) {
    // -------------------------------------------------------------------------
    // ALERT STATE CONTROLLERS: Two-stage confirmation dialog flags
    // -------------------------------------------------------------------------
    // Stage 1: Confirmation checkpoint alert flag
    var showConfirmationAlert by remember { mutableStateOf(false) }

    // Stage 2: Final submission success feedback alert flag
    var showSuccessAlert by remember { mutableStateOf(false) }

    // Computes aggregate cart total price dynamically based on unit price and quantity
    val cartTotal = cartItems.sumOf { it.unitPrice * it.quantity }

    // -------------------------------------------------------------------------
    // ROOT SCAFFOLD STRUCTURE
    // -------------------------------------------------------------------------
    Scaffold(
        // TOP NAVIGATION BAR
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BrandBrown)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Navigation Dismiss / Back Action Button
                TextButton(onClick = onDismiss) {
                    Text("← Back", color = Color.White, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "Your Cart",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1.3f))
            }
        },
        // BOTTOM CHECKOUT ACTIONS BAR
        bottomBar = {
            Surface(
                shadowElevation = 8.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Total pricing calculation display row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Total:",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "$${String.format("%.2f", cartTotal)}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = BrandBrown
                        )
                    }

                    // Confirm and Checkout Trigger Button
                    Button(
                        onClick = { showConfirmationAlert = true }, // Triggers confirmation dialog
                        enabled = cartItems.isNotEmpty(),           // Contextually disables when empty
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BrandBrown,
                            disabledContainerColor = Color.Gray
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text(
                            text = "Confirm Order",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        // ---------------------------------------------------------------------
        // MAIN CART CONTENT BODY
        // ---------------------------------------------------------------------
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // EMPTY STATE FALLBACK VIEW
            if (cartItems.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "🛒❓", fontSize = 60.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Your cart is empty",
                        fontSize = 18.sp,
                        color = Color.Gray
                    )
                }
            } else {
                // ACTIVE CART ITEMS LIST
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(cartItems) { item ->
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                // Item Name and Computed Line-Item Price
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = item.name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        text = "$${String.format("%.2f", item.unitPrice * item.quantity)}",
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 16.sp
                                    )
                                }

                                // Interactive Stepper Controls & Delete Action
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Quantity: ${item.quantity}",
                                        fontSize = 14.sp,
                                        color = Color.DarkGray
                                    )
                                    Spacer(modifier = Modifier.weight(1f))

                                    // Stepper: Decrement Quantity Button (Bounded between 1..10)
                                    OutlinedButton(
                                        onClick = {
                                            val index = cartItems.indexOf(item)
                                            if (index != -1 && item.quantity > 1) {
                                                cartItems[index] = item.copy(quantity = item.quantity - 1)
                                            }
                                        },
                                        contentPadding = PaddingValues(0.dp),
                                        modifier = Modifier.size(32.dp),
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text("-", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                    }

                                    Spacer(modifier = Modifier.width(8.dp))

                                    // Stepper: Increment Quantity Button (Bounded between 1..10)
                                    OutlinedButton(
                                        onClick = {
                                            val index = cartItems.indexOf(item)
                                            if (index != -1 && item.quantity < 10) {
                                                cartItems[index] = item.copy(quantity = item.quantity + 1)
                                            }
                                        },
                                        contentPadding = PaddingValues(0.dp),
                                        modifier = Modifier.size(32.dp),
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text("+", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    // Remove Line Item Action Button
                                    IconButton(
                                        onClick = { cartItems.remove(item) },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Text("🗑️", fontSize = 14.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // -------------------------------------------------------------------------
    // STAGE 1: CONFIRMATION PROMPT ALERT
    // -------------------------------------------------------------------------
    if (showConfirmationAlert) {
        AlertDialog(
            onDismissRequest = { showConfirmationAlert = false },
            title = { Text("Confirm Order", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to finish order?") },
            confirmButton = {
                Button(
                    onClick = {
                        showConfirmationAlert = false
                        showSuccessAlert = true // Transitions seamlessly to Stage 2 alert
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBrown)
                ) {
                    Text("Yes, Finish")
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmationAlert = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // -------------------------------------------------------------------------
    // STAGE 2: SUBMISSION PERSISTENCE & SUCCESS ALERT
    // -------------------------------------------------------------------------
    if (showSuccessAlert) {
        AlertDialog(
            onDismissRequest = { },
            title = { Text("Success!", fontWeight = FontWeight.Bold) },
            text = { Text("Order Submitted! Your coffee run is on the way.") },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessAlert = false

                        // 1. Locks all active run orders as submitted (isSubmitted = true)
                        for (i in orders.indices) {
                            orders[i] = orders[i].copy(isSubmitted = true)
                        }

                        // 2. Wipes active cart state collection clean
                        cartItems.clear()

                        // 3. Navigates back to the main dashboard screen
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = StartGreen)
                ) {
                    Text("OK")
                }
            }
        )
    }
}