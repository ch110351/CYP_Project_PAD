package com.cypress.controllerpad.data.repository

import com.cypress.controllerpad.data.mock.MockData
import com.cypress.controllerpad.domain.model.AppSettings
import com.cypress.controllerpad.domain.model.ButtonBehavior
import com.cypress.controllerpad.domain.model.CommandItem
import com.cypress.controllerpad.domain.model.ControlButton
import com.cypress.controllerpad.domain.model.DeviceInfo
import com.cypress.controllerpad.domain.model.EditorDraft
import com.cypress.controllerpad.domain.model.LanguageOption
import com.cypress.controllerpad.domain.model.MacroItem
import com.cypress.controllerpad.domain.model.NetworkUiModel
import com.cypress.controllerpad.domain.model.OrientationOption
import com.cypress.controllerpad.domain.model.ScenarioPage
import com.cypress.controllerpad.domain.model.ThemeOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DemoRepository {
    private val _settings = MutableStateFlow(MockData.defaultSettings)
    private val _scenarioPages = MutableStateFlow(MockData.scenarioPages)
    private val _network = MutableStateFlow(MockData.network)

    val settings: StateFlow<AppSettings> = _settings.asStateFlow()
    val scenarioPages: StateFlow<List<ScenarioPage>> = _scenarioPages.asStateFlow()
    val network: StateFlow<NetworkUiModel> = _network.asStateFlow()

    fun getDeviceInfo(): DeviceInfo = MockData.deviceInfo
    fun getMacros(): List<MacroItem> = MockData.macros
    fun getCommands(): List<CommandItem> = MockData.commands
    fun getThemes(): List<ThemeOption> = MockData.themes
    fun getLanguages(): List<LanguageOption> = MockData.languages

    fun setTheme(theme: ThemeOption) {
        _settings.update { it.copy(theme = theme) }
    }

    fun setLanguage(language: LanguageOption) {
        _settings.update { it.copy(language = language) }
    }

    fun setPassword(password: String) {
        _settings.update { it.copy(password = password) }
    }

    fun setLockEnabled(enabled: Boolean) {
        _settings.update { it.copy(isLocked = enabled) }
    }

    fun completeSetup() {
        _settings.update { it.copy(isSetupComplete = true) }
    }

    fun setOrientation(option: OrientationOption) {
        _settings.update { it.copy(orientation = option) }
    }

    fun setUse24HourTime(value: Boolean) {
        _settings.update { it.copy(use24HourTime = value) }
    }

    fun updateNetwork(network: NetworkUiModel) {
        _network.value = network
    }

    fun verifyPassword(input: String): Boolean = input == _settings.value.password

    fun updateButtonDraft(draft: EditorDraft) {
        _scenarioPages.update { pages ->
            pages.map { page ->
                if (page.id != draft.scenarioPageId) return@map page
                page.copy(
                    buttons = page.buttons.map { button ->
                        if (button.id != draft.buttonId) {
                            button
                        } else {
                            button.copy(
                                label = draft.label,
                                iconName = draft.iconName,
                                size = draft.size,
                                behavior = draft.behavior,
                                actionBinding = when (draft.actionMode) {
                                    "Macro" -> com.cypress.controllerpad.domain.model.ActionBinding.Macro(draft.targetId)
                                    else -> com.cypress.controllerpad.domain.model.ActionBinding.Command(draft.targetId)
                                }
                            )
                        }
                    }
                )
            }
        }
    }

    fun getButton(pageId: String, buttonId: String): ControlButton? {
        return _scenarioPages.value.firstOrNull { it.id == pageId }?.buttons?.firstOrNull { it.id == buttonId }
    }
}

object RepositoryProvider {
    val demoRepository: DemoRepository by lazy { DemoRepository() }
}
