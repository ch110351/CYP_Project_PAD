package com.cypress.controllerpad.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.NetworkCheck
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cypress.controllerpad.domain.model.LanguageOption
import com.cypress.controllerpad.domain.model.ThemeOption
import com.cypress.controllerpad.state.SettingsViewModel
import com.cypress.controllerpad.ui.components.HeroStatusCard
import com.cypress.controllerpad.ui.components.InfoCard
import com.cypress.controllerpad.ui.components.PanelTopBar
import com.cypress.controllerpad.ui.components.SectionHeader
import com.cypress.controllerpad.ui.components.SectionPanel
import com.cypress.controllerpad.ui.components.SelectionChipRow
import com.cypress.controllerpad.ui.components.SettingsMenuItem
import com.cypress.controllerpad.ui.components.StatPill
import com.cypress.controllerpad.ui.theme.AccentAmber
import com.cypress.controllerpad.ui.theme.AccentBlue
import com.cypress.controllerpad.ui.theme.AccentGreen
import com.cypress.controllerpad.ui.theme.MidnightBackground
import com.cypress.controllerpad.util.currentDateLabel
import com.cypress.controllerpad.util.currentTimeLabel

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBack: () -> Unit,
    onOpenNetwork: () -> Unit,
    onOpenDateTime: () -> Unit,
    onOpenTheme: () -> Unit,
    onOpenLanguage: () -> Unit,
    onOpenAdmin: () -> Unit,
    onOpenDeviceInfo: () -> Unit,
    onOpenEditor: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBackground)
            .verticalScroll(rememberScrollState())
    ) {
        PanelTopBar(title = "Settings", subtitle = "Demo configuration hub", onBack = onBack)
        Column(
            modifier = Modifier.padding(horizontal = 28.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            HeroStatusCard(
                eyebrow = "SYSTEM PROFILE",
                title = "Local Demo Configuration",
                subtitle = "Adjust presentation state, operator preferences, and room placeholders."
            )

            Row(horizontalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxWidth()) {
                StatPill("Theme", uiState.settings.theme.name, AccentAmber, Modifier.weight(1f))
                StatPill("Language", uiState.settings.language.name, AccentBlue, Modifier.weight(1f))
                StatPill("Security", if (uiState.settings.isLocked) "Locked" else "Open", AccentGreen, Modifier.weight(1f))
            }

            Row(horizontalArrangement = Arrangement.spacedBy(18.dp), modifier = Modifier.fillMaxWidth()) {
                SectionPanel(
                    title = "Configuration Areas",
                    supporting = "Primary setup and service destinations",
                    modifier = Modifier.weight(1.45f)
                ) {
                    SettingsMenuItem("Function Settings / Button Editor", "Wireframe editor for scenario buttons", Icons.Default.Build, onOpenEditor)
                    SettingsMenuItem("Network", uiState.network.ipAddress, Icons.Default.NetworkCheck, onOpenNetwork)
                    SettingsMenuItem("Date & Time", currentDateLabel(), Icons.Default.Schedule, onOpenDateTime)
                    SettingsMenuItem("Theme", uiState.settings.theme.name, Icons.Default.ColorLens, onOpenTheme)
                    SettingsMenuItem("Language", uiState.settings.language.name, Icons.Default.Language, onOpenLanguage)
                    SettingsMenuItem("Admin", if (uiState.settings.isLocked) "Password enabled" else "Lock disabled", Icons.Default.Lock, onOpenAdmin)
                    SettingsMenuItem("Information", viewModel.getDeviceInfo().modelName, Icons.Default.Info, onOpenDeviceInfo)
                }

                SectionPanel(
                    title = "Current State",
                    supporting = "At-a-glance values for review sessions",
                    modifier = Modifier.weight(0.95f)
                ) {
                    InfoCard(
                        title = "Demo Snapshot",
                        lines = listOf(
                            "Clock: ${currentTimeLabel(uiState.settings.use24HourTime)}",
                            "Network: ${if (uiState.network.isConnected) "Connected" else "Offline"}",
                            "IP: ${uiState.network.ipAddress}",
                            "Project: ${viewModel.getDeviceInfo().projectName}"
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    InfoCard(
                        title = "Security",
                        lines = listOf(
                            "Wake lock: ${if (uiState.settings.isLocked) "Enabled" else "Disabled"}",
                            "Password mode: Local memory only",
                            "Persistence: Not stored after process restart"
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
fun NetworkScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()
    var ssid by remember(uiState.network.ssid) { mutableStateOf(uiState.network.ssid) }
    var ip by remember(uiState.network.ipAddress) { mutableStateOf(uiState.network.ipAddress) }

    SettingsPageScaffold("Network", "Simulated local network state", onBack) {
        OutlinedTextField(value = ssid, onValueChange = { ssid = it }, label = { Text("SSID") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = ip, onValueChange = { ip = it }, label = { Text("IP Address") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Connection status", fontWeight = FontWeight.SemiBold)
                Text(if (uiState.network.isConnected) "Connected to local room network" else "Offline")
                Text("Gateway: ${uiState.network.gateway}")
                Text("MAC: ${uiState.network.macAddress}")
            }
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = { viewModel.updateNetwork(uiState.network.copy(ssid = ssid, ipAddress = ip)) }) {
            Text("Apply Mock Network")
        }
    }
}

@Composable
fun DateTimeScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()
    SettingsPageScaffold("Date & Time", "Local display settings only", onBack) {
        InfoCard(
            title = "Current Display",
            lines = listOf(
                "Date: ${currentDateLabel()}",
                "Time: ${currentTimeLabel(uiState.settings.use24HourTime)}"
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text("24-Hour Clock", fontWeight = FontWeight.SemiBold)
                Text("Affects the demo time label only", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Switch(checked = uiState.settings.use24HourTime, onCheckedChange = viewModel::setUse24HourTime)
        }
    }
}

@Composable
fun ThemeScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()
    SettingsPageScaffold("Theme", "Material 3 palette variants for demo reviews", onBack) {
        SectionHeader("Choose Theme", "Updates app visuals immediately")
        Spacer(Modifier.height(12.dp))
        SelectionChipRow(
            options = viewModel.getThemes().map(ThemeOption::name),
            selected = uiState.settings.theme.name,
            onSelected = { viewModel.setTheme(ThemeOption.valueOf(it)) }
        )
    }
}

@Composable
fun LanguageScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()
    SettingsPageScaffold("Language", "Local UI language selection placeholder", onBack) {
        SectionHeader("Choose Language", "Text is not fully localized in this demo")
        Spacer(Modifier.height(12.dp))
        SelectionChipRow(
            options = viewModel.getLanguages().map(LanguageOption::name),
            selected = uiState.settings.language.name,
            onSelected = { viewModel.setLanguage(LanguageOption.valueOf(it)) }
        )
    }
}

@Composable
fun DeviceInfoScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {
    val info = viewModel.getDeviceInfo()
    SettingsPageScaffold("Device Information", "Mock hardware and project details", onBack) {
        InfoCard(
            title = info.modelName,
            lines = listOf(
                "Firmware: ${info.firmwareVersion}",
                "Serial: ${info.serialNumber}",
                "Project: ${info.projectName}",
                "Uptime: ${info.uptime}"
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun AdminScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()
    SettingsPageScaffold("Admin", "Mock security and system actions", onBack) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text("Lock on Wake", fontWeight = FontWeight.SemiBold)
                Text("Require password when leaving standby", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Switch(checked = uiState.settings.isLocked, onCheckedChange = viewModel::setLockEnabled)
        }
        Spacer(Modifier.height(16.dp))
        InfoCard(
            title = "Protected Features",
            lines = listOf(
                "Settings dashboard access",
                "Wake from standby",
                "Future system tools and backups"
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun SettingsPageScaffold(
    title: String,
    subtitle: String,
    onBack: () -> Unit,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBackground)
    ) {
        PanelTopBar(title = title, subtitle = subtitle, onBack = onBack)
        Column(
            modifier = Modifier
                .padding(28.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            content()
        }
    }
}
