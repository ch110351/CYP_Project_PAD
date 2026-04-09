package com.cypress.controllerpad.data.mock

import com.cypress.controllerpad.domain.model.ActionBinding
import com.cypress.controllerpad.domain.model.AppSettings
import com.cypress.controllerpad.domain.model.ButtonBehavior
import com.cypress.controllerpad.domain.model.ButtonSize
import com.cypress.controllerpad.domain.model.CommandItem
import com.cypress.controllerpad.domain.model.ControlButton
import com.cypress.controllerpad.domain.model.ControlTileStyle
import com.cypress.controllerpad.domain.model.DeviceInfo
import com.cypress.controllerpad.domain.model.LanguageOption
import com.cypress.controllerpad.domain.model.MacroItem
import com.cypress.controllerpad.domain.model.NetworkUiModel
import com.cypress.controllerpad.domain.model.ScenarioLayoutType
import com.cypress.controllerpad.domain.model.ScenarioPage
import com.cypress.controllerpad.domain.model.ThemeOption

object MockData {
    val commands = listOf(
        CommandItem("cmd_projector_on", "Projector On", "Projector", "PWR ON"),
        CommandItem("cmd_projector_off", "Projector Off", "Projector", "PWR OFF"),
        CommandItem("cmd_display_input", "Display HDMI 1", "Display", "INPUT HDMI1"),
        CommandItem("cmd_volume_up", "Volume Up", "DSP", "VOL +2"),
        CommandItem("cmd_volume_down", "Volume Down", "DSP", "VOL -2"),
        CommandItem("cmd_mute", "Audio Mute", "DSP", "MUTE TOGGLE"),
        CommandItem("cmd_lights_dim", "Lights 30%", "Lighting", "SCENE DIM"),
        CommandItem("cmd_curtain_close", "Curtain Close", "Curtain", "CLOSE"),
        CommandItem("cmd_camera_preset", "Camera Preset 1", "Camera", "PRESET 1"),
        CommandItem("cmd_hvac_cool", "HVAC Cool 22C", "HVAC", "COOL 22"),
        CommandItem("cmd_source_pc", "Source PC", "Matrix", "SRC PC"),
        CommandItem("cmd_source_wireless", "Source Wireless", "Matrix", "SRC WIRELESS"),
        CommandItem("cmd_call_start", "Start Call", "UC Engine", "CALL START"),
        CommandItem("cmd_call_end", "End Call", "UC Engine", "CALL END")
    )

    val macros = listOf(
        MacroItem("macro_meeting_start", "Meeting Start", listOf("Projector On", "Display HDMI 1", "Lights 30%", "Camera Preset 1"), 12),
        MacroItem("macro_presentation", "Presentation Mode", listOf("Display HDMI 1", "Curtain Close", "Lights 30%"), 8),
        MacroItem("macro_system_off", "System Off", listOf("Projector Off", "Audio Mute", "Curtain Close"), 10),
        MacroItem("macro_video_call", "Video Call", listOf("Display HDMI 1", "Camera Preset 1", "Start Call"), 9)
    )

