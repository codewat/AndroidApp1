package com.raywenderlich.androidapp1.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.raywenderlich.androidapp1.R
import kotlinx.coroutines.delay

// ==========================================
// THEME COLOR DEFINITIONS
// ==========================================
// Isolated theme palette fallback values for the timer UI component
val BrandBrownLight = Color(0xFFF9F5F0)
val StartGreen = Color(0xFF4CAF50)
val ResetBlue = Color(0xFF2196F3)

// ==========================================
// TIMER SECTION COMPOSABLE
// ==========================================
/**
 * TimerSection provides an interactive digital stopwatch module.
 * It manages an asynchronous coroutine loop to track elapsed seconds
 * during an active coffee run.
 */
@Composable
fun TimerSection() {
    // -------------------------------------------------------------------------
    // REACTIVE STATE HOLDERS
    // -------------------------------------------------------------------------
    // Tracks total elapsed time in seconds
    var seconds by remember { mutableIntStateOf(0) }

    // Controls the running status of the coroutine ticker loop
    var isRunning by remember { mutableStateOf(false) }

    // -------------------------------------------------------------------------
    // ASYNCHRONOUS COROUTINE EFFECT
    // -------------------------------------------------------------------------
    // Launches a lifecycle-aware coroutine whenever `isRunning` toggles state
    LaunchedEffect(isRunning) {
        while (isRunning) {
            delay(1000L) // Non-blocking 1-second delay tick
            seconds++
        }
    }

    // -------------------------------------------------------------------------
    // TIMER UI CONTAINER LAYOUT
    // -------------------------------------------------------------------------
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BrandBrownLight)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Digital Timer Formatted Display
        Text(
            text = stringResource(R.string.timer_label, seconds),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Timer Control Action Buttons (Start / Pause / Reset)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            // Start / Pause Toggle Button
            Button(
                onClick = { isRunning = !isRunning },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isRunning) Color(0xFFFF9800) else StartGreen
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text(
                    text = if (isRunning) stringResource(R.string.timer_pause) else stringResource(R.string.timer_start),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            // Reset Timer Button (Stops ticker and zeroes elapsed seconds)
            Button(
                onClick = {
                    isRunning = false
                    seconds = 0
                },
                colors = ButtonDefaults.buttonColors(containerColor = ResetBlue),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text(
                    text = stringResource(R.string.timer_reset),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}