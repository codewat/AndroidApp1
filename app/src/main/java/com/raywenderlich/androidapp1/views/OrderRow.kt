package com.raywenderlich.androidapp1.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.raywenderlich.androidapp1.CoffeeOrder
import com.raywenderlich.androidapp1.R

// Fallback theme color definition for component isolation
val BrandBrown = Color(0xFFA57C58)

// ==========================================
// ORDER ROW COMPOSABLE
// ==========================================
/**
 * OrderRow renders an individual line item inside the Active Orders card.
 * It dynamically adjusts text colors and displays a status badge based on
 * the order's submission state.
 *
 * @param order The [CoffeeOrder] model instance containing recipient details, drink specifications, and status.
 */
@Composable
fun OrderRow(order: CoffeeOrder) {
    // Outer container row organizing order details and status badge
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // ---------------------------------------------------------------------
        // DETAILS COLUMN: Displays Name, Drink Configuration, and Notes
        // ---------------------------------------------------------------------
        Column(modifier = Modifier.weight(1f)) {
            // Customer / Team Member Name (Greys out when order is submitted)
            Text(
                text = order.name,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = if (order.isSubmitted) Color.Gray else Color.Black
            )

            // Drink Size and Beverage Name
            Text(
                text = "${order.size} - ${order.drink}",
                fontSize = 13.sp,
                color = Color.Gray
            )

            // Optional Customization Notes (Rendered conditionally if non-empty)
            if (order.notes.isNotEmpty()) {
                Text(
                    text = order.notes,
                    fontSize = 11.sp,
                    color = BrandBrown,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // ---------------------------------------------------------------------
        // STATUS BADGE: Visual indicator rendered when the order has been submitted
        // ---------------------------------------------------------------------
        if (order.isSubmitted) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color(0xFFE8F5E9)) // Light green pill background
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.order_submitted),
                    color = Color(0xFF2E7D32), // Dark green text
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}