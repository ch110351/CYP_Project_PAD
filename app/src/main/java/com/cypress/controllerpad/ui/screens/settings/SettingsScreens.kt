package com.cypress.controllerpad.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Monitor
import androidx.compose.material.icons.filled.NetworkCheck
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cypress.controllerpad.domain.model.LanguageOption
import com.cypress.controllerpad.state.EthernetMode
import com.cypress.controllerpad.state.NetworkType
import com.cypress.controllerpad.state.SettingsViewModel
import com.cypress.controllerpad.ui.components.InfoCard
import com.cypress.controllerpad.ui.components.PanelTopBar
import com.cypress.controllerpad.ui.components.SectionPanel
import com.cypress.controllerpad.ui.components.SelectionChipRow
import com.cypress.controllerpad.ui.components.SettingsMenuItem
import com.cypress.controllerpad.ui.theme.MidnightBackground
import com.cypress.controllerpad.util.currentDateLabel
import com.cypress.controllerpad.util.currentTimeLabel
import kotlinx.coroutines.launch

private enum class SettingsContentTab {
    INFORMATION,
    NETWORK,
    DATE_TIME,
    DISPLAY,
    ADMIN_SYSTEM
}

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTab by rememberSaveable { mutableStateOf(SettingsContentTab.INFORMATION) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var pendingDialog by remember { mutableStateOf<AdminAction?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBackground)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            PanelTopBar(title = "Settings", subtitle = "System configuration", onBack = onBack)
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 28.dp, vertical = 22.dp),
                horizontalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                SectionPanel(
                    title = "",
                    supporting = null,
                    modifier = Modifier
                        .weight(0.30f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        SettingsMenuItem(
                            title = "Device Information",
                            subtitle = viewModel.getDeviceInfo().modelName,
                            icon = Icons.Default.Info,
                            selected = selectedTab == SettingsContentTab.INFORMATION
                        ) {
                            selectedTab = SettingsContentTab.INFORMATION
                        }
                        SettingsMenuItem(
                            title = "Network",
                            subtitle = uiState.network.ipAddress,
                            icon = Icons.Default.NetworkCheck,
                            selected = selectedTab == SettingsContentTab.NETWORK
                        ) {
                            selectedTab = SettingsContentTab.NETWORK
                        }
                        SettingsMenuItem(
                            title = "Date & Time",
                            subtitle = currentDateLabel(),
                            icon = Icons.Default.Schedule,
                            selected = selectedTab == SettingsContentTab.DATE_TIME
                        ) {
                            selectedTab = SettingsContentTab.DATE_TIME
                        }
                        SettingsMenuItem(
                            title = "Display",
                            subtitle = "${(uiState.form.brightness * 100).toInt()}% Brightness",
                            icon = Icons.Default.Monitor,
                            selected = selectedTab == SettingsContentTab.DISPLAY
                        ) {
                            selectedTab = SettingsContentTab.DISPLAY
                        }
                        SettingsMenuItem(
                            title = "Administractor",
                            subtitle = if (uiState.form.passwordEnabled) "Maintenance enabled" else "Maintenance open",
                            icon = Icons.Default.Lock,
                            selected = selectedTab == SettingsContentTab.ADMIN_SYSTEM
                        ) {
                            selectedTab = SettingsContentTab.ADMIN_SYSTEM
                        }
                    }
                }

                SectionPanel(
                    title = "",
                    supporting = null,
                    modifier = Modifier
                        .weight(0.70f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        when (selectedTab) {
                            SettingsContentTab.INFORMATION -> DeviceInfoContent(viewModel)
                            SettingsContentTab.NETWORK -> NetworkContent(
                                viewModel = viewModel,
                                showMessage = { message -> scope.launch { snackbarHostState.showSnackbar(message) } }
                            )
                            SettingsContentTab.DATE_TIME -> DateTimeContent(viewModel)
                            SettingsContentTab.DISPLAY -> DisplayContent(viewModel)
                            SettingsContentTab.ADMIN_SYSTEM -> AdminSystemContent(
                                viewModel = viewModel,
                                onConfirmAction = { pendingDialog = it },
                                showMessage = { message -> scope.launch { snackbarHostState.showSnackbar(message) } }
                            )
                        }
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(28.dp)
        )
    }

    pendingDialog?.let { action ->
        ConfirmActionDialog(
            title = action.title,
            body = action.body,
            onConfirm = {
                pendingDialog = null
                scope.launch { snackbarHostState.showSnackbar(action.feedback) }
            },
            onDismiss = { pendingDialog = null }
        )
    }
}

