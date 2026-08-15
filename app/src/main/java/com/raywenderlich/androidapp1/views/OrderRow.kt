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

val BrandBrown = Color(0xFFA57C58)

@Composable
fun OrderRow(order: CoffeeOrder) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = order.name,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = if (order.isSubmitted) Color.Gray else Color.Black
            )
            Text(
                text = "${order.size} - ${order.drink}",
                fontSize = 13.sp,
                color = Color.Gray
            )
            if (order.notes.isNotEmpty()) {
                Text(
                    text = order.notes,
                    fontSize = 11.sp,
                    color = BrandBrown,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        if (order.isSubmitted) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color(0xFFE8F5E9))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.order_submitted),
                    color = Color(0xFF2E7D32),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}