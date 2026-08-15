package com.raywenderlich.androidapp1

// ==========================================
// DATA MODELS
// ==========================================

/**
 * Represents an individual team member's coffee order on the active run list.
 *
 * @property id Unique identifier for the order record.
 * @property name Name of the recipient or team member placing the order.
 * @property size Cup size selection (e.g., Small, Medium, Large).
 * @property drink Specific beverage ordered (e.g., Double Double, Iced Capp).
 * @property notes Optional customization preferences or dietary modifications.
 * @property isSubmitted Tracks whether the order has been confirmed/locked during checkout.
 */
data class CoffeeOrder(
    val id: Int,
    val name: String,
    val size: String,
    val drink: String,
    val notes: String = "",
    val isSubmitted: Boolean = false
)

/**
 * Represents an item entry within the shopping cart for dynamic checkout computations.
 *
 * @property name Descriptive name or beverage title of the cart item.
 * @property quantity Count of units currently in the cart (bounded between 1..10).
 * @property unitPrice Base dollar amount per unit used for calculating total prices.
 */
data class CartItem(
    val name: String,
    val quantity: Int,
    val unitPrice: Double
)