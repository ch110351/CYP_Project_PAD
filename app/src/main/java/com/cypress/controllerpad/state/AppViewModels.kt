package com.cypress.controllerpad.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.cypress.controllerpad.data.repository.DemoRepository
import com.cypress.controllerpad.domain.model.AppSettings
import com.cypress.controllerpad.domain.model.ButtonBehavior
import com.cypress.controllerpad.domain.model.ButtonSize
import com.cypress.controllerpad.domain.model.EditorDraft
import com.cypress.controllerpad.domain.model.LanguageOption
import com.cypress.controllerpad.domain.model.NetworkUiModel
import com.cypress.controllerpad.domain.model.ScenarioPage
import com.cypress.controllerpad.domain.model.ThemeOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class HomeUiState(
    val appSettings: AppSettings = AppSettings(),
    val pages: List<ScenarioPage> = emptyList(),
    val network: NetworkUiModel = NetworkUiModel("", "", "", "", "", false),
    val selectedPageIndex: Int = 0,
    val deviceName: String = "",
    val message: String? = null
)

class AppViewModel(private val repository: DemoRepository) : ViewModel() {
    val settings = repository.settings
    val network = repository.network

    fun setTheme(theme: ThemeOption) = repository.setTheme(theme)
    fun setLanguage(language: LanguageOption) = repository.setLanguage(language)
    fun setUse24HourTime(value: Boolean) = repository.setUse24HourTime(value)
    fun setPassword(password: String) = repository.setPassword(password)
    fun setLockEnabled(enabled: Boolean) = repository.setLockEnabled(enabled)
    fun completeSetup() = repository.completeSetup()
    fun verifyPassword(input: String) = repository.verifyPassword(input)
    fun updateNetwork(network: NetworkUiModel) = repository.updateNetwork(network)
}

class HomeViewModel(private val repository: DemoRepository) : ViewModel() {
    private val local = MutableStateFlow(HomeUiState())

