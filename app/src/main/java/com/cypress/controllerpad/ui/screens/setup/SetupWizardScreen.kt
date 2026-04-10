package com.cypress.controllerpad.ui.screens.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cypress.controllerpad.domain.model.LanguageOption
import com.cypress.controllerpad.state.EthernetMode
import com.cypress.controllerpad.state.NetworkType
import com.cypress.controllerpad.state.SetupViewModel
import com.cypress.controllerpad.state.WifiNetworkOption
import com.cypress.controllerpad.ui.components.SectionHeader
import com.cypress.controllerpad.ui.components.SelectionChipRow
import com.cypress.controllerpad.ui.components.SetupStepScaffold
import com.cypress.controllerpad.ui.i18n.localizeKnownText
import com.cypress.controllerpad.ui.i18n.tr
import com.cypress.controllerpad.ui.screens.settings.SettingsSectionCard
import com.cypress.controllerpad.ui.screens.settings.SettingsSwitchRow
import com.cypress.controllerpad.ui.screens.settings.SettingsTextFieldRow
import com.cypress.controllerpad.ui.screens.settings.SettingsValueRow
import com.cypress.controllerpad.ui.screens.settings.ToggleOptionRow
import com.cypress.controllerpad.ui.screens.settings.WifiNetworkRow
import com.cypress.controllerpad.ui.screens.settings.WifiPasswordDialog

@Composable
fun SetupWizardScreen(
    viewModel: SetupViewModel,
    onFinish: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val totalSteps = 5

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
        nextLabel = if (uiState.currentStep == totalSteps - 1) "Finish" else "Next",
        secondaryActionLabel = if (uiState.currentStep == 3) "Skip" else null,
        onSecondaryAction = if (uiState.currentStep == 3) ({
            viewModel.skipPassword()
            viewModel.nextStep()
        }) else null
    ) {
        when (uiState.currentStep) {
            0 -> WizardLanguageStep(uiState.selectedLanguage.name) { viewModel.setLanguage(LanguageOption.valueOf(it)) }
            1 -> WizardNetworkStep(
                currentIp = uiState.form.ethernetIp,
                isOnline = true,
                networkType = uiState.form.networkType,
                ethernetMode = uiState.form.ethernetMode,
                ethernetIp = uiState.form.ethernetIp,
                subnetMask = uiState.form.subnetMask,
                gateway = uiState.form.gateway,
                dns = uiState.form.dns,
                wifiEnabled = uiState.form.wifiEnabled,
                wifiScanning = uiState.form.wifiScanning,
                wifiNetworks = uiState.form.wifiNetworks,
                selectedSsid = uiState.form.selectedSsid,
                wifiPassword = uiState.form.wifiPassword,
                onEthernetModeChange = viewModel::setEthernetMode,
                onEthernetIpChange = viewModel::setEthernetIp,
                onSubnetMaskChange = viewModel::setSubnetMask,
                onGatewayChange = viewModel::setGateway,
                onDnsChange = viewModel::setDns,
                onWifiEnabledChange = viewModel::setWifiEnabled,
                onScanWifi = viewModel::scanWifi,
                onWifiSelected = viewModel::selectWifiSsid,
                onWifiPasswordChange = viewModel::setWifiPassword
            )
            2 -> WizardDateTimeStep(
                autoTime = uiState.form.autoTime,
                use24Hour = uiState.form.use24Hour,
                manualDate = uiState.form.manualDate,
                manualTime = uiState.form.manualTime,
                timezone = uiState.form.timezone,
                onAutoTimeChange = viewModel::setAutoTime,
                onUse24HourChange = viewModel::setUse24HourTime,
                onManualDateChange = viewModel::setManualDate,
                onManualTimeChange = viewModel::setManualTime,
                onTimezoneChange = viewModel::setTimezone
            )
            3 -> WizardPasswordStep(uiState.password, viewModel::setPassword)
            else -> WizardFinishStep(
                selectedLanguage = uiState.selectedLanguage,
                use24Hour = uiState.form.use24Hour,
                autoTime = uiState.form.autoTime,
                manualDate = uiState.form.manualDate,
                manualTime = uiState.form.manualTime,
                timezone = uiState.form.timezone,
                networkType = uiState.form.networkType,
                ethernetMode = uiState.form.ethernetMode,
                ethernetIp = uiState.form.ethernetIp,
                selectedSsid = uiState.form.selectedSsid,
                passwordEnabled = uiState.password.isNotBlank()
            )
        }
    }
}