    val scenarioPages = listOf(
        ScenarioPage(
            id = "page_main",
            title = "Core Controls",
            subtitle = "Climate, media, and entry",
            layoutType = ScenarioLayoutType.GRID_4X2,
            buttons = listOf(
                ControlButton(
                    id = "btn_hvac",
                    label = "Climate",
                    iconName = "AcUnit",
                    tileStyle = ControlTileStyle.THERMOSTAT,
                    size = ButtonSize.TWO_BY_TWO,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Command("cmd_hvac_cool"),
                    isActive = true
                ),
                ControlButton(
                    id = "btn_media",
                    label = "Media",
                    iconName = "Media",
                    tileStyle = ControlTileStyle.MEDIA_CONTROL,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.REPEAT,
                    actionBinding = ActionBinding.Command("cmd_display_input"),
                    isActive = true
                ),
                ControlButton(
                    id = "btn_volume",
                    label = "Volume",
                    iconName = "VolumeUp",
                    tileStyle = ControlTileStyle.SOUND_VOLUME,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.REPEAT,
                    actionBinding = ActionBinding.Command("cmd_volume_up"),
                    isActive = true
                ),
                ControlButton(
                    id = "btn_meeting_start",
                    label = "Scene",
                    iconName = "PlayArrow",
                    tileStyle = ControlTileStyle.BASIC,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Macro("macro_meeting_start"),
                    isActive = true
                ),
                ControlButton(
                    id = "btn_door",
                    label = "Door",
                    iconName = "Door",
                    tileStyle = ControlTileStyle.DOOR_CONTROL,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Command("cmd_projector_on")
                )
            )
        ),
        ScenarioPage(
            id = "page_environment",
            title = "Room Devices",
            subtitle = "Camera, lighting, and shading",
            layoutType = ScenarioLayoutType.GRID_4X2,
            buttons = listOf(
                ControlButton(
                    id = "btn_ptz",
                    label = "PTZ Camera",
                    iconName = "CameraAlt",
                    tileStyle = ControlTileStyle.PTZ_CAMERA,
                    size = ButtonSize.TWO_BY_TWO,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Command("cmd_camera_preset"),
                    isActive = true
                ),
                ControlButton(
                    id = "btn_dimmer_vertical",
                    label = "Dimmer",
                    iconName = "Lightbulb",
                    tileStyle = ControlTileStyle.LIGHT_DIMMER_VERTICAL,
                    size = ButtonSize.ONE_BY_TWO,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Command("cmd_lights_dim"),
                    isActive = true
                ),
                ControlButton(
                    id = "btn_curtain",
                    label = "Curtain",
                    iconName = "Blinds",
                    tileStyle = ControlTileStyle.CURTAIN_CONTROL,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Command("cmd_curtain_close")
                ),
                ControlButton(
                    id = "btn_fan",
                    label = "Fan",
                    iconName = "Fan",
                    tileStyle = ControlTileStyle.FAN_CONTROL,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.REPEAT,
                    actionBinding = ActionBinding.Command("cmd_volume_down"),
                    isActive = true
                )
            )
        ),
        ScenarioPage(
            id = "page_uc",
            title = "Quick Access",
            subtitle = "Lighting and day-to-day controls",
            layoutType = ScenarioLayoutType.GRID_4X2,
            buttons = listOf(
                ControlButton(
                    id = "btn_dimmer_horizontal",
                    label = "Ambient",
                    iconName = "Lightbulb",
                    tileStyle = ControlTileStyle.LIGHT_DIMMER_HORIZONTAL,
                    size = ButtonSize.TWO_BY_ONE,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Command("cmd_lights_dim"),
                    isActive = true
                ),
                ControlButton(
                    id = "btn_light_switch",
                    label = "Lights",
                    iconName = "Lightbulb",
                    tileStyle = ControlTileStyle.LIGHT_SWITCH,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Command("cmd_lights_dim"),
                    isActive = true
                ),
                ControlButton(
                    id = "btn_basic_display",
                    label = "Display",
                    iconName = "DesktopWindows",
                    tileStyle = ControlTileStyle.BASIC,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.NORMAL,
                    actionBinding = ActionBinding.Command("cmd_display_input")
                ),
                ControlButton(
                    id = "btn_door_lock",
                    label = "Lock",
                    iconName = "Lock",
                    tileStyle = ControlTileStyle.DOOR_CONTROL,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Command("cmd_call_end"),
                    isActive = true
                ),
                ControlButton(
                    id = "btn_media_mini",
                    label = "Player",
                    iconName = "Media",
                    tileStyle = ControlTileStyle.MEDIA_CONTROL,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.REPEAT,
                    actionBinding = ActionBinding.Macro("macro_video_call")
                ),
                ControlButton(
                    id = "btn_curtain_quick",
                    label = "Shades",
                    iconName = "Blinds",
                    tileStyle = ControlTileStyle.CURTAIN_CONTROL,
                    size = ButtonSize.ONE_BY_ONE,
                    behavior = ButtonBehavior.TOGGLE,
                    actionBinding = ActionBinding.Macro("macro_presentation")
                )
            )
        )
    )

    val deviceInfo = DeviceInfo(
        modelName = "CYP Controller Pad 8",
        firmwareVersion = "Demo-0.2.0",
        serialNumber = "CYP-PAD-AV-240318",
        projectName = "Executive Meeting Room",
        uptime = "18h 42m"
    )

    val network = NetworkUiModel(
        ipAddress = "192.168.50.42",
        subnetMask = "255.255.255.0",
        gateway = "192.168.50.1",
        macAddress = "5C:11:22:7B:88:AF",
        ssid = "CYP Demo Room",
        isConnected = true
    )

    val themes = ThemeOption.entries
    val languages = LanguageOption.entries

    val defaultSettings = AppSettings()
}
