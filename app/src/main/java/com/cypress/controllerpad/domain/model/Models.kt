package com.cypress.controllerpad.domain.model

enum class ButtonSize {
    ONE_BY_ONE,
    ONE_BY_TWO,
    TWO_BY_ONE,
    TWO_BY_TWO;

    val columnSpan: Int
        get() = when (this) {
            ONE_BY_ONE,
            ONE_BY_TWO -> 1
            TWO_BY_ONE,
            TWO_BY_TWO -> 2
        }

    val rowSpan: Int
        get() = when (this) {
            ONE_BY_ONE,
            TWO_BY_ONE -> 1
            ONE_BY_TWO,
            TWO_BY_TWO -> 2
        }
}

enum class ButtonBehavior {
    NORMAL,
    TOGGLE,
    REPEAT
}

enum class ScenarioLayoutType {
    GRID_4X2,
    GRID_3X2,
    GRID_2X2,
    GRID_2X1
}

enum class ControlTileStyle {
    BASIC,
    MEDIA_CONTROL,
    SOUND_VOLUME,
    LIGHT_SWITCH,
    CURTAIN_CONTROL,
    DOOR_CONTROL,
    FAN_CONTROL,
    LIGHT_DIMMER_VERTICAL,
    LIGHT_DIMMER_HORIZONTAL,
    THERMOSTAT,
    PTZ_CAMERA
}

sealed interface ActionBinding {
    data class Command(val commandId: String) : ActionBinding
    data class Macro(val macroId: String) : ActionBinding
}

data class ControlButton(
    val id: String,
    val label: String,
    val iconName: String,
    val tileStyle: ControlTileStyle = ControlTileStyle.BASIC,
    val size: ButtonSize = ButtonSize.ONE_BY_ONE,
    val behavior: ButtonBehavior = ButtonBehavior.NORMAL,
    val actionBinding: ActionBinding,
    val isActive: Boolean = false
)

data class ScenarioPage(
    val id: String,
    val title: String,
    val subtitle: String,
    val layoutType: ScenarioLayoutType,
    val buttons: List<ControlButton>
)

data class MacroItem(
    val id: String,
    val name: String,
    val steps: List<String>,
    val estimatedSeconds: Int
)

data class CommandItem(
    val id: String,
    val name: String,
    val target: String,
    val payload: String
)

data class DeviceInfo(
    val modelName: String,
    val firmwareVersion: String,
    val serialNumber: String,
    val projectName: String,
    val uptime: String
)

data class NetworkUiModel(
    val ipAddress: String,
    val subnetMask: String,
    val gateway: String,
    val macAddress: String,
    val ssid: String,
    val isConnected: Boolean
)

enum class ThemeOption {
    MIDNIGHT,
    GRAPHITE,
    OCEANIC
}

enum class LanguageOption {
    ENGLISH,
    TRADITIONAL_CHINESE,
    JAPANESE
}

enum class OrientationOption {
    LANDSCAPE,
    PORTRAIT
}

data class AppSettings(
    val theme: ThemeOption = ThemeOption.MIDNIGHT,
    val language: LanguageOption = LanguageOption.ENGLISH,
    val isLocked: Boolean = true,
    val isSetupComplete: Boolean = false,
    val password: String = "1357",
    val orientation: OrientationOption = OrientationOption.LANDSCAPE,
    val use24HourTime: Boolean = true
)

data class EditorDraft(
    val scenarioPageId: String,
    val buttonId: String,
    val label: String,
    val iconName: String,
    val size: ButtonSize,
    val behavior: ButtonBehavior,
    val actionMode: String,
    val targetId: String
)
