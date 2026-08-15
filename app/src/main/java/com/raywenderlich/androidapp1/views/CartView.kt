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

@Composable
fun CartView(
    cartItems: MutableList<CartItem>,
    orders: MutableList<CoffeeOrder>,
    onDismiss: () -> Unit
) {
    var showConfirmationAlert by remember { mutableStateOf(false) }
    var showSuccessAlert by remember { mutableStateOf(false) }

    val cartTotal = cartItems.sumOf { it.unitPrice * it.quantity }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BrandBrown)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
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

                    Button(
                        onClick = { showConfirmationAlert = true },
                        enabled = cartItems.isNotEmpty(),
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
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
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(cartItems) { item ->
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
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

    if (showConfirmationAlert) {
        AlertDialog(
            onDismissRequest = { showConfirmationAlert = false },
            title = { Text("Confirm Order", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to finish order?") },
            confirmButton = {
                Button(
                    onClick = {
                        showConfirmationAlert = false
                        showSuccessAlert = true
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

    if (showSuccessAlert) {
        AlertDialog(
            onDismissRequest = { },
            title = { Text("Success!", fontWeight = FontWeight.Bold) },
            text = { Text("Order Submitted! Your coffee run is on the way.") },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessAlert = false
                        for (i in orders.indices) {
                            orders[i] = orders[i].copy(isSubmitted = true)
                        }
                        cartItems.clear()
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