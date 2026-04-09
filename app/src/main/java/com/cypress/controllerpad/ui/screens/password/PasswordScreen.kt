package com.cypress.controllerpad.ui.screens.password

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cypress.controllerpad.state.PasswordViewModel
import com.cypress.controllerpad.ui.components.PanelTopBar
import com.cypress.controllerpad.ui.components.PasswordKeypad

@Composable
fun PasswordScreen(
    viewModel: PasswordViewModel,
    target: String,
    onSuccess: (String) -> Unit,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        PanelTopBar(
            title = "Password Required",
            subtitle = "Enter local demo password to continue",
            onBack = onBack
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Access Control", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Input: ${"*".repeat(uiState.input.length)}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(vertical = 16.dp)
            )
            if (uiState.error != null) {
                Text(uiState.error!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 16.dp))
            }
            Column(modifier = Modifier.fillMaxWidth(0.48f)) {
                PasswordKeypad(
                    onDigit = viewModel::appendDigit,
                    onBackspace = viewModel::removeLast,
                    onClear = viewModel::clear,
                    onConfirm = { viewModel.submit { onSuccess(target) } }
                )
            }
        }
    }
}