    val uiState: StateFlow<HomeUiState> = combine(
        repository.settings,
        repository.scenarioPages,
        repository.network,
        local
    ) { settings, pages, network, localState ->
        val resolvedPages = if (localState.pages.isNotEmpty()) localState.pages else pages
        val safeIndex = localState.selectedPageIndex.coerceIn(0, (resolvedPages.size - 1).coerceAtLeast(0))
        localState.copy(
            appSettings = settings,
            pages = resolvedPages,
            network = network,
            deviceName = repository.getDeviceInfo().projectName,
            selectedPageIndex = safeIndex
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    fun selectPage(index: Int) {
        local.update { current ->
            current.copy(selectedPageIndex = index.coerceIn(0, (current.pages.size - 1).coerceAtLeast(0)))
        }
    }

    fun triggerButton(buttonId: String) {
        val page = uiState.value.pages.getOrNull(uiState.value.selectedPageIndex) ?: return
        val button = page.buttons.firstOrNull { it.id == buttonId } ?: return

        val updatedPages = uiState.value.pages.map { scenarioPage ->
            if (scenarioPage.id != page.id) {
                scenarioPage
            } else {
                scenarioPage.copy(
                    buttons = scenarioPage.buttons.map { controlButton ->
                        if (controlButton.id != buttonId) {
                            controlButton
                        } else {
                            when (controlButton.behavior) {
                                ButtonBehavior.TOGGLE -> controlButton.copy(isActive = !controlButton.isActive)
                                else -> controlButton.copy(isActive = true)
                            }
                        }
                    }
                )
            }
        }

        local.update {
            it.copy(
                pages = updatedPages,
                message = "${button.label} triggered (mock)"
            )
        }
    }

    fun clearMessage() {
        local.update { it.copy(message = null) }
    }
}

data class PasswordUiState(
    val input: String = "",
    val error: String? = null
)

class PasswordViewModel(private val repository: DemoRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(PasswordUiState())
    val uiState: StateFlow<PasswordUiState> = _uiState

    fun appendDigit(digit: String) {
        if (_uiState.value.input.length < 8) {
            _uiState.update { it.copy(input = it.input + digit, error = null) }
        }
    }

    fun removeLast() {
        _uiState.update { it.copy(input = it.input.dropLast(1), error = null) }
    }

    fun clear() {
        _uiState.value = PasswordUiState()
    }

    fun submit(onSuccess: () -> Unit) {
        if (repository.verifyPassword(_uiState.value.input)) {
            clear()
            onSuccess()
        } else {
            _uiState.update { it.copy(error = "Incorrect password") }
        }
    }
}

data class SetupUiState(
    val currentStep: Int = 0,
    val selectedLanguage: LanguageOption = LanguageOption.ENGLISH,
    val form: SettingsFormState = SettingsFormState(),
    val password: String = "0000"
)

class SetupViewModel(private val repository: DemoRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(SetupUiState())
    val uiState: StateFlow<SetupUiState> = _uiState

    fun nextStep() {
        _uiState.update { it.copy(currentStep = (it.currentStep + 1).coerceAtMost(4)) }
    }

    fun previousStep() {
        _uiState.update { it.copy(currentStep = (it.currentStep - 1).coerceAtLeast(0)) }
    }

    fun setLanguage(language: LanguageOption) {
        repository.setLanguage(language)
        _uiState.update { it.copy(selectedLanguage = language) }
    }
    fun setEthernetMode(mode: EthernetMode) = _uiState.update { it.copy(form = it.form.copy(ethernetMode = mode)) }
    fun setEthernetIp(value: String) = _uiState.update { it.copy(form = it.form.copy(ethernetIp = value)) }
    fun setSubnetMask(value: String) = _uiState.update { it.copy(form = it.form.copy(subnetMask = value)) }
    fun setGateway(value: String) = _uiState.update { it.copy(form = it.form.copy(gateway = value)) }
    fun setDns(value: String) = _uiState.update { it.copy(form = it.form.copy(dns = value)) }
    fun setWifiEnabled(value: Boolean) = _uiState.update { it.copy(form = it.form.copy(wifiEnabled = value)) }
    fun scanWifi() {
        _uiState.update { it.copy(form = it.form.copy(wifiScanning = true)) }
        viewModelScope.launch {
            delay(1200)
            _uiState.update {
                it.copy(
                    form = it.form.copy(
                        wifiScanning = false,
                        wifiNetworks = listOf(
                            WifiNetworkOption("CYP Demo Room", strength = 4, secured = true),
                            WifiNetworkOption("MeetingRoom-5G", strength = 3, secured = true),
                            WifiNetworkOption("Guest Wi-Fi", strength = 2, secured = false),
                            WifiNetworkOption("ControllerPad-Lab", strength = 4, secured = true),
                            WifiNetworkOption("Showroom-AP", strength = 1, secured = true)
                        )
                    )
                )
            }
        }
    }
    fun selectWifiSsid(value: String) = _uiState.update {
        it.copy(form = it.form.copy(selectedSsid = value, networkType = NetworkType.WIFI))
    }
    fun setWifiPassword(value: String) = _uiState.update { it.copy(form = it.form.copy(wifiPassword = value)) }
    fun setAutoTime(value: Boolean) = _uiState.update { it.copy(form = it.form.copy(autoTime = value)) }
    fun setManualDate(value: String) = _uiState.update { it.copy(form = it.form.copy(manualDate = value)) }
    fun setManualTime(value: String) = _uiState.update { it.copy(form = it.form.copy(manualTime = value)) }
    fun setTimezone(value: String) = _uiState.update { it.copy(form = it.form.copy(timezone = value)) }
    fun setUse24HourTime(value: Boolean) = _uiState.update { it.copy(form = it.form.copy(use24Hour = value)) }
    fun setPassword(value: String) = _uiState.update { it.copy(password = value) }
    fun skipPassword() = _uiState.update { it.copy(password = "") }

    fun finishSetup() {
        val state = _uiState.value
        val form = state.form
        repository.setLanguage(state.selectedLanguage)
        repository.setUse24HourTime(form.use24Hour)
        repository.setPassword(state.password)
        repository.setLockEnabled(state.password.isNotBlank())
        repository.completeSetup()
        repository.updateNetwork(
            repository.network.value.copy(
                ipAddress = if (form.ethernetMode == EthernetMode.DHCP) repository.network.value.ipAddress else form.ethernetIp,
                subnetMask = form.subnetMask,
                gateway = form.gateway,
                ssid = form.selectedSsid,
                isConnected = form.wifiEnabled || form.networkType == NetworkType.ETHERNET
            )
        )
    }
}

data class SettingsUiState(
    val settings: AppSettings = AppSettings(),
    val network: NetworkUiModel = NetworkUiModel("", "", "", "", "", false),
    val form: SettingsFormState = SettingsFormState()
)

data class SettingsFormState(
    val ethernetMode: EthernetMode = EthernetMode.DHCP,
    val ethernetIp: String = "192.168.50.42",
    val subnetMask: String = "255.255.255.0",
    val gateway: String = "192.168.50.1",
    val dns: String = "8.8.8.8",
    val wifiEnabled: Boolean = true,
    val wifiNetworks: List<WifiNetworkOption> = listOf(
        WifiNetworkOption("CYP Demo Room", strength = 4, secured = true),
        WifiNetworkOption("MeetingRoom-5G", strength = 3, secured = true),
        WifiNetworkOption("Guest Wi-Fi", strength = 2, secured = false)
    ),
    val wifiScanning: Boolean = false,
    val selectedSsid: String = "CYP Demo Room",
    val wifiPassword: String = "",
    val networkType: NetworkType = NetworkType.ETHERNET,
    val autoTime: Boolean = true,
    val manualDate: String = "2026-04-09",
    val manualTime: String = "15:30",
    val use24Hour: Boolean = true,
    val timezone: String = "Asia/Taipei",
    val brightness: Float = 0.68f,
    val standbyTimeout: String = "2 min",
    val screenSaverTimeout: String = "10 min",
    val screenSaverType: String = "Clock",
    val displayTheme: String = "Dark",
    val passwordEnabled: Boolean = true,
    val newPassword: String = "",
    val changePassword: String = "",
    val language: LanguageOption = LanguageOption.ENGLISH,
    val idleToStandby: String = "5 min",
    val lockOnWake: Boolean = true,
    val firmwareVersion: String = "Demo-0.2.0"
)

data class WifiNetworkOption(
    val ssid: String,
    val strength: Int,
    val secured: Boolean
)

enum class EthernetMode { DHCP, STATIC }
enum class NetworkType { ETHERNET, WIFI }

class SettingsViewModel(private val repository: DemoRepository) : ViewModel() {
    private val localForm = MutableStateFlow(SettingsFormState())

    val uiState: StateFlow<SettingsUiState> = combine(repository.settings, repository.network, localForm) { settings, network, form ->
        SettingsUiState(
            settings = settings,
            network = network,
            form = form.copy(
                ethernetIp = if (form.ethernetMode == EthernetMode.DHCP) network.ipAddress else form.ethernetIp,
                gateway = network.gateway,
                selectedSsid = network.ssid.ifBlank { form.selectedSsid },
                use24Hour = settings.use24HourTime,
                passwordEnabled = settings.isLocked,
                language = settings.language
            )
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SettingsUiState())

    fun setTheme(theme: ThemeOption) = repository.setTheme(theme)
    fun setLanguage(language: LanguageOption) = repository.setLanguage(language)
    fun setLockEnabled(enabled: Boolean) = repository.setLockEnabled(enabled)
    fun setUse24HourTime(enabled: Boolean) = repository.setUse24HourTime(enabled)
    fun updateNetwork(network: NetworkUiModel) = repository.updateNetwork(network)
    fun getDeviceInfo() = repository.getDeviceInfo()
    fun getThemes() = repository.getThemes()
    fun getLanguages() = repository.getLanguages()

    fun setEthernetMode(mode: EthernetMode) = localForm.update { it.copy(ethernetMode = mode) }
    fun setEthernetIp(value: String) = localForm.update { it.copy(ethernetIp = value) }
    fun setSubnetMask(value: String) = localForm.update { it.copy(subnetMask = value) }
    fun setGateway(value: String) = localForm.update { it.copy(gateway = value) }
    fun setDns(value: String) = localForm.update { it.copy(dns = value) }
    fun setWifiEnabled(value: Boolean) = localForm.update { it.copy(wifiEnabled = value) }
    fun scanWifi() {
        localForm.update { it.copy(wifiScanning = true) }
        viewModelScope.launch {
            delay(1200)
            localForm.update {
                it.copy(
                    wifiScanning = false,
                    wifiNetworks = listOf(
                        WifiNetworkOption("CYP Demo Room", strength = 4, secured = true),
                        WifiNetworkOption("MeetingRoom-5G", strength = 3, secured = true),
                        WifiNetworkOption("Guest Wi-Fi", strength = 2, secured = false),
                        WifiNetworkOption("ControllerPad-Lab", strength = 4, secured = true),
                        WifiNetworkOption("Showroom-AP", strength = 1, secured = true)
                    )
                )
            }
        }
    }
    fun selectWifiSsid(value: String) = localForm.update { it.copy(selectedSsid = value, networkType = NetworkType.WIFI) }
    fun setWifiPassword(value: String) = localForm.update { it.copy(wifiPassword = value) }
    fun setAutoTime(value: Boolean) = localForm.update { it.copy(autoTime = value) }
    fun setManualDate(value: String) = localForm.update { it.copy(manualDate = value) }
    fun setManualTime(value: String) = localForm.update { it.copy(manualTime = value) }
    fun setTimezone(value: String) = localForm.update { it.copy(timezone = value) }
    fun setBrightness(value: Float) = localForm.update { it.copy(brightness = value) }
    fun setStandbyTimeout(value: String) = localForm.update { it.copy(standbyTimeout = value) }
    fun setScreenSaverTimeout(value: String) = localForm.update { it.copy(screenSaverTimeout = value) }
    fun setScreenSaverType(value: String) = localForm.update { it.copy(screenSaverType = value) }
    fun setDisplayTheme(value: String) = localForm.update { it.copy(displayTheme = value) }
    fun setPasswordEnabled(value: Boolean) {
        repository.setLockEnabled(value)
        localForm.update { it.copy(passwordEnabled = value) }
    }
    fun setNewPassword(value: String) = localForm.update { it.copy(newPassword = value) }
    fun setChangePassword(value: String) = localForm.update { it.copy(changePassword = value) }
    fun setAdminLanguage(value: LanguageOption) {
        repository.setLanguage(value)
        localForm.update { it.copy(language = value) }
    }
    fun setIdleToStandby(value: String) = localForm.update { it.copy(idleToStandby = value) }
    fun setLockOnWake(value: Boolean) {
        repository.setLockEnabled(value)
        localForm.update { it.copy(lockOnWake = value) }
    }

    fun applyNetworkSettings() {
        val form = localForm.value
        val resolvedIp = if (form.ethernetMode == EthernetMode.DHCP) repository.network.value.ipAddress else form.ethernetIp
        repository.updateNetwork(
            repository.network.value.copy(
                ipAddress = resolvedIp,
                subnetMask = form.subnetMask,
                gateway = form.gateway,
                ssid = form.selectedSsid,
                isConnected = true
            )
        )
    }

    fun refreshMockIp() {
        localForm.update {
            it.copy(ethernetIp = "192.168.50.88")
        }
    }
}

data class EditorUiState(
    val pages: List<ScenarioPage> = emptyList(),
    val selectedPageId: String = "",
    val selectedButtonId: String = "",
    val draft: EditorDraft? = null
)

class EditorViewModel(private val repository: DemoRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(EditorUiState())
    val uiState: StateFlow<EditorUiState> = combine(repository.scenarioPages, _uiState) { pages, local ->
        val initialPage = local.selectedPageId.ifBlank { pages.firstOrNull()?.id.orEmpty() }
        val page = pages.firstOrNull { it.id == initialPage } ?: pages.firstOrNull()
        val initialButton = local.selectedButtonId.ifBlank { page?.buttons?.firstOrNull()?.id.orEmpty() }
        val button = page?.buttons?.firstOrNull { it.id == initialButton }
        val draft = local.draft ?: button?.let {
            EditorDraft(
                scenarioPageId = page.id,
                buttonId = it.id,
                label = it.label,
                iconName = it.iconName,
                size = it.size,
                behavior = it.behavior,
                actionMode = if (it.actionBinding is com.cypress.controllerpad.domain.model.ActionBinding.Macro) "Macro" else "Command",
                targetId = when (val binding = it.actionBinding) {
                    is com.cypress.controllerpad.domain.model.ActionBinding.Command -> binding.commandId
                    is com.cypress.controllerpad.domain.model.ActionBinding.Macro -> binding.macroId
                }
            )
        }
        local.copy(
            pages = pages,
            selectedPageId = page?.id.orEmpty(),
            selectedButtonId = button?.id.orEmpty(),
            draft = draft
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), EditorUiState())

    fun selectPage(pageId: String) {
        _uiState.update { it.copy(selectedPageId = pageId, selectedButtonId = "", draft = null) }
    }

    fun selectButton(buttonId: String) {
        _uiState.update { it.copy(selectedButtonId = buttonId, draft = null) }
    }

    fun updateDraft(transform: (EditorDraft) -> EditorDraft) {
        _uiState.update { state -> state.copy(draft = state.draft?.let(transform)) }
    }

    fun saveDraft() {
        _uiState.value.draft?.let(repository::updateButtonDraft)
    }

    fun macroOptions() = repository.getMacros()
    fun commandOptions() = repository.getCommands()
}

class RepositoryViewModelFactory(private val repository: DemoRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return when {
            modelClass.isAssignableFrom(AppViewModel::class.java) -> AppViewModel(repository) as T
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> HomeViewModel(repository) as T
            modelClass.isAssignableFrom(PasswordViewModel::class.java) -> PasswordViewModel(repository) as T
            modelClass.isAssignableFrom(SetupViewModel::class.java) -> SetupViewModel(repository) as T
            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> SettingsViewModel(repository) as T
            modelClass.isAssignableFrom(EditorViewModel::class.java) -> EditorViewModel(repository) as T
            else -> error("Unknown ViewModel: ${modelClass.simpleName}")
        }
    }
}