@Composable
private fun WizardLanguageStep(selected: String, onSelect: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader("Language", "Primary display language for the pad")
        SelectionChipRow(
            listOf(LanguageOption.ENGLISH.name, LanguageOption.TRADITIONAL_CHINESE.name),
            selected,
            onSelect
        )
    }
}

@Composable
private fun WizardNetworkStep(
    currentIp: String,
    isOnline: Boolean,
    networkType: NetworkType,
    ethernetMode: EthernetMode,
    ethernetIp: String,
    subnetMask: String,
    gateway: String,
    dns: String,
    wifiEnabled: Boolean,
    wifiScanning: Boolean,
    wifiNetworks: List<WifiNetworkOption>,
    selectedSsid: String,
    wifiPassword: String,
    onEthernetModeChange: (EthernetMode) -> Unit,
    onEthernetIpChange: (String) -> Unit,
    onSubnetMaskChange: (String) -> Unit,
    onGatewayChange: (String) -> Unit,
    onDnsChange: (String) -> Unit,
    onWifiEnabledChange: (Boolean) -> Unit,
    onScanWifi: () -> Unit,
    onWifiSelected: (String) -> Unit,
    onWifiPasswordChange: (String) -> Unit
) {
    var selectedWifi by remember { mutableStateOf<WifiNetworkOption?>(null) }
    var wifiPasswordDraft by rememberSaveable { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SettingsSectionCard("Status") {
            SettingsValueRow("Current IP", currentIp)
            SettingsValueRow("Connection Status", if (isOnline) "Online" else "Offline")
            SettingsValueRow("Network Type", if (networkType == NetworkType.ETHERNET) "Ethernet" else "Wi-Fi")
        }

        SettingsSectionCard("Ethernet") {
            ToggleOptionRow(
                options = listOf(EthernetMode.DHCP.name to "DHCP", EthernetMode.STATIC.name to "Static"),
                selected = ethernetMode.name,
                onSelected = { onEthernetModeChange(EthernetMode.valueOf(it)) }
            )
            if (ethernetMode == EthernetMode.STATIC) {
                SettingsTextFieldRow("IP Address", ethernetIp, onEthernetIpChange)
            }
            SettingsTextFieldRow("Subnet Mask", subnetMask, onSubnetMaskChange)
            SettingsTextFieldRow("Gateway", gateway, onGatewayChange)
            SettingsTextFieldRow("DNS", dns, onDnsChange)
        }

        SettingsSectionCard("Wi-Fi") {
            SettingsSwitchRow("Enable Wi-Fi", wifiEnabled, onWifiEnabledChange)
            OutlinedButton(
                onClick = onScanWifi,
                enabled = !wifiScanning
            ) {
                if (wifiScanning) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(tr("Scanning...", "掃描中..."))
                } else {
                    Text(tr("Scan", "掃描"))
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                wifiNetworks.forEach { network ->
                    WifiNetworkRow(
                        network = network,
                        isConnected = networkType == NetworkType.WIFI && selectedSsid == network.ssid,
                        isSelected = selectedSsid == network.ssid,
                        onClick = {
                            selectedWifi = network
                            wifiPasswordDraft = if (selectedSsid == network.ssid) wifiPassword else ""
                        }
                    )
                }
            }
            SettingsValueRow("Selected SSID", selectedSsid.ifBlank { "Not connected" })
        }
    }

    selectedWifi?.let { wifi ->
        WifiPasswordDialog(
            network = wifi,
            password = wifiPasswordDraft,
            onPasswordChange = { wifiPasswordDraft = it },
            onDismiss = { selectedWifi = null },
            onConfirm = {
                onWifiSelected(wifi.ssid)
                onWifiPasswordChange(wifiPasswordDraft)
                selectedWifi = null
            }
        )
    }
}

