package com.cypress.controllerpad.ui.screens.standby

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.cypress.controllerpad.util.currentDateLabel
import com.cypress.controllerpad.util.currentTimeLabel

@Composable
fun StandbyScreen(
    locked: Boolean,
    use24HourTime: Boolean,
    onWake: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .clickable(onClick = onWake),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(currentTimeLabel(use24HourTime), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(currentDateLabel(), style = MaterialTheme.typography.titleLarge)
        Text(if (locked) "Tap to wake and unlock" else "Tap to wake", color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
