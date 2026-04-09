package com.cypress.controllerpad.data.mock

import com.cypress.controllerpad.domain.model.ActionBinding
import com.cypress.controllerpad.domain.model.AppSettings
import com.cypress.controllerpad.domain.model.ButtonBehavior
import com.cypress.controllerpad.domain.model.ButtonSize
import com.cypress.controllerpad.domain.model.CommandItem
import com.cypress.controllerpad.domain.model.ControlButton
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
            title = "",
            subtitle = "",
            layoutType = ScenarioLayoutType.GRID_4X2,
            buttons = listOf(
                ControlButton("btn_meeting_start", "Meeting Start", "PlayArrow", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Macro("macro_meeting_start")),
                ControlButton("btn_system_off", "System Off", "PowerSettingsNew", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Macro("macro_system_off")),
                ControlButton("btn_projector", "Projector", "Videocam", ButtonSize.ONE_BY_ONE, ButtonBehavior.TOGGLE, ActionBinding.Command("cmd_projector_on")),
                ControlButton("btn_display", "Display", "DesktopWindows", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Command("cmd_display_input")),
                ControlButton("btn_source_pc", "PC Source", "DesktopWindows", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Command("cmd_source_pc")),
                ControlButton("btn_source_wireless", "Wireless", "Cast", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Command("cmd_source_wireless")),
                ControlButton("btn_volume_up", "Volume +", "VolumeUp", ButtonSize.ONE_BY_ONE, ButtonBehavior.REPEAT, ActionBinding.Command("cmd_volume_up")),
                ControlButton("btn_mute", "Mute", "VolumeOff", ButtonSize.ONE_BY_ONE, ButtonBehavior.TOGGLE, ActionBinding.Command("cmd_mute"))
            )
        ),
        ScenarioPage(
            id = "page_environment",
            title = "",
            subtitle = "",
            layoutType = ScenarioLayoutType.GRID_3X2,
            buttons = listOf(
                ControlButton("btn_lights", "Lights", "Lightbulb", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Command("cmd_lights_dim")),
                ControlButton("btn_curtain", "Curtain", "Blinds", ButtonSize.ONE_BY_ONE, ButtonBehavior.TOGGLE, ActionBinding.Command("cmd_curtain_close")),
                ControlButton("btn_camera", "Camera", "CameraAlt", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Command("cmd_camera_preset")),
                ControlButton("btn_hvac", "HVAC", "AcUnit", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Command("cmd_hvac_cool")),
                ControlButton("btn_presentation", "Present", "Slideshow", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Macro("macro_presentation")),
                ControlButton("btn_volume_down", "Volume -", "VolumeDown", ButtonSize.ONE_BY_ONE, ButtonBehavior.REPEAT, ActionBinding.Command("cmd_volume_down"))
            )
        ),
        ScenarioPage(
            id = "page_uc",
            title = "",
            subtitle = "",
            layoutType = ScenarioLayoutType.GRID_2X1,
            buttons = listOf(
                ControlButton("btn_call_start", "Start Video Call", "Videocam", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Macro("macro_video_call")),
                ControlButton("btn_call_end", "End Session", "PowerSettingsNew", ButtonSize.ONE_BY_ONE, ButtonBehavior.NORMAL, ActionBinding.Command("cmd_call_end"))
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