@Composable
private fun DeviceInfoContent(viewModel: SettingsViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val info = viewModel.getDeviceInfo()

    InfoCard(
        title = "System Overview",
        lines = listOf(
            "Device Name: ${info.projectName}",
            "Model Name: ${info.modelName}",
            "IP Address: ${uiState.network.ipAddress}",
            "MAC Address: ${uiState.network.macAddress}",
            "Serial Number: ${info.serialNumber}",
            "Firmware Version: ${info.firmwareVersion}"
        ),
        modifier = Modifier.fillMaxWidth()
    )

    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
        InfoCard(
            title = "Read-only Status",
            lines = listOf(
                "Clock: ${currentTimeLabel(uiState.settings.use24HourTime)}",
                "Connection: ${if (uiState.network.isConnected) "Online" else "Offline"}",
                "Project: ${info.projectName}"
            ),
            modifier = Modifier.weight(1f)
        )
        Card(
            modifier = Modifier.weight(0.8f),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("QR Code", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .background(MaterialTheme.colorScheme.surface, MaterialTheme.shapes.medium),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Placeholder\nWebGUI URL", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
private fun NetworkContent(
    viewModel: SettingsViewModel,
    showMessage: (String) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val form = uiState.form

    SettingsSectionCard("Status") {
        SettingsValueRow("Current IP", if (form.ethernetMode == EthernetMode.DHCP) uiState.network.ipAddress else form.ethernetIp)
        SettingsValueRow("Connection Status", if (uiState.network.isConnected) "Online" else "Offline")
        SettingsValueRow("Network Type", if (form.networkType == NetworkType.ETHERNET) "Ethernet" else "Wi-Fi")
    }

    SettingsSectionCard("Ethernet") {
        SelectionChipRow(
            options = EthernetMode.entries.map { it.name },
            selected = form.ethernetMode.name,
            onSelected = { viewModel.setEthernetMode(EthernetMode.valueOf(it)) }
        )
        if (form.ethernetMode == EthernetMode.STATIC) {
            SettingsTextFieldRow("IP Address", form.ethernetIp, viewModel::setEthernetIp)
        }
        SettingsTextFieldRow("Subnet Mask", form.subnetMask, viewModel::setSubnetMask)
        SettingsTextFieldRow("Gateway", form.gateway, viewModel::setGateway)
        SettingsTextFieldRow("DNS", form.dns, viewModel::setDns)
    }

    SettingsSectionCard("Wi-Fi") {
        SettingsSwitchRow("Enable Wi-Fi", form.wifiEnabled, viewModel::setWifiEnabled)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = {
                viewModel.scanWifi()
                showMessage("Mock Wi-Fi scan complete")
            }) {
                Text("Scan")
            }
        }
        SelectionChipRow(
            options = form.wifiSsids,
            selected = form.selectedSsid,
            onSelected = viewModel::selectWifiSsid
        )
        SettingsTextFieldRow("Selected SSID", form.selectedSsid, viewModel::selectWifiSsid)
        OutlinedTextField(
            value = form.wifiPassword,
            onValueChange = viewModel::setWifiPassword,
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun DateTimeContent(
    viewModel: SettingsViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val form = uiState.form

    SettingsSectionCard("Time Source") {
        SettingsSwitchRow("Auto Time (NTP)", form.autoTime, viewModel::setAutoTime)
        SettingsSwitchRow("24 Hour Format", form.use24Hour, viewModel::setUse24HourTime)
    }

    SettingsSectionCard("Manual Mode") {
        SettingsTextFieldRow("Date", form.manualDate, viewModel::setManualDate, enabled = !form.autoTime)
        SettingsTextFieldRow("Time", form.manualTime, viewModel::setManualTime, enabled = !form.autoTime)
        SettingsTextFieldRow("Timezone", form.timezone, viewModel::setTimezone, enabled = true)
        OutlinedButton(onClick = {}, enabled = !form.autoTime) {
            Text("Apply Local Demo Time")
        }
    }
}

@Composable
private fun DisplayContent(
    viewModel: SettingsViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val form = uiState.form

    SettingsSectionCard("Theme") {
        SingleLineSelectionChipRow(
            options = listOf("Dark", "Light"),
            selected = form.displayTheme,
            onSelected = viewModel::setDisplayTheme
        )
    }

    SettingsSectionCard("Brightness") {
        Text("Brightness: ${(form.brightness * 100).toInt()}%")
        Slider(
            value = form.brightness,
            onValueChange = viewModel::setBrightness,
            valueRange = 0.1f..1f
        )
    }

    SettingsSectionCard("Screen Behavior") {
        SingleLineSelectionChipRow(
            options = listOf("1 min", "5 min", "10 min", "Never"),
            selected = form.standbyTimeout,
            onSelected = viewModel::setStandbyTimeout
        )
    }

    SettingsSectionCard("Screen Saver") {
        SelectionChipRow(
            options = listOf("Clock", "Branding", "Custom Image"),
            selected = form.screenSaverType,
            onSelected = viewModel::setScreenSaverType
        )
    }
}

@Composable
private fun AdminSystemContent(
    viewModel: SettingsViewModel,
    onConfirmAction: (AdminAction) -> Unit,
    showMessage: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val form = uiState.form
    var passwordError by remember { mutableStateOf<String?>(null) }

    SettingsSectionCard("Security") {
        SettingsSwitchRow("Password Enable / Disable", form.passwordEnabled, viewModel::setPasswordEnabled)
        OutlinedTextField(
            value = form.newPassword,
            onValueChange = {
                viewModel.setNewPassword(it)
                passwordError = if (it.isNotEmpty() && it.length != 4) "Mock password must be 4 digits" else null
            },
            label = { Text("Set Password") },
            supportingText = passwordError?.let { { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = form.changePassword,
            onValueChange = viewModel::setChangePassword,
            label = { Text("Change Password") },
            modifier = Modifier.fillMaxWidth()
        )
    }

    SettingsSectionCard("Language") {
        SelectionChipRow(
            options = LanguageOption.entries.map { it.name },
            selected = form.language.name,
            onSelected = { viewModel.setAdminLanguage(LanguageOption.valueOf(it)) }
        )
    }

    SettingsSectionCard("System Control") {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                onConfirmAction(AdminAction("Reboot System", "This is a mock reboot only.", "Mock reboot queued"))
            }) {
                Text("Reboot")
            }
            OutlinedButton(onClick = {
                onConfirmAction(AdminAction("Factory Reset", "This is a mock factory reset only.", "Mock factory reset confirmed"))
            }) {
                Text("Factory Reset")
            }
        }
    }

    SettingsSectionCard("System Behavior") {
        SingleLineSelectionChipRow(
            options = listOf("Never", "1 min", "5 min", "10 min"),
            selected = form.idleToStandby,
            onSelected = viewModel::setIdleToStandby
        )
        SettingsSwitchRow("Lock on Wake", form.lockOnWake, viewModel::setLockOnWake)
    }

    SettingsSectionCard("Firmware") {
        SettingsValueRow("Current Version", form.firmwareVersion)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = { showMessage("Mock OTA check started") }) { Text("OTA Update") }
            OutlinedButton(onClick = { showMessage("Mock local update browser opened") }) { Text("Local Update") }
        }
        Text("Placeholder only. No real OTA or local package install.")
    }

    SettingsSectionCard("Logging") {
        OutlinedButton(onClick = { showMessage("Mock log export complete") }) {
            Text("Export Logs")
        }
        Text("Placeholder export only for demo flow.")
    }
}

@Composable
@Suppress("UNUSED_PARAMETER")
fun NetworkScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {}

@Composable
@Suppress("UNUSED_PARAMETER")
fun DateTimeScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {}

@Composable
@Suppress("UNUSED_PARAMETER")
fun ThemeScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {}

@Composable
@Suppress("UNUSED_PARAMETER")
fun LanguageScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {}

@Composable
@Suppress("UNUSED_PARAMETER")
fun DeviceInfoScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {}

@Composable
@Suppress("UNUSED_PARAMETER")
fun AdminScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {}

@Composable
private fun SettingsSectionCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            content()
        }
    }
}

@Composable
private fun SettingsValueRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontWeight = FontWeight.SemiBold)
        Text(value, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun SettingsSwitchRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontWeight = FontWeight.SemiBold)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun SettingsTextFieldRow(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        enabled = enabled,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun SingleLineSelectionChipRow(
    options: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        options.forEach { option ->
            OutlinedButton(
                onClick = { onSelected(option) },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (option == selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                    else MaterialTheme.colorScheme.surface
                )
            ) {
                Text(option, maxLines = 1)
            }
        }
    }
}

@Composable
private fun ConfirmActionDialog(
    title: String,
    body: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(body) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

private data class AdminAction(
    val title: String,
    val body: String,
    val feedback: String
)