@Composable
private fun WizardDateTimeStep(
    autoTime: Boolean,
    use24Hour: Boolean,
    manualDate: String,
    manualTime: String,
    timezone: String,
    onAutoTimeChange: (Boolean) -> Unit,
    onUse24HourChange: (Boolean) -> Unit,
    onManualDateChange: (String) -> Unit,
    onManualTimeChange: (String) -> Unit,
    onTimezoneChange: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SettingsSectionCard("Time Source") {
            SettingsSwitchRow("Auto Time (NTP)", autoTime, onAutoTimeChange)
            SettingsSwitchRow("24 Hour Format", use24Hour, onUse24HourChange)
        }

        SettingsSectionCard("Manual Mode") {
            SettingsTextFieldRow("Date", manualDate, onManualDateChange, enabled = !autoTime)
            SettingsTextFieldRow("Time", manualTime, onManualTimeChange, enabled = !autoTime)
            SettingsTextFieldRow("Timezone", timezone, onTimezoneChange, enabled = true)
        }
    }
}

@Composable
private fun WizardPasswordStep(password: String, onPasswordChange: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader("Password", "Set a local password for Settings and wake, or skip this step")
        OutlinedTextField(
            value = password,
            onValueChange = onPasswordChange,
            label = { Text("Admin Password") },
            modifier = Modifier.fillMaxWidth()
        )
        Text(tr("Leave blank or use Skip if you do not want password protection.", "若不需要密碼保護，可留白或按略過。"))
    }
}

@Composable
private fun WizardFinishStep(
    selectedLanguage: LanguageOption,
    use24Hour: Boolean,
    autoTime: Boolean,
    manualDate: String,
    manualTime: String,
    timezone: String,
    networkType: NetworkType,
    ethernetMode: EthernetMode,
    ethernetIp: String,
    selectedSsid: String,
    passwordEnabled: Boolean
) {
    val languageSummary = when (selectedLanguage) {
        LanguageOption.TRADITIONAL_CHINESE -> "繁體中文"
        else -> "English"
    }
    val timeSummary = if (autoTime) {
        "${tr("Automatic", "自動")} / ${if (use24Hour) "24H" else "12H"} / $timezone"
    } else {
        "$manualDate $manualTime / ${if (use24Hour) "24H" else "12H"} / $timezone"
    }
    val networkSummary = if (networkType == NetworkType.WIFI) {
        "Wi‑Fi / ${selectedSsid.ifBlank { tr("Not connected", "未連線") }}"
    } else {
        "${tr("Ethernet", "乙太網路")} / ${if (ethernetMode == EthernetMode.DHCP) "DHCP" else tr("Static", "固定")} / $ethernetIp"
    }
    val passwordSummary = if (passwordEnabled) tr("Protected", "已保護") else tr("Not Set", "未設定")

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionHeader("Finish", "The demo app is ready to launch")
        Text(tr("Configured items", "已設定項目"))

        SettingsSectionCard("Language Summary") {
            SettingsValueRow("Language", languageSummary)
        }

        SettingsSectionCard("Time Summary") {
            SettingsValueRow("Date & Time", timeSummary)
        }

        SettingsSectionCard("Network Summary") {
            SettingsValueRow("Network", networkSummary)
        }

        SettingsSectionCard("Password Summary") {
            SettingsValueRow("Password", passwordSummary)
        }
    }
}
