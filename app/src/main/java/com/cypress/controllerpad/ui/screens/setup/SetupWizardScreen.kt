package com.cypress.controllerpad.ui.screens.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cypress.controllerpad.domain.model.LanguageOption
import com.cypress.controllerpad.domain.model.OrientationOption
import com.cypress.controllerpad.state.SetupViewModel
import com.cypress.controllerpad.ui.components.SectionHeader
import com.cypress.controllerpad.ui.components.SelectionChipRow
import com.cypress.controllerpad.ui.components.SetupStepScaffold

@Composable
fun SetupWizardScreen(
    viewModel: SetupViewModel,
    onFinish: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val totalSteps = 6

    SetupStepScaffold(
        title = "Initial Setup",
        subtitle = "Configure the local demo environment",
        stepIndex = uiState.currentStep,
        totalSteps = totalSteps,
        onBack = if (uiState.currentStep == 0) null else viewModel::previousStep,
        onNext = {
            if (uiState.currentStep == totalSteps - 1) {
                viewModel.finishSetup()
                onFinish()
            } else {
                viewModel.nextStep()
            }
        },
        nextLabel = if (uiState.currentStep == totalSteps - 1) "Finish" else "Next"
    ) {
        when (uiState.currentStep) {
            0 -> WizardLanguageStep(uiState.selectedLanguage.name) { viewModel.setLanguage(LanguageOption.valueOf(it)) }
            1 -> WizardOrientationStep(uiState.selectedOrientation.name) { viewModel.setOrientation(OrientationOption.valueOf(it)) }
            2 -> WizardNetworkStep(uiState.networkName, uiState.ipAddress, viewModel::setNetworkName, viewModel::setIpAddress)
            3 -> WizardDateTimeStep(uiState.use24HourTime, viewModel::setUse24HourTime)
            4 -> WizardPasswordStep(uiState.password, viewModel::setPassword)
            else -> WizardFinishStep()
        }
    }
}

@Composable
private fun WizardLanguageStep(selected: String, onSelect: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader("Language", "Primary display language for the pad")
        SelectionChipRow(LanguageOption.entries.map { it.name }, selected, onSelect)
    }
}

@Composable
private fun WizardOrientationStep(selected: String, onSelect: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader("Orientation", "Tablet-first baseline is landscape")
        SelectionChipRow(OrientationOption.entries.map { it.name }, selected, onSelect)
    }
}

@Composable
private fun WizardNetworkStep(
    networkName: String,
    ipAddress: String,
    onNetworkNameChange: (String) -> Unit,
    onIpAddressChange: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader("Network", "Local placeholders for deployment review")
        OutlinedTextField(value = networkName, onValueChange = onNetworkNameChange, label = { Text("SSID / Room Network") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = ipAddress, onValueChange = onIpAddressChange, label = { Text("Pad IP Address") }, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
private fun WizardDateTimeStep(use24HourTime: Boolean, onToggle: (Boolean) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader("Date & Time", "Display preferences for operators")
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Column {
                Text("24-Hour Time", fontWeight = FontWeight.SemiBold)
                Text("Used for the demo panel clock")
            }
            Switch(checked = use24HourTime, onCheckedChange = onToggle)
        }
    }
}

@Composable
private fun WizardPasswordStep(password: String, onPasswordChange: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader("Password", "Mock local protection for settings and wake")
        OutlinedTextField(value = password, onValueChange = onPasswordChange, label = { Text("Admin Password") }, modifier = Modifier.fillMaxWidth())
        Text("Default demo value is editable and stored in memory only.")
    }
}

@Composable
private fun WizardFinishStep() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader("Finish", "The demo app is ready to launch")
        Text("Configured items")
        Spacer(Modifier.height(8.dp))
        Text("1. Language and orientation")
        Text("2. Local network placeholders")
        Text("3. Clock display preference")
        Text("4. Mock password")
    }
}
