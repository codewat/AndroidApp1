package com.raywenderlich.androidapp1

data class CoffeeOrder(
    val id: Int,
    val name: String,
    val size: String,
    val drink: String,
    val notes: String = "",
    val isSubmitted: Boolean = false
)

data class CartItem(
    val name: String,
    val quantity: Int,
    val unitPrice: Double
)